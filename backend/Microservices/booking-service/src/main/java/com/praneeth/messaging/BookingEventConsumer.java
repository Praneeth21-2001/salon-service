package com.praneeth.messaging;

import com.praneeth.model.PaymentOrder;
import com.praneeth.service.BookingService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BookingEventConsumer {

    private final BookingService bookingService;

    public BookingEventConsumer(BookingService bookingService) {
        this.bookingService = bookingService;
    }
    @RabbitListener(queues = "booking-queue")
    public void bookingUpdateListner(PaymentOrder paymentOrder) throws Exception {
        bookingService.bookingSuccess(paymentOrder);

    }
}
