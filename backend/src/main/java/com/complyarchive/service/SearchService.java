package com.complyarchive.service;

import com.complyarchive.model.ChannelType;
import com.complyarchive.model.MessageRecord;
import com.complyarchive.model.RiskLevel;
import com.complyarchive.repository.MessageRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class SearchService {
    private final MessageRepository messageRepository;

    public SearchService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public List<MessageRecord> search(String query, ChannelType channel, RiskLevel riskLevel, String sender, Instant startDate, Instant endDate) {
        return messageRepository.search(query, channel, riskLevel, sender, startDate, endDate);
    }
}
