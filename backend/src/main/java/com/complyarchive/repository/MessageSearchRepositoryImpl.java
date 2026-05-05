package com.complyarchive.repository;

import com.complyarchive.model.ChannelType;
import com.complyarchive.model.MessageRecord;
import com.complyarchive.model.RiskLevel;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

@Repository
public class MessageSearchRepositoryImpl implements MessageSearchRepository {
    private final MongoTemplate mongoTemplate;

    public MessageSearchRepositoryImpl(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    @Override
    public List<MessageRecord> search(String query, ChannelType channel, RiskLevel riskLevel, String sender, Instant startDate, Instant endDate) {
        List<Criteria> criteria = new ArrayList<>();

        if (query != null && !query.isBlank()) {
            criteria.add(Criteria.where("content").regex(Pattern.quote(query), "i"));
        }
        if (channel != null) {
            criteria.add(Criteria.where("channel").is(channel));
        }
        if (riskLevel != null) {
            criteria.add(Criteria.where("riskLevel").is(riskLevel));
        }
        if (sender != null && !sender.isBlank()) {
            criteria.add(Criteria.where("sender").regex(Pattern.quote(sender), "i"));
        }
        if (startDate != null || endDate != null) {
            Criteria dateCriteria = Criteria.where("timestamp");
            if (startDate != null) {
                dateCriteria = dateCriteria.gte(startDate);
            }
            if (endDate != null) {
                dateCriteria = dateCriteria.lte(endDate);
            }
            criteria.add(dateCriteria);
        }

        Query mongoQuery = new Query();
        if (!criteria.isEmpty()) {
            mongoQuery.addCriteria(new Criteria().andOperator(criteria.toArray(new Criteria[0])));
        }
        mongoQuery.limit(100);
        return mongoTemplate.find(mongoQuery, MessageRecord.class);
    }
}
