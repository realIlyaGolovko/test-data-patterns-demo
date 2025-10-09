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

    @Test
    fun `given exactly min length login when register then success`() {
        val request = UserRegistrationRequest(
            login = faker.name().username().substring(0, 3),
            password = faker.internet().password(6, 10),
            email = faker.internet().emailAddress()
        )

        val response = userApi.registerUser(request)

        response.shouldBeSuccessfullyRegistered()
    }

    @Test
    fun `given too short password when register then returns validation error`() {
        val request = UserRegistrationRequest(
            login = faker.name().username(),
            password = "123",
            email = faker.internet().emailAddress()
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Пароль должен быть не менее 6 символов")
    }

    @Test
    fun `given invalid email when register then returns validation error`() {
        val request = UserRegistrationRequest(
            login = faker.name().username(),
            password = faker.internet().password(),
            email = "not-an-email"
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Некорректный формат email")
    }

    @Test
    fun `given empty login when register then returns validation error`() {
        val request = UserRegistrationRequest(
            login = "",
            password = faker.internet().password(),
            email = faker.internet().emailAddress()
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError(
            "Логин не может быть пустым",
            "Логин должен быть от 3 до 50 символов"
        )
    }

    @Test
    fun `given too short login when register then returns validation error`() {
        val request = UserRegistrationRequest(
            login = faker.name().username().substring(0, 2),
            password = faker.internet().password(),
            email = faker.internet().emailAddress()
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Логин должен быть от 3 до 50 символов")
    }

    @Test
    fun `given blank login when register then returns validation error`() {
        val request = UserRegistrationRequest(
            login = "  ",
            password = faker.internet().password(),
            email = faker.internet().emailAddress()
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError(
            "Логин должен быть от 3 до 50 символов",
            "Логин не может быть пустым"
        )
    }

    @Test
    fun `given empty password when register then returns validation error`() {
        val request = UserRegistrationRequest(
            login = faker.name().username(),
            password = "",
            email = faker.internet().emailAddress()
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError(
            "Пароль должен быть не менее 6 символов", "Пароль не может быть пустым"
        )
    }
}