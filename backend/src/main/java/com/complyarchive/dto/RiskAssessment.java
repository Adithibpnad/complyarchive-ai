package com.complyarchive.dto;

import com.complyarchive.model.RiskLevel;

import java.util.List;

public record RiskAssessment(int score, RiskLevel riskLevel, List<String> reasons) {
}
