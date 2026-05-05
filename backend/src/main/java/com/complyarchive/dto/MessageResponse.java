package com.complyarchive.dto;

import com.complyarchive.model.*;

import java.time.Instant;
import java.util.List;

public class MessageResponse {
    private String id;
    private ChannelType channel;
    private String sender;
    private String recipient;
    private Instant timestamp;
    private String content;
    private String region;
    private int riskScore;
    private RiskLevel riskLevel;
    private List<String> flaggedReasons;
    private boolean reviewed;
    private ReviewStatus reviewStatus;
    private String reviewerNotes;
    private List<ReviewEntry> reviewHistory;
    private Instant createdAt;

    public static MessageResponse from(MessageRecord record) {
        MessageResponse response = new MessageResponse();
        response.id = record.getId();
        response.channel = record.getChannel();
        response.sender = record.getSender();
        response.recipient = record.getRecipient();
        response.timestamp = record.getTimestamp();
        response.content = record.getContent();
        response.region = record.getRegion();
        response.riskScore = record.getRiskScore();
        response.riskLevel = record.getRiskLevel();
        response.flaggedReasons = record.getFlaggedReasons();
        response.reviewed = record.isReviewed();
        response.reviewStatus = record.getReviewStatus();
        response.reviewerNotes = record.getReviewerNotes();
        response.reviewHistory = record.getReviewHistory();
        response.createdAt = record.getCreatedAt();
        return response;
    }

    public String getId() { return id; }
    public ChannelType getChannel() { return channel; }
    public String getSender() { return sender; }
    public String getRecipient() { return recipient; }
    public Instant getTimestamp() { return timestamp; }
    public String getContent() { return content; }
    public String getRegion() { return region; }
    public int getRiskScore() { return riskScore; }
    public RiskLevel getRiskLevel() { return riskLevel; }
    public List<String> getFlaggedReasons() { return flaggedReasons; }
    public boolean isReviewed() { return reviewed; }
    public ReviewStatus getReviewStatus() { return reviewStatus; }
    public String getReviewerNotes() { return reviewerNotes; }
    public List<ReviewEntry> getReviewHistory() { return reviewHistory; }
    public Instant getCreatedAt() { return createdAt; }
}
