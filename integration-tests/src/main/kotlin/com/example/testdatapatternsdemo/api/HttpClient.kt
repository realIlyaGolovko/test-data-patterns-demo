package com.example.testdatapatternsdemo.api

import com.example.testdatapatternsdemo.dto.UserRegistrationRequest
import com.example.testdatapatternsdemo.dto.UserRegistrationResponse
import com.example.testdatapatternsdemo.dto.UserResponse
import com.fasterxml.jackson.databind.DeserializationFeature
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.module.kotlin.registerKotlinModule
import io.qameta.allure.Step
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.jackson.JacksonConverterFactory
import java.util.concurrent.TimeUnit

class HttpClient(baseUrl: String) {

    private val objectMapper: ObjectMapper = ObjectMapper().apply {
        registerKotlinModule()
        disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
        findAndRegisterModules()
    }

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(client)
        .addConverterFactory(JacksonConverterFactory.create(objectMapper))
        .build()

    private val userApi: UserApi = retrofit.create(UserApi::class.java)

    @Step("Регистрация пользователя {request.login}")
    fun registerUser(request: UserRegistrationRequest): Response<UserRegistrationResponse> {
        return userApi.registerUser(request).execute()
    }

    @Step("Получение пользователя по логину {login}")
    fun getUserByLogin(login: String): Response<UserResponse> {
        return userApi.getUserByLogin(login).execute()
    }

    @Step("Получение списка всех пользователей")
    fun getAllUsers(): Response<List<UserResponse>> {
        return userApi.getAllUsers().execute()
    }

    companion object {
        fun createDefault(): HttpClient = HttpClient("http://localhost:8080")
    }
}