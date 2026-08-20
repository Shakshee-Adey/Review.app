package com.app.review.service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.app.review.Entity.Review;
import com.app.review.repository.ReviewRepository;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;

    public ReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    public List<Review> getReviewsByProductId(String productId) {
        return reviewRepository.findByProductId(productId);
    }
    
    public Review addReview(Review review) {
        return reviewRepository.save(review);
    }
}
