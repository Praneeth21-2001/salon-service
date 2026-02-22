package com.praneeth.service.impl;


import com.praneeth.payload.dto.NotificationDTO;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class RealTimeCommunicationService {

    private final SimpMessagingTemplate template;

    public RealTimeCommunicationService(SimpMessagingTemplate template) {
        this.template = template;
    }

    public void sendNotification(NotificationDTO notificationDTO) {
        template.convertAndSend(
                "/notification/user/" + notificationDTO.getUserId(),
                notificationDTO
        );

        template.convertAndSend(
                "/notification/salon/" + notificationDTO.getSalonId(),
                notificationDTO
        );
    }
}
