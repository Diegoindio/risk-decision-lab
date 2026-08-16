package com.riskdecisionlab.riskapi.service

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class RiskServiceTest {

    @Test
    fun `should classify risk as LOW`() {
        // Arrange
        val riskService = RiskService()

        // Act
        val result = riskService.classify(
            score = 750,
            daysLate = 0
        )
        // Assert
        assertEquals("LOW", result)
    }

    @Test
    fun `should classify risk as LOW when score is exactly 700`() {

        // Arrange
        val riskService = RiskService()

        // Act
        val result = riskService.classify(
            score = 700,
            daysLate = 0
        )

        // Assert
        assertEquals("LOW", result)
    }
    @Test
    fun `should classify risk as MEDIUM when score is 699`() {

        // Arrange
        val riskService = RiskService()

        // Act
        val result = riskService.classify(
            score = 699,
            daysLate = 0
        )

        // Assert
        assertEquals("MEDIUM", result)
    }

    @Test
    fun `should classify risk as MEDIUM when score is exactly 400`() {

        // Arrange
        val riskService = RiskService()

        // Act
        val result = riskService.classify(
            score = 400,
            daysLate = 0
        )

        // Assert
        assertEquals("MEDIUM", result)
    }

    @Test
    fun `should classify risk as HIGH when score is 399`() {

        // Arrange
        val riskService = RiskService()

        // Act
        val result = riskService.classify(
            score = 399,
            daysLate = 0
        )

        // Assert
        assertEquals("HIGH", result)
    }

    @Test
    fun `should classify risk as MEDIUM when days late is exactly 90`() {

        // Arrange
        val riskService = RiskService()

        // Act
        val result = riskService.classify(
            score = 750,
            daysLate = 90
        )

        // Assert
        assertEquals("MEDIUM", result)
    }

    @Test
    fun `should classify risk as HIGH when days late is 91`() {

        // Arrange
        val riskService = RiskService()

        // Act
        val result = riskService.classify(
            score = 750,
            daysLate = 91
        )

        // Assert
        assertEquals("HIGH", result)
    }
}
