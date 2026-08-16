package com.riskdecisionlab.riskapi.service

import org.springframework.stereotype.Service

@Service
class RiskService {

    fun classify(score: Int, daysLate: Int): String {
        return when {
            score < 400 || daysLate > 90 -> "HIGH"
            score >= 700 && daysLate == 0 -> "LOW"
            else -> "MEDIUM"
        }
    }
}