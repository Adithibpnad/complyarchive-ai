package com.complyarchive.model;

import java.time.Instant;

public class ReviewEntry {
    private Instant reviewedAt;
    private ReviewStatus status;
    private String notes;

    public ReviewEntry() {}

    public ReviewEntry(Instant reviewedAt, ReviewStatus status, String notes) {
        this.reviewedAt = reviewedAt;
        this.status = status;
        this.notes = notes;
    }

    public Instant getReviewedAt() { return reviewedAt; }
    public void setReviewedAt(Instant reviewedAt) { this.reviewedAt = reviewedAt; }
    public ReviewStatus getStatus() { return status; }
    public void setStatus(ReviewStatus status) { this.status = status; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
