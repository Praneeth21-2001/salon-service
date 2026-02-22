package com.praneeth.controller;

import com.praneeth.domain.PaymentMethod;
import com.praneeth.model.PaymentOrder;
import com.praneeth.payload.dto.BookingDTO;
import com.praneeth.payload.dto.UserDTO;
import com.praneeth.payload.response.PaymentLinkResponse;
import com.praneeth.service.PaymentService;
import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/create")
    public ResponseEntity<PaymentLinkResponse> createPayment(@RequestBody BookingDTO booking,
                                                             @RequestParam PaymentMethod paymentMethod,
                                                             @RequestHeader("Authorization") String jwt)
            throws RazorpayException, StripeException {

        // ✅ VALID UserDTO with name/email
        UserDTO user = new UserDTO();
        user.setId(booking.getCustomerId());
        user.setFullName("Salon Customer");        // ✅ REQUIRED
        user.setEmail("customer@salonapp.com");    // ✅ REQUIRED

        PaymentLinkResponse res = paymentService.craeteOrder(user, booking, paymentMethod);
        return ResponseEntity.ok(res);
    }

    @GetMapping("/{paymentOrderId}")
    public ResponseEntity<PaymentOrder> getPaymentOrder(@PathVariable Long paymentOrderId) throws Exception {
        return ResponseEntity.ok(paymentService.getPaymentOrderById(paymentOrderId));
    }

    @PatchMapping("/proceed")
    public ResponseEntity<Boolean> proceedPayment(@RequestParam String paymentId,
                                                  @RequestParam String paymentLinkId) throws Exception {
        PaymentOrder order = paymentService.getPaymentOrderByPaymentId(paymentLinkId);
        return ResponseEntity.ok(paymentService.proceedPayment(order, paymentId, paymentLinkId));
    }
}
