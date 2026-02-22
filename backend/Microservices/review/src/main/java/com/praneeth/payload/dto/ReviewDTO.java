package com.praneeth.payload.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ReviewDTO {
    private Long id;
    private UserDTO user;
    private SalonDTO salon;
    private String reviewText;
    private double rating;
    private LocalDateTime createdAt;

    public ReviewDTO() {
    }

    public ReviewDTO(Long id, UserDTO user, SalonDTO salon, String reviewText, double rating, LocalDateTime createdAt) {
        this.id = id;
        this.user = user;
        this.salon = salon;
        this.reviewText = reviewText;
        this.rating = rating;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public UserDTO getUser() {
        return user;
    }

    public void setUser(UserDTO user) {
        this.user = user;
    }

    public SalonDTO getSalon() {
        return salon;
    }

    public void setSalon(SalonDTO salon) {
        this.salon = salon;
    }

    public String getReviewText() {
        return reviewText;
    }

    public void setReviewText(String reviewText) {
        this.reviewText = reviewText;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
