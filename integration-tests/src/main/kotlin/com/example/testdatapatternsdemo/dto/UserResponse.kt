package com.example.testdatapatternsdemo.dto

import java.util.*

data class UserResponse(
    val id: UUID,
    val login: String,
    val email: String
)