package com.example.test_data_patterns_demo.web.mapper

import com.example.test_data_patterns_demo.domain.model.User
import com.example.test_data_patterns_demo.web.dto.UserRegistrationRequest
import com.example.test_data_patterns_demo.web.dto.UserResponse

fun UserRegistrationRequest.toEntity(): User {
    return User(
        login = this.login,
        password = this.password,
        email = this.email,
        phone = this.phone
    )
}

fun User.toResponse(): UserResponse {
    return UserResponse(
        id = this.id!!,
        login = this.login,
        email = this.email,
        phone = this.phone
    )
}