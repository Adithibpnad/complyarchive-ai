package com.complyarchive.service;

import com.complyarchive.dto.DashboardSummaryResponse;
import com.complyarchive.dto.MessageResponse;
import com.complyarchive.model.MessageRecord;
import com.complyarchive.model.RiskLevel;
import com.complyarchive.repository.MessageRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DashboardService {
    private final MessageRepository messageRepository;

    public DashboardService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public DashboardSummaryResponse getSummary() {
        List<MessageRecord> all = messageRepository.findAll();
        long total = all.size();
        long safe = all.stream().filter(m -> m.getRiskLevel() == RiskLevel.SAFE).count();
        long flagged = total - safe;

        Map<String, Long> riskyChannels = all.stream()
                .filter(m -> m.getRiskLevel() != RiskLevel.SAFE)
                .collect(Collectors.groupingBy(m -> m.getChannel().name(), Collectors.counting()));

        List<MessageResponse> recentSuspicious = all.stream()
                .filter(m -> m.getRiskLevel() != RiskLevel.SAFE)
                .sorted(Comparator.comparing(MessageRecord::getTimestamp).reversed())
                .limit(5)
                .map(MessageResponse::from)
                .toList();

        return new DashboardSummaryResponse(total, flagged, safe, riskyChannels, recentSuspicious);
    }
}
