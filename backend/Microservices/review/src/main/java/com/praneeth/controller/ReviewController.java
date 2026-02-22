package com.praneeth.controller;

import com.praneeth.mapper.ReviewMapper;
import com.praneeth.modal.Review;
import com.praneeth.payload.dto.*;
import com.praneeth.service.ReviewService;
import com.praneeth.service.client.SalonFeignClient;
import com.praneeth.service.client.UserFeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService reviewService;
    private final UserFeignClient userFeignClient;
    private final SalonFeignClient salonFeignClient;


    public ReviewController(ReviewService reviewService, UserFeignClient userFeignClient, SalonFeignClient salonFeignClient) {
        this.reviewService = reviewService;
        this.userFeignClient = userFeignClient;
        this.salonFeignClient = salonFeignClient;
    }

    @PostMapping("/salon/{salonId}")
    public ResponseEntity<Review> createReview(@PathVariable Long salonId,
                                               @RequestBody ReviewRequest req,
                                               @RequestHeader("Authorization") String jwt) throws Exception {

        UserDTO user = userFeignClient.getUserProfile(jwt).getBody();
        SalonDTO salon = salonFeignClient.getSalonById(salonId).getBody();

        Review review = reviewService.createReview(req,salon,user);
        return ResponseEntity.ok(review);

    }

    @GetMapping("/salon/{salonId}")
    public ResponseEntity<List<ReviewDTO>> getReviewsBySalonId(@PathVariable Long salonId,
                                                    @RequestHeader("Authorization") String jwt) throws Exception {

        SalonDTO salon = salonFeignClient.getSalonById(salonId).getBody();

        List<Review> reviews = reviewService.getReviewsBySalonId(salon.getId());
        List<ReviewDTO> reviewDTOS = reviews.stream().map((review) ->
        {
            UserDTO user = null;
            try{
                user=userFeignClient.getUserById(review.getUserId()).getBody();

            }catch (Exception e){
                throw new RuntimeException(e);
            }
            return ReviewMapper.toDTO(review,user);
        }).toList();
        return ResponseEntity.ok(reviewDTOS);
    }

    @PutMapping("/{reviewId}")
    public ResponseEntity<Review> updateReview(@PathVariable Long reviewId,
                                                            @RequestBody ReviewRequest req,
                                                            @RequestHeader("Authorization") String jwt) throws Exception {

        UserDTO user = userFeignClient.getUserProfile(jwt).getBody();


        Review review = reviewService.updateReview(req,reviewId,user.getId());
        return ResponseEntity.ok(review);
    }

    @DeleteMapping("/{reviewId}")
    public ResponseEntity<ApiResponse> deleteReview(@PathVariable Long reviewId,
                                                    @RequestHeader("Authorization") String jwt) throws Exception {

        UserDTO user = userFeignClient.getUserProfile(jwt).getBody();


        reviewService.deleteReview(reviewId,user.getId());

        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("Review Deleted");
        return ResponseEntity.ok(apiResponse);
    }


}
