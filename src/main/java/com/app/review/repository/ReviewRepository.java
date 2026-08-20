package com.app.review.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.review.Entity.Review;


public interface ReviewRepository extends JpaRepository<Review, String> {

    List<Review> findByProductId(String productId);

}
