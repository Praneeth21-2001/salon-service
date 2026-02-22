package com.praneeth.service.impl;

import com.praneeth.mapper.NotificationMapper;
import com.praneeth.modal.Notification;
import com.praneeth.payload.dto.BookingDTO;
import com.praneeth.payload.dto.NotificationDTO;
import com.praneeth.repository.NotificationRepository;
import com.praneeth.service.NotificationService;
import com.praneeth.service.client.BookingFeignClient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final BookingFeignClient bookingFeignClient;
    private final RealTimeCommunicationService realTimeCommunicationService;

    public NotificationServiceImpl(NotificationRepository notificationRepository, BookingFeignClient bookingFeignClient, RealTimeCommunicationService realTimeCommunicationService) {
        this.notificationRepository = notificationRepository;
        this.bookingFeignClient = bookingFeignClient;
        this.realTimeCommunicationService = realTimeCommunicationService;
    }


    @Override
    public NotificationDTO createNotification(Notification notification) throws Exception {
        Notification savedNotification = notificationRepository.save(notification);
        BookingDTO bookingDTO = bookingFeignClient.getBookingsById(savedNotification.getBookingId()).getBody();
        NotificationDTO notificationDTO = NotificationMapper.toDTO(savedNotification,bookingDTO);
        realTimeCommunicationService.sendNotification(notificationDTO);
        return notificationDTO;
    }

    @Override
    public List<Notification> getAllNotificationByUserId(Long userId) {
        return notificationRepository.findByUserId(userId);
    }

    @Override
    public List<Notification> getAllNotificationBySalonId(Long salonId) {
        return notificationRepository.findBySalonId(salonId);
    }

    @Override
    public Notification markNotificationAsRead(Long notificationId) throws Exception {
        return notificationRepository.findById(notificationId).map(
                notification -> {
                    notification.setRead(true);
                    return notificationRepository.save(notification);
                }
        ).orElseThrow(()->new Exception("Notification not Found"));
    }
}
