package com.ecommerce.store.model;

public class ProductReview {

    private String reviewerName;

    private Integer rating;

    private String comment;

    public ProductReview() {
    }

    public ProductReview(String reviewerName, Integer rating, String comment) {
        this.reviewerName = reviewerName;
        this.rating = rating;
        this.comment = comment;
    }

    public String getReviewerName() {
        return reviewerName;
    }

    public Integer getRating() {
        return rating;
    }

    public String getComment() {
        return comment;
    }
}
