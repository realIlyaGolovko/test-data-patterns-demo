package com.example.testdatapatternsdemo.dto

import java.util.*

data class UserResponse(
    val id: UUID,
    val account: AccountResponse,
    val personalData: PersonalDataResponse,
    val organizationData: OrganizationDataResponse
) {
    data class AccountResponse(
        val login: String
    )

    data class PersonalDataResponse(
        val lastName: String,
        val firstName: String,
        val middleName: String?,
        val email: String,
        val phone: String,
        val country: String,
        val city: String
    )

    data class OrganizationDataResponse(
        val organization: String,
        val companyName: String,
        val badgeCompanyName: String?,
        val position: String
    )
}