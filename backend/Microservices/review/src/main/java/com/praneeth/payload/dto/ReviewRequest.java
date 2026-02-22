package com.praneeth.payload.dto;

public class ReviewRequest {
    private String reviewText;
    private double rating;

    public ReviewRequest() {
    }

    public ReviewRequest(String reviewText, double rating) {
        this.reviewText = reviewText;
        this.rating = rating;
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
}
