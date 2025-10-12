package com.example.test_data_patterns_demo.web.mapper

import com.example.test_data_patterns_demo.domain.model.User
import com.example.test_data_patterns_demo.web.dto.UserRegistrationRequest
import com.example.test_data_patterns_demo.web.dto.UserResponse

fun UserRegistrationRequest.toEntity(): User {
    return User(
        account = com.example.test_data_patterns_demo.domain.model.AccountData(
            login = this.account.login,
            password = this.account.password
        ),
        personalData = com.example.test_data_patterns_demo.domain.model.PersonalData(
            lastName = this.personalData.lastName,
            firstName = this.personalData.firstName,
            middleName = this.personalData.middleName,
            email = this.personalData.email,
            phone = this.personalData.phone,
            country = this.personalData.country,
            city = this.personalData.city
        ),
        organizationData = com.example.test_data_patterns_demo.domain.model.OrganizationData(
            organization = this.organizationData.organization,
            companyName = this.organizationData.companyName,
            badgeCompanyName = this.organizationData.badgeCompanyName,
            position = this.organizationData.position
        )
    )
}

fun User.toResponse(): UserResponse {
    return UserResponse(
        id = this.id!!,
        account = UserResponse.AccountResponse(
            login = this.account.login
        ),
        personalData = UserResponse.PersonalDataResponse(
            lastName = this.personalData.lastName,
            firstName = this.personalData.firstName,
            middleName = this.personalData.middleName,
            email = this.personalData.email,
            phone = this.personalData.phone,
            country = this.personalData.country,
            city = this.personalData.city
        ),
        organizationData = UserResponse.OrganizationDataResponse(
            organization = this.organizationData.organization,
            companyName = this.organizationData.companyName,
            badgeCompanyName = this.organizationData.badgeCompanyName,
            position = this.organizationData.position
        )
    )
}