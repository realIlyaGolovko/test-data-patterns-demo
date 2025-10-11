package com.example.testdatapatternsdemo.dto

import java.time.LocalDateTime

data class ErrorResponse(
    val timestamp: LocalDateTime,
    val status: Int,
    val message: String,
    val path: String?
)