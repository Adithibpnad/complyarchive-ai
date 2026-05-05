package com.complyarchive.service;

import com.complyarchive.dto.RiskAssessment;
import com.complyarchive.model.ChannelType;
import com.complyarchive.model.RiskLevel;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Service
public class RiskScoringService {
    private static final Map<String, Integer> PHRASE_WEIGHTS = new LinkedHashMap<>();

    static {
        PHRASE_WEIGHTS.put("guaranteed return", 35);
        PHRASE_WEIGHTS.put("off-channel", 20);
        PHRASE_WEIGHTS.put("delete this", 25);
        PHRASE_WEIGHTS.put("personal whatsapp", 25);
        PHRASE_WEIGHTS.put("urgent transfer", 30);
        PHRASE_WEIGHTS.put("confidential tip", 35);
    }

    public RiskAssessment assess(String content, ChannelType channel, String region) {
        String normalized = content == null ? "" : content.toLowerCase(Locale.ROOT);
        int score = 5;
        List<String> reasons = new ArrayList<>();

        for (Map.Entry<String, Integer> entry : PHRASE_WEIGHTS.entrySet()) {
            if (normalized.contains(entry.getKey())) {
                score += entry.getValue();
                reasons.add("Matched red-flag phrase: '" + entry.getKey() + "'");
            }
        }

        if (channel == ChannelType.WHATSAPP || channel == ChannelType.VOICE_TRANSCRIPT) {
            score += 10;
            reasons.add("Higher supervision needed for " + channel.name());
        }
        if (region != null && (region.equalsIgnoreCase("US") || region.equalsIgnoreCase("UK"))) {
            score += 5;
            reasons.add("Regulated region routing applied");
        }
        if (normalized.length() > 200) {
            score += 5;
            reasons.add("Long-form communication requires review depth");
        }

        score = Math.min(score, 100);
        RiskLevel level = score >= 70 ? RiskLevel.HIGH_RISK : score >= 35 ? RiskLevel.REVIEW : RiskLevel.SAFE;
        if (reasons.isEmpty()) {
            reasons.add("No suspicious phrases detected");
        }
        return new RiskAssessment(score, level, reasons);
    }
}
