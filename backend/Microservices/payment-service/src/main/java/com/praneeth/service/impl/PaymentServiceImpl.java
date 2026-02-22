package com.praneeth.service.impl;

import com.praneeth.domain.PaymentMethod;
import com.praneeth.domain.PaymentOrderStatus;
import com.praneeth.messaging.BookingEventProducer;
import com.praneeth.messaging.NotificationEventProducer;
import com.praneeth.model.PaymentOrder;
import com.praneeth.payload.dto.BookingDTO;
import com.praneeth.payload.dto.UserDTO;
import com.praneeth.payload.response.PaymentLinkResponse;
import com.praneeth.repository.PaymentOrderRepositoyr;
import com.praneeth.service.PaymentService;
import com.razorpay.Payment;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentOrderRepositoyr paymentOrderRepositoyr;
    private final BookingEventProducer bookingEventProducer;
    private final NotificationEventProducer notificationEventProducer;


    public PaymentServiceImpl(PaymentOrderRepositoyr paymentOrderRepositoyr, BookingEventProducer bookingEventProducer, NotificationEventProducer notificationEventProducer) {
        this.paymentOrderRepositoyr = paymentOrderRepositoyr;
        this.bookingEventProducer = bookingEventProducer;
        this.notificationEventProducer = notificationEventProducer;
        // ✅ REMOVED: String stripeSecretKey, razorPayApiKey, razorPayApiSecret params
    }


    @Value("${stripe.api.key}")
    private String stripeSecretKey;

    @Value("${razorpay.api.key}")
    private String razorPayApiKey;

    @Value("${razorpay.api.secret}")
    private String razorPayApiSecret;

    @Override
    public PaymentLinkResponse craeteOrder(UserDTO user, BookingDTO booking, PaymentMethod paymentMethod)
            throws RazorpayException, StripeException {

        Long amount =(long) booking.getTotalPrice();

        PaymentOrder paymentOrder = new PaymentOrder();
        paymentOrder.setAmount(amount);
        paymentOrder.setPaymentMethod(paymentMethod);
        paymentOrder.setBookingId(booking.getId());           // ✅ booking_id = 1L
        paymentOrder.setSalonId(booking.getSalonId());
        paymentOrder.setStatus(PaymentOrderStatus.PENDING);    // ✅ status = PENDING
        paymentOrder.setUserId(user.getId());                  // ✅ user_id = 1L

        PaymentOrder savedOrder = paymentOrderRepositoyr.save(paymentOrder);

        PaymentLinkResponse paymentLinkResponse = new PaymentLinkResponse();

        if (paymentMethod.equals(PaymentMethod.RAZORPAY)){
            PaymentLink payment = createRazorPayPaymentLink(user, savedOrder.getAmount(), savedOrder.getId());

            // ✅ FIX: .toString() instead of .asText()
            String paymentUrl = payment.get("short_url").toString();
            String paymentUrlId = payment.get("id").toString();

            paymentLinkResponse.setPayment_link_url(paymentUrl);
            paymentLinkResponse.setGetPaymnet_link_id(paymentUrlId);

            savedOrder.setPaymentLinkId(paymentUrlId);
            paymentOrderRepositoyr.save(savedOrder);
        } else {
            String paymentUrl = createStripPayPaymentLink(user, savedOrder.getAmount(), savedOrder.getId());
            paymentLinkResponse.setPayment_link_url(paymentUrl);
        }
        return paymentLinkResponse;
    }

    @Override
    public PaymentOrder getPaymentOrderById(Long id) throws Exception {
        PaymentOrder paymentOrder = paymentOrderRepositoyr.findById(id).orElse(null);
        if (paymentOrder == null){
            throw new Exception("Payment Order Not Found");
        }
        return paymentOrder;
    }

    @Override
    public PaymentOrder getPaymentOrderByPaymentId(String paymentId) {
        return paymentOrderRepositoyr.findByPaymentLinkId(paymentId);
    }

    @Override
    public PaymentLink createRazorPayPaymentLink(UserDTO user, Long Amount, Long orderId) throws RazorpayException {
        Long amount = Amount * 100;

        RazorpayClient razorpay = new RazorpayClient(razorPayApiKey, razorPayApiSecret);

        JSONObject paymentLinkRequest = new JSONObject();
        paymentLinkRequest.put("amount", amount);
        paymentLinkRequest.put("currency", "INR");

        JSONObject customer = new JSONObject();
        customer.put("name", user.getFullName());
        customer.put("email", user.getEmail());
        paymentLinkRequest.put("customer", customer);

        JSONObject notify = new JSONObject();
        notify.put("email", true);
        paymentLinkRequest.put("notify", notify);

        paymentLinkRequest.put("reminder_enable", true);
        paymentLinkRequest.put("callback_url", "http://localhost:3000/payment-success/" + orderId);
        paymentLinkRequest.put("callback_method", "get");

        return razorpay.paymentLink.create(paymentLinkRequest);
    }

    @Override
    public String createStripPayPaymentLink(UserDTO user, Long amount, Long orderId) throws StripeException {
        Stripe.apiKey = stripeSecretKey;

        SessionCreateParams params = SessionCreateParams.builder()
                .addPaymentMethodType(SessionCreateParams.PaymentMethodType.CARD)
                .setMode(SessionCreateParams.Mode.PAYMENT)
                .setSuccessUrl("http://localhost:3000/payment-success/" + orderId)
                .setCancelUrl("http://localhost:3000/payment/cancel")
                .addLineItem(SessionCreateParams.LineItem.builder()
                        .setQuantity(1L)
                        .setPriceData(SessionCreateParams.LineItem.PriceData.builder()
                                .setCurrency("usd")
                                .setUnitAmount(amount * 100)
                                .setProductData(SessionCreateParams.LineItem.PriceData.ProductData.builder()
                                        .setName("salon appointment booking").build())
                                .build())
                        .build())
                .build();

        Session session = Session.create(params);
        return session.getUrl();
    }

    @Override
    public Boolean proceedPayment(PaymentOrder paymentOrder, String paymentId, String paymentLinkId)
            throws RazorpayException {
        if (paymentOrder.getStatus().equals(PaymentOrderStatus.PENDING)){
            if (paymentOrder.getPaymentMethod().equals(PaymentMethod.RAZORPAY)){
                RazorpayClient razorPay = new RazorpayClient(razorPayApiKey, razorPayApiSecret);
                Payment payment = razorPay.payments.fetch(paymentId);

                // ✅ FIX: .toString() instead of .asText()
                String status = payment.get("status").toString();

                if (status.equals("captured")){

                    bookingEventProducer.sentBookingUpdateEvent(paymentOrder);
                    notificationEventProducer.sentNotification(paymentOrder.getBookingId(),
                            paymentOrder.getUserId(),
                            paymentOrder.getSalonId());

                    paymentOrder.setStatus(PaymentOrderStatus.SUCCESS);
                    paymentOrderRepositoyr.save(paymentOrder);
                    return true;
                }
                return false;
            } else {
                paymentOrder.setStatus(PaymentOrderStatus.SUCCESS);
                paymentOrderRepositoyr.save(paymentOrder);
                return true;
            }
        }
        return false;
    }
}
