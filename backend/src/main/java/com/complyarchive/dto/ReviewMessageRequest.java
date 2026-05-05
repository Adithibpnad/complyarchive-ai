package com.complyarchive.dto;

import com.complyarchive.model.ReviewStatus;
import jakarta.validation.constraints.NotNull;

public class ReviewMessageRequest {
    @NotNull
    private ReviewStatus reviewStatus;
    private String reviewerNotes;

    public ReviewStatus getReviewStatus() { return reviewStatus; }
    public void setReviewStatus(ReviewStatus reviewStatus) { this.reviewStatus = reviewStatus; }
    public String getReviewerNotes() { return reviewerNotes; }
    public void setReviewerNotes(String reviewerNotes) { this.reviewerNotes = reviewerNotes; }
}
