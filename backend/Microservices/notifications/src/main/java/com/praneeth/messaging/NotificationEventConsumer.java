package com.praneeth.messaging;

import com.praneeth.modal.Notification;
import com.praneeth.service.NotificationService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.Configuration;

@Configuration
public class NotificationEventConsumer {

    private final NotificationService notificationService;

    public NotificationEventConsumer(NotificationService notificationService) {
        this.notificationService = notificationService;
    }
    @RabbitListener(queues = "notification-queue")
    public void sentNotification(Notification notification) throws Exception {
        notificationService.createNotification(notification);
    }
}
