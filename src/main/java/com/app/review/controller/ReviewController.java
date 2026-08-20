package com.app.review.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.review.Entity.Review;
import com.app.review.service.ReviewService;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @GetMapping("/{productId}")
    public List<Review> getReviewsByProductId(@PathVariable String productId) {

        return reviewService.getReviewsByProductId(productId);
    }
    
    @PostMapping("/{productId}")
    public Review addReview(
            @PathVariable String productId,
            @RequestBody Review review) {

        review.setProductId(productId);

        return reviewService.addReview(review);
    }
   
}
