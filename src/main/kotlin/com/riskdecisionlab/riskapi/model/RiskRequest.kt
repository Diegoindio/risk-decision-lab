package com.riskdecisionlab.riskapi.model

data class RiskRequest(
    val score: Int,
    val daysLate: Int
)