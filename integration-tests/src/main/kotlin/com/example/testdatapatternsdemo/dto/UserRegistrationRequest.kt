package com.example.testdatapatternsdemo.dto

data class UserRegistrationRequest(
    val login: String? = null,
    val password: String? = null,
    val email: String? = null,
    val phone: String? = null,
)