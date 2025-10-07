package com.example.test_data_patterns_demo.web.dto

import io.swagger.v3.oas.annotations.media.Schema
import java.util.*


data class UserRegistrationResponse(
    @Schema(description = "Уникальный идентификатор пользователя", example = "123e4567-e89b-12d3-a456-426614174000")
    val userId: UUID,

    @Schema(description = "Статус операции", example = "SUCCESS")
    val status: String = "SUCCESS"
)