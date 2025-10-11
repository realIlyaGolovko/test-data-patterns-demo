package com.example.test_data_patterns_demo.web.dto

import io.swagger.v3.oas.annotations.media.Schema
import java.util.*

data class UserResponse(
    @Schema(description = "Уникальный идентификатор пользователя", example = "123e4567-e89b-12d3-a456-426614174000")
    val id: UUID,

    @Schema(description = "Логин пользователя", example = "ivan_petrov")
    val login: String,

    @Schema(description = "Email пользователя", example = "ivan.petrov@example.com")
    val email: String,

    @Schema(description = "Номер телефона", example = "+79123456789")
    val phone: String,
)