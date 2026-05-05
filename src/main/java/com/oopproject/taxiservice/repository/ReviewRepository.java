package com.oopproject.taxiservice.repository;

import com.oopproject.taxiservice.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    // This gives you save(), findById(), delete(), etc. for free!
}