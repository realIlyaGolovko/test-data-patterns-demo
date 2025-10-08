package com.example.testdatapatterndemo

import com.example.testdatapatternsdemo.api.HttpClient
import com.example.testdatapatternsdemo.assert.shouldBeSuccessfullyRegistered
import com.example.testdatapatternsdemo.assert.shouldHaveRegistrationError
import com.example.testdatapatternsdemo.dto.UserRegistrationRequest
import net.datafaker.Faker
import org.junit.jupiter.api.Test
import java.util.*

class UserRegistrationTest {

    private val userApi = HttpClient.createDefault()
    private val faker = Faker(Locale("ru"))

    @Test
    fun `given valid user data when register user then returns success status`() {
        val request = UserRegistrationRequest(
            login = faker.name().username(),
            password = faker.internet().password(),
            email = faker.internet().emailAddress()
        )

        val response = userApi.registerUser(request)

        response.shouldBeSuccessfullyRegistered()
    }

    @Test
    fun `given duplicate login when register user then returns error`() {
        val firstUser = UserRegistrationRequest(
            login = faker.name().username(),
            password = faker.internet().password(),
            email = faker.internet().emailAddress()
        )
        userApi.registerUser(firstUser)

        val secondUser = UserRegistrationRequest(
            login = firstUser.login,
            password = faker.internet().password(),
            email = faker.internet().emailAddress()
        )

        val response = userApi.registerUser(secondUser)

        response.shouldHaveRegistrationError("Пользователь с логином '${firstUser.login}' уже существует")
    }

    @Test
    fun `given duplicate email when register user then returns error`() {
        val firstUser = UserRegistrationRequest(
            login = faker.name().username(),
            password = faker.internet().password(),
            email = faker.internet().emailAddress()
        )
        userApi.registerUser(firstUser)

        val secondUser = UserRegistrationRequest(
            login = faker.name().username(),
            password = faker.internet().password(),
            email = firstUser.email
        )

        val response = userApi.registerUser(secondUser)

        response.shouldHaveRegistrationError("Пользователь с email '${firstUser.email}' уже существует")
    }
}