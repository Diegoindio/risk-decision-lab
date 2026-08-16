package com.riskdecisionlab.riskapi

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class RiskApiApplication

fun main(args: Array<String>) {
    runApplication<RiskApiApplication>(*args)
}
