package com.praneeth.service;

import com.praneeth.modal.Review;
import com.praneeth.payload.dto.ReviewRequest;
import com.praneeth.payload.dto.SalonDTO;
import com.praneeth.payload.dto.UserDTO;

import java.util.List;

public interface ReviewService {

    Review createReview(ReviewRequest req, SalonDTO salon, UserDTO user);
    List<Review> getReviewsBySalonId(Long salonId);
    Review updateReview(ReviewRequest req, Long reviewId, Long userId) throws Exception;
    void deleteReview(Long reviewId, Long userId) throws Exception;
}
