package com.example.testdatapatternsdemo.api

import com.example.testdatapatternsdemo.dto.UserRegistrationRequest
import com.example.testdatapatternsdemo.dto.UserResponse
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface UserApi {
    @POST("/api/users/register")
    fun registerUser(@Body request: UserRegistrationRequest): Call<ResponseBody>

    @GET("/api/users/{login}")
    fun getUserByLogin(@Path("login") login: String): Call<UserResponse>

    @GET("/api/users")
    fun getAllUsers(): Call<List<UserResponse>>
}