package com.complyarchive.dto;

import java.util.List;
import java.util.Map;

public class DashboardSummaryResponse {
    private long totalArchivedMessages;
    private long flaggedMessagesCount;
    private long safeMessagesCount;
    private Map<String, Long> topRiskyChannels;
    private List<MessageResponse> recentSuspiciousMessages;

    public DashboardSummaryResponse(long totalArchivedMessages, long flaggedMessagesCount, long safeMessagesCount,
                                    Map<String, Long> topRiskyChannels, List<MessageResponse> recentSuspiciousMessages) {
        this.totalArchivedMessages = totalArchivedMessages;
        this.flaggedMessagesCount = flaggedMessagesCount;
        this.safeMessagesCount = safeMessagesCount;
        this.topRiskyChannels = topRiskyChannels;
        this.recentSuspiciousMessages = recentSuspiciousMessages;
    }

    public long getTotalArchivedMessages() { return totalArchivedMessages; }
    public long getFlaggedMessagesCount() { return flaggedMessagesCount; }
    public long getSafeMessagesCount() { return safeMessagesCount; }
    public Map<String, Long> getTopRiskyChannels() { return topRiskyChannels; }
    public List<MessageResponse> getRecentSuspiciousMessages() { return recentSuspiciousMessages; }
}
