package com.praneeth.service.impl;

import com.praneeth.modal.Review;
import com.praneeth.payload.dto.ReviewRequest;
import com.praneeth.payload.dto.SalonDTO;
import com.praneeth.payload.dto.UserDTO;
import com.praneeth.repository.ReviewRepository;
import com.praneeth.service.ReviewService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository repository;

    public ReviewServiceImpl(ReviewRepository repository) {
        this.repository = repository;
    }

    @Override
    public Review createReview(ReviewRequest req, SalonDTO salon, UserDTO user) {
        Review review = new Review();
        review.setReviewText(req.getReviewText());
        review.setRating(req.getRating());
        review.setUserId(user.getId());
        review.setSalonId(salon.getId());

        return repository.save(review);
    }

    @Override
    public List<Review> getReviewsBySalonId(Long salonId) {
        return repository.findBySalonId(salonId);
    }

    private Review getReviewById(Long id) throws Exception {
        return repository.findById(id).orElseThrow(()->new Exception("Review Not Exist............"));
    }

    @Override
    public Review updateReview(ReviewRequest req, Long reviewId, Long userId) throws Exception {
        Review review = getReviewById(reviewId);
        if (!review.getUserId().equals(userId)){
            throw new Exception("You don't have permission to update this review.");
        }
        review.setReviewText(req.getReviewText());
        review.setRating(req.getRating());

        return repository.save(review);
    }

    @Override
    public void deleteReview(Long reviewId, Long userId) throws Exception {
        Review review = getReviewById(reviewId);
        if (!review.getUserId().equals(userId)){
            throw new Exception("You don't have permission to update this review.");
        }
        repository.delete(review);

    }
}
