package com.example.testdatapatterndemo

import com.example.testdatapatternsdemo.api.HttpClient
import com.example.testdatapatternsdemo.assert.shouldBeSuccessfullyRegistered
import com.example.testdatapatternsdemo.assert.shouldHaveRegistrationError
import com.example.testdatapatternsdemo.dto.UserRegistrationRequest
import net.datafaker.Faker
import org.junit.jupiter.api.Test
import java.util.*

class V1WithoutPatternsUserRegistrationTest {

    private val userApi = HttpClient.createDefault()
    private val faker = Faker(Locale("ru"))

    @Test
    fun `should successfully register user when provided valid credentials`() {
        val request = UserRegistrationRequest(
            login = faker.name().username(),
            password = faker.internet().password(6, 12),
            email = faker.internet().emailAddress(),
            phone = faker.phoneNumber().phoneNumberNational()
        )

        val response = userApi.registerUser(request)

        response.shouldBeSuccessfullyRegistered()
    }

    @Test
    fun `should accept registration when login meets minimum length requirement`() {
        val request = UserRegistrationRequest(
            login = faker.name().username().substring(3, 12),
            password = faker.internet().password(6, 12),
            email = faker.internet().emailAddress(),
            phone = faker.phoneNumber().phoneNumberNational()
        )

        val response = userApi.registerUser(request)

        response.shouldBeSuccessfullyRegistered()
    }

    @Test
    fun `should successfully register when login has maximum allowed length`() {
        val request = UserRegistrationRequest(
            login = faker.lorem().characters(50),
            password = faker.internet().password(6, 12),
            email = faker.internet().emailAddress(),
            phone = faker.phoneNumber().phoneNumberNational()
        )

        val response = userApi.registerUser(request)

        response.shouldBeSuccessfullyRegistered()
    }

    @Test
    fun `should successfully register when password has minimum allowed length`() {
        val request = UserRegistrationRequest(
            login = faker.name().username(),
            password = faker.lorem().characters(6),
            email = faker.internet().emailAddress(),
            phone = faker.phoneNumber().phoneNumberNational()
        )

        val response = userApi.registerUser(request)

        response.shouldBeSuccessfullyRegistered()
    }

    @Test
    fun `should successfully register when password has maximum allowed length`() {
        val request = UserRegistrationRequest(
            login = faker.name().username(),
            password = faker.internet().password(6, 12),
            email = faker.internet().emailAddress(),
            phone = faker.phoneNumber().phoneNumberNational()
        )

        val response = userApi.registerUser(request)

        response.shouldBeSuccessfullyRegistered()
    }

    @Test
    fun `should prevent duplicate registration when user login already exists`() {
        val firstUser = UserRegistrationRequest(
            login = faker.name().username(),
            password = faker.internet().password(6, 12),
            email = faker.internet().emailAddress(),
            phone = faker.phoneNumber().phoneNumberNational()
        )
        userApi.registerUser(firstUser)
        val secondUser = UserRegistrationRequest(
            login = firstUser.login,
            password = faker.internet().password(6, 12),
            email = faker.internet().emailAddress(),
            phone = faker.phoneNumber().phoneNumberNational()
        )

        val response = userApi.registerUser(secondUser)

        response.shouldHaveRegistrationError("Пользователь с логином '${firstUser.login}' уже существует")
    }

    @Test
    fun `should prevent duplicate registration when user email already exists`() {
        val firstUser = UserRegistrationRequest(
            login = faker.name().username(),
            password = faker.internet().password(6, 12),
            email = faker.internet().emailAddress(),
            phone = faker.phoneNumber().phoneNumberNational()
        )
        userApi.registerUser(firstUser)
        val secondUser = UserRegistrationRequest(
            login = faker.name().username(),
            password = faker.internet().password(6, 12),
            email = firstUser.email,
            phone = faker.phoneNumber().phoneNumberNational()
        )

        val response = userApi.registerUser(secondUser)

        response.shouldHaveRegistrationError("Пользователь с email '${firstUser.email}' уже существует")
    }

    @Test
    fun `should prevent duplicate registration when user phone already exists`() {
        val firstUser = UserRegistrationRequest(
            login = faker.name().username(),
            password = faker.internet().password(6, 12),
            email = faker.internet().emailAddress(),
            phone = faker.phoneNumber().phoneNumberNational()
        )
        userApi.registerUser(firstUser)
        val secondUser = UserRegistrationRequest(
            login = faker.name().username(),
            password = faker.internet().password(6, 12),
            email = faker.internet().emailAddress(),
            phone = firstUser.phone
        )

        val response = userApi.registerUser(secondUser)

        response.shouldHaveRegistrationError("Пользователь с телефоном '${firstUser.phone}' уже существует")
    }

    @Test
    fun `should reject registration when email format is invalid`() {
        val request = UserRegistrationRequest(
            login = faker.name().username(),
            password = faker.internet().password(),
            email = "not-an-email",
            phone = faker.phoneNumber().phoneNumberNational()
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Некорректный формат email")
    }

    @Test
    fun `should reject registration when login is empty`() {
        val request = UserRegistrationRequest(
            login = "",
            password = faker.internet().password(),
            email = faker.internet().emailAddress(),
            phone = faker.phoneNumber().phoneNumberNational()
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError(
            "Логин не может быть пустым",
            "Логин должен быть от 3 до 50 символов"
        )
    }

    @Test
    fun `should reject registration when login is too short`() {
        val request = UserRegistrationRequest(
            login = faker.name().username().substring(0, 2),
            password = faker.internet().password(),
            email = faker.internet().emailAddress(),
            phone = faker.phoneNumber().phoneNumberNational()
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Логин должен быть от 3 до 50 символов")
    }

    @Test
    fun `should reject registration when login contains only whitespace`() {
        val request = UserRegistrationRequest(
            login = "  ",
            password = faker.internet().password(),
            email = faker.internet().emailAddress(),
            phone = faker.phoneNumber().phoneNumberNational()
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError(
            "Логин должен быть от 3 до 50 символов",
            "Логин не может быть пустым"
        )
    }

    @Test
    fun `should reject registration when password is empty`() {
        val request = UserRegistrationRequest(
            login = faker.name().username(),
            password = "",
            email = faker.internet().emailAddress(),
            phone = faker.phoneNumber().phoneNumberNational()
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError(
            "Пароль должен быть не менее 6 символов", "Пароль не может быть пустым"
        )
    }

    @Test
    fun `should reject registration when password is too short`() {
        val request = UserRegistrationRequest(
            login = faker.name().username(),
            password = "123",
            email = faker.internet().emailAddress(),
            phone = faker.phoneNumber().phoneNumberNational()
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Пароль должен быть не менее 6 и не более 12 символов")
    }

    @Test
    fun `should reject registration when login is null`() {
        val request = UserRegistrationRequest(
            login = null,
            password = faker.internet().password(),
            email = faker.internet().emailAddress(),
            phone = faker.phoneNumber().phoneNumberNational()
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Некорректный запрос: отсутствуют или неверно указаны обязательные поля")
    }

    @Test
    fun `should reject registration when password is null`() {
        val request = UserRegistrationRequest(
            login = faker.name().username(),
            password = null,
            email = faker.internet().emailAddress(),
            phone = faker.phoneNumber().phoneNumberNational()
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Некорректный запрос: отсутствуют или неверно указаны обязательные поля")
    }

    @Test
    fun `should reject registration when email is null`() {
        val request = UserRegistrationRequest(
            login = faker.name().username(),
            password = faker.internet().password(),
            email = null,
            phone = faker.phoneNumber().phoneNumberNational()
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Некорректный запрос: отсутствуют или неверно указаны обязательные поля")
    }

    @Test
    fun `should reject registration when phone is null`() {
        val request = UserRegistrationRequest(
            login = faker.name().username(),
            password = faker.internet().password(),
            email = faker.internet().emailAddress(),
            phone = null
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Некорректный запрос: отсутствуют или неверно указаны обязательные поля")
    }

    @Test
    fun `should reject registration when all required fields are null`() {
        val request = UserRegistrationRequest(
            login = null,
            password = null,
            email = null,
            phone = null
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError(
            "Некорректный запрос: отсутствуют или неверно указаны обязательные поля"
        )
    }

    @Test
    fun `should reject registration when login exceeds maximum length`() {
        val request = UserRegistrationRequest(
            login = faker.lorem().characters(51),
            password = faker.internet().password(),
            email = faker.internet().emailAddress(),
            phone = faker.phoneNumber().phoneNumberNational()
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Логин должен быть от 3 до 50 символов")
    }

    @Test
    fun `should reject registration when password exceeds maximum length`() {
        val request = UserRegistrationRequest(
            login = faker.name().username(),
            password = faker.internet().password(13, 14),
            email = faker.internet().emailAddress(),
            phone = faker.phoneNumber().phoneNumberNational()
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Пароль должен быть не менее 6 и не более 12 символов")
    }

    @Test
    fun `should reject registration when password contains only whitespace`() {
        val request = UserRegistrationRequest(
            login = faker.name().username(),
            password = "     ",
            email = faker.internet().emailAddress(),
            phone = faker.phoneNumber().phoneNumberNational()
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Пароль не может быть пустым", "Пароль должен быть не менее 6 символов")
    }

    @Test
    fun `should reject registration when phone is empty`() {
        val request = UserRegistrationRequest(
            login = faker.name().username(),
            password = faker.internet().password(),
            email = faker.internet().emailAddress(),
            phone = ""
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Телефон не может быть пустым")
    }

    @Test
    fun `should reject registration when email missing at symbol`() {
        val request = UserRegistrationRequest(
            login = faker.name().username(),
            password = faker.internet().password(),
            email = "invalid-email.example.com",
            phone = faker.phoneNumber().phoneNumberNational()
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Некорректный формат email")
    }

    @Test
    fun `should reject registration when email missing domain part`() {
        val request = UserRegistrationRequest(
            login = faker.name().username(),
            password = faker.internet().password(),
            email = "test@",
            phone = faker.phoneNumber().phoneNumberNational()
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Некорректный формат email")
    }

    @Test
    fun `should reject registration with multiple validation errors`() {
        val request = UserRegistrationRequest(
            login = "",
            password = "123",
            email = "invalid-email",
            phone = ""
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError(
            "Логин не может быть пустым",
            "Логин должен быть от 3 до 50 символов",
            "Пароль должен быть не менее 6 символов",
            "Некорректный формат email",
            "Телефон не может быть пустым"
        )
    }
}