package com.complyarchive.service;

import com.complyarchive.dto.RiskAssessment;
import com.complyarchive.model.ChannelType;
import com.complyarchive.model.RiskLevel;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RiskScoringServiceTest {
    private final RiskScoringService service = new RiskScoringService();

    @Test
    void shouldMarkSafeMessageAsSafe() {
        RiskAssessment result = service.assess("Please review the attached quarterly statement.", ChannelType.EMAIL, "IN");
        assertEquals(RiskLevel.SAFE, result.riskLevel());
        assertTrue(result.score() < 35);
    }

    @Test
    void shouldFlagRiskyMessage() {
        RiskAssessment result = service.assess("Use personal WhatsApp, guaranteed return, delete this after urgent transfer.", ChannelType.WHATSAPP, "US");
        assertEquals(RiskLevel.HIGH_RISK, result.riskLevel());
        assertTrue(result.score() >= 70);
        assertTrue(result.reasons().size() >= 3);
    }
}
