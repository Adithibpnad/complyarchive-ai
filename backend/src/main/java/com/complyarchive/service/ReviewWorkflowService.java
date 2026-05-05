package com.complyarchive.service;

import com.complyarchive.dto.ReviewMessageRequest;
import com.complyarchive.model.MessageRecord;
import com.complyarchive.model.ReviewEntry;
import com.complyarchive.repository.MessageRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class ReviewWorkflowService {
    private final MessageRepository messageRepository;

    public ReviewWorkflowService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public MessageRecord review(MessageRecord record, ReviewMessageRequest request) {
        record.setReviewed(true);
        record.setReviewStatus(request.getReviewStatus());
        record.setReviewerNotes(request.getReviewerNotes());
        record.getReviewHistory().add(new ReviewEntry(Instant.now(), request.getReviewStatus(), request.getReviewerNotes()));
        return messageRepository.save(record);
    }
}
