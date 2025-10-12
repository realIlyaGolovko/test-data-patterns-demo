package com.example.testdatapatternsdemo.dto

data class UserRegistrationRequest(
    val account: AccountRequest? = null,
    val personalData: PersonalDataRequest? = null,
    val organizationData: OrganizationDataRequest? = null
) {
    data class AccountRequest(
        val login: String? = null,
        val password: String? = null
    )

    data class PersonalDataRequest(
        val lastName: String? = null,
        val firstName: String? = null,
        val middleName: String? = null,
        val email: String? = null,
        val phone: String? = null,
        val country: String? = null,
        val city: String? = null
    )

    data class OrganizationDataRequest(
        val organization: String? = null,
        val companyName: String? = null,
        val badgeCompanyName: String? = null,
        val position: String? = null
    )
}