package com.oopproject.taxiservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "reviews") // This tells MySQL to create a table named 'reviews'
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long tripId;
    private int rating;

    @Column(columnDefinition = "TEXT")
    private String comment;

    // Standard Constructor
    public Review() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getTripId() { return tripId; }
    public void setTripId(Long tripId) { this.tripId = tripId; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
}