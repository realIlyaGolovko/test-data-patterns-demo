package com.example.testdatapatternsdemo.dto

data class UserRegistrationRequest(
    val login: String,
    val password: String,
    val email: String
)