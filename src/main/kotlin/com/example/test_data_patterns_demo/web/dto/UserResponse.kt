package com.example.test_data_patterns_demo.web.dto

import io.swagger.v3.oas.annotations.media.Schema
import java.util.*

data class UserResponse(
    @Schema(description = "Уникальный идентификатор пользователя", example = "123e4567-e89b-12d3-a456-426614174000")
    val id: UUID,

    @Schema(description = "Данные аккаунта")
    val account: AccountResponse,

    @Schema(description = "Персональные данные")
    val personalData: PersonalDataResponse,

    @Schema(description = "Данные организации")
    val organizationData: OrganizationDataResponse
) {
    data class AccountResponse(
        @Schema(description = "Логин пользователя", example = "ivan_petrov")
        val login: String
    )

    data class PersonalDataResponse(
        @Schema(description = "Фамилия", example = "Иванов")
        val lastName: String,

        @Schema(description = "Имя", example = "Иван")
        val firstName: String,

        @Schema(description = "Отчество", example = "Петрович")
        val middleName: String?,

        @Schema(description = "Email пользователя", example = "ivan.petrov@example.com")
        val email: String,

        @Schema(description = "Номер телефона", example = "+79123456789")
        val phone: String,

        @Schema(description = "Страна", example = "Россия")
        val country: String,

        @Schema(description = "Город", example = "Москва")
        val city: String
    )

    data class OrganizationDataResponse(
        @Schema(description = "Организация", example = "ООО Ромашка")
        val organization: String,

        @Schema(description = "Название компании", example = "ООО Ромашка")
        val companyName: String,

        @Schema(description = "Название для бейджа", example = "ООО Ромашка")
        val badgeCompanyName: String?,

        @Schema(description = "Должность", example = "Инженер по тестированию")
        val position: String
    )
}