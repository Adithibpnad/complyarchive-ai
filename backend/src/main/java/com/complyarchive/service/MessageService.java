package com.complyarchive.service;

import com.complyarchive.dto.CreateMessageRequest;
import com.complyarchive.dto.RiskAssessment;
import com.complyarchive.model.MessageRecord;
import com.complyarchive.model.RiskLevel;
import com.complyarchive.repository.MessageRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class MessageService {
    private final MessageRepository messageRepository;
    private final RiskScoringService riskScoringService;

    public MessageService(MessageRepository messageRepository, RiskScoringService riskScoringService) {
        this.messageRepository = messageRepository;
        this.riskScoringService = riskScoringService;
    }

    public MessageRecord create(CreateMessageRequest request) {
        RiskAssessment assessment = riskScoringService.assess(request.getContent(), request.getChannel(), request.getRegion());
        MessageRecord record = new MessageRecord();
        record.setChannel(request.getChannel());
        record.setSender(request.getSender());
        record.setRecipient(request.getRecipient());
        record.setTimestamp(request.getTimestamp());
        record.setContent(request.getContent());
        record.setRegion(request.getRegion());
        record.setRiskScore(assessment.score());
        record.setRiskLevel(assessment.riskLevel());
        record.setFlaggedReasons(assessment.reasons());
        record.setCreatedAt(Instant.now());
        return messageRepository.save(record);
    }

    public List<MessageRecord> getAll() {
        return messageRepository.findAll();
    }

    public MessageRecord getById(String id) {
        return messageRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Message not found: " + id));
    }

    public List<MessageRecord> getFlagged() {
        return messageRepository.findByRiskLevelInOrderByTimestampDesc(List.of(RiskLevel.REVIEW, RiskLevel.HIGH_RISK));
    }
}
