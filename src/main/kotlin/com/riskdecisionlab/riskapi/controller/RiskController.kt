package com.riskdecisionlab.riskapi.controller

import com.riskdecisionlab.riskapi.model.RiskRequest
import com.riskdecisionlab.riskapi.model.RiskResponse
import com.riskdecisionlab.riskapi.service.RiskService
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/risk")
class RiskController(
    private val riskService: RiskService
) {

    @PostMapping("/classify")
    fun classify(
        @RequestBody request: RiskRequest
    ): RiskResponse {

        val classification = riskService.classify(
            request.score,
            request.daysLate
        )

        return RiskResponse(
            classification = classification
        )
    }
}