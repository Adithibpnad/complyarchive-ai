package com.complyarchive.repository;

import com.complyarchive.model.ChannelType;
import com.complyarchive.model.MessageRecord;
import com.complyarchive.model.RiskLevel;

import java.time.Instant;
import java.util.List;

public interface MessageSearchRepository {
    List<MessageRecord> search(String query, ChannelType channel, RiskLevel riskLevel, String sender, Instant startDate, Instant endDate);
}
