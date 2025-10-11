package com.example.test_data_patterns_demo.web.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Size


data class UserRegistrationRequest(
    @Schema(description = "Уникальный логин пользователя", example = "ivan_petrov", required = true)
    @field:NotBlank(message = "Логин не может быть пустым")
    @field:Size(min = 3, max = 50, message = "Логин должен быть от 3 до 50 символов")
    val login: String,

    @Schema(description = "Пароль пользователя", example = "Pass123", required = true, minLength = 6, maxLength = 12)
    @field:NotBlank(message = "Пароль не может быть пустым")
    @field:Size(min = 6, max = 12, message = "Пароль должен быть не менее 6 и не более 12 символов")
    val password: String,

    @Schema(description = "Email пользователя", example = "ivan.petrov@example.com", required = true)
    @field:NotBlank(message = "Email не может быть пустым")
    @field:Email(message = "Некорректный формат email")
    val email: String,

    @Schema(description = "Номер телефона", example = "+79123456789", required = true)
    @field:NotBlank(message = "Телефон не может быть пустым")
    @field:Pattern(regexp = "^\\+7\\d{10}$", message = "Телефон должен быть в формате +7XXXXXXXXXX")
    val phone: String,
)