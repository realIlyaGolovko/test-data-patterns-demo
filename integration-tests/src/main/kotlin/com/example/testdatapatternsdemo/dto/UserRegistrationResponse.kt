package com.example.testdatapatternsdemo.dto

import com.fasterxml.jackson.annotation.JsonProperty
import java.util.*

data class UserRegistrationResponse(
    @JsonProperty("userId") val userId: String,
    @JsonProperty("status") val status: String
) {
    fun getUserIdAsUUID(): UUID = UUID.fromString(userId)
}