package com.example.test_data_patterns_demo.web.dto

import io.swagger.v3.oas.annotations.media.Schema
import java.time.LocalDateTime

data class ErrorResponse(
    @Schema(description = "Время возникновения ошибки", example = "2025-10-05T14:04:16.017Z")
    val timestamp: LocalDateTime = LocalDateTime.now(),

    @Schema(description = "HTTP статус код", example = "500")
    val status: Int,

    @Schema(description = "Тип ошибки", example = "Внутренняя ошибка сервера")
    val error: String,

    @Schema(description = "Детальное сообщение об ошибке", example = "Произошла непредвиденная ошибка")
    val message: String,

    @Schema(description = "Путь, по которому произошла ошибка", example = "/api/users/register")
    val path: String? = null
)