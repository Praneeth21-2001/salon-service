package com.praneeth.payload.dto;


import lombok.Getter;

import java.time.LocalDateTime;

public class NotificationDTO {


    @Getter
    private Long id;

    @Getter
    private String type;
    private Boolean isRead = false;
    @Getter
    private Long userId;

    @Getter
    private Long bookingId;
    @Getter
    private String description;

    @Getter
    private Long salonId;
    @Getter
    private LocalDateTime createdAt;
    @Getter
    private BookingDTO bookingDTO;

    public void setId(Long id) {
        this.id = id;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Boolean getRead() {
        return isRead;
    }

    public void setRead(Boolean read) {
        isRead = read;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setSalonId(Long salonId) {
        this.salonId = salonId;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setBookingDTO(BookingDTO bookingDTO) {
        this.bookingDTO = bookingDTO;
    }
}
