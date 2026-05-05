package com.complyarchive.repository;

import com.complyarchive.model.MessageRecord;
import com.complyarchive.model.RiskLevel;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface MessageRepository extends MongoRepository<MessageRecord, String>, MessageSearchRepository {
    List<MessageRecord> findByRiskLevelInOrderByTimestampDesc(List<RiskLevel> levels);
    long countByRiskLevel(RiskLevel riskLevel);
}
