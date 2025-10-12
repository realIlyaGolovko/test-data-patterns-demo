package com.example.test_data_patterns_demo.web.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.Valid
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Size

data class UserRegistrationRequest(
    @field:Valid
    @field:NotNull(message = "Account data is required")
    val account: AccountRequest,

    @field:Valid
    @field:NotNull(message = "Personal data is required")
    val personalData: PersonalDataRequest,

    @field:Valid
    @field:NotNull(message = "Organization data is required")
    val organizationData: OrganizationDataRequest
) {
    data class AccountRequest(
        @Schema(description = "Уникальный логин пользователя", example = "ivan_petrov", required = true)
        @field:NotBlank(message = "Логин не может быть пустым")
        @field:Size(min = 3, max = 50, message = "Логин должен быть от 3 до 50 символов")
        val login: String,

        @Schema(
            description = "Пароль пользователя",
            example = "Pass123",
            required = true,
            minLength = 6,
            maxLength = 12
        )
        @field:NotBlank(message = "Пароль не может быть пустым")
        @field:Size(min = 6, max = 12, message = "Пароль должен быть не менее 6 и не более 12 символов")
        val password: String
    )

    data class PersonalDataRequest(
        @Schema(description = "Фамилия", example = "Иванов", required = true)
        @field:NotBlank(message = "Фамилия не может быть пустой")
        val lastName: String,

        @Schema(description = "Имя", example = "Иван", required = true)
        @field:NotBlank(message = "Имя не может быть пустым")
        val firstName: String,

        @Schema(description = "Отчество", example = "Петрович")
        val middleName: String?,

        @Schema(description = "Email пользователя", example = "ivan.petrov@example.com", required = true)
        @field:NotBlank(message = "Email не может быть пустым")
        @field:Email(message = "Некорректный формат email")
        val email: String,

        @Schema(description = "Номер телефона", example = "+7 (912) 345-67-89", required = true)
        @field:NotBlank(message = "Телефон не может быть пустым")
        val phone: String,

        @Schema(description = "Страна", example = "Россия", required = true)
        @field:NotBlank(message = "Страна не может быть пустой")
        val country: String,

        @Schema(description = "Город", example = "Москва", required = true)
        @field:NotBlank(message = "Город не может быть пустым")
        val city: String
    )

    data class OrganizationDataRequest(
        @Schema(description = "Организация", example = "ООО Ромашка", required = true)
        @field:NotBlank(message = "Организация не может быть пустой")
        val organization: String,

        @Schema(description = "Название компании", example = "ООО Ромашка", required = true)
        @field:NotBlank(message = "Название компании не может быть пустым")
        val companyName: String,

        @Schema(description = "Название для бейджа", example = "ООО Ромашка")
        val badgeCompanyName: String?,

        @Schema(description = "Должность", example = "Инженер по тестированию", required = true)
        @field:NotBlank(message = "Должность не может быть пустой")
        val position: String
    )
}