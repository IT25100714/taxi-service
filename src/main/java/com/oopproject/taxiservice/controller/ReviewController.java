package com.oopproject.taxiservice.controller;

import com.oopproject.taxiservice.entity.Review;
import com.oopproject.taxiservice.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ReviewController {

    @Autowired
    private ReviewRepository reviewRepository;

    @GetMapping("/review-form")
    public String showForm(Model model) {
        // Crucial: Passes a blank object to the HTML so Thymeleaf can 'bind' the fields
        model.addAttribute("review", new Review());
        return "review-form";
    }

    @PostMapping("/submit-review")
    public String submitReview(@ModelAttribute("review") Review review) {
        // Saves the valid numeric Trip ID, rating, and comment to MySQL
        reviewRepository.save(review);
        // Redirect to a home page or success message
        return "redirect:/review-form?success=true";
    }
}