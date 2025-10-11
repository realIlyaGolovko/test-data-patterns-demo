package com.example.testdatapatterndemo

import com.example.testdatapatternsdemo.api.HttpClient
import com.example.testdatapatternsdemo.assert.shouldBeSuccessfullyRegistered
import com.example.testdatapatternsdemo.assert.shouldHaveRegistrationError
import com.example.testdatapatternsdemo.dto.UserRegistrationRequest
import net.datafaker.Faker
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import java.util.*

class SharedMutableTestDataAntiPatternTest {

    private val userApi = HttpClient.createDefault()
    private val faker = Faker(Locale("ru"))

    private lateinit var testUser: UserRegistrationRequest

    @BeforeEach
    fun setUp() {
        testUser = UserRegistrationRequest(
            login = faker.name().username(),
            password = faker.internet().password(6, 12),
            email = faker.internet().emailAddress()
        )
    }

    @Test
    fun `should successfully register user with valid credentials`() {
        val response = userApi.registerUser(testUser)

        response.shouldBeSuccessfullyRegistered()
    }

    @Test
    fun `should accept registration when login meets minimum length requirement`() {
        val minLengthLoginUser = testUser.copy(login = faker.name().username().substring(0, 3))

        val response = userApi.registerUser(minLengthLoginUser)

        response.shouldBeSuccessfullyRegistered()
    }

    @Test
    fun `should successfully register when login has maximum allowed length`() {
        val maxLengthLoginUser = testUser.copy(login = faker.lorem().characters(50))

        val response = userApi.registerUser(maxLengthLoginUser)

        response.shouldBeSuccessfullyRegistered()
    }

    @Test
    fun `should successfully register when password has minimum allowed length`() {
        val minLengthPasswordUser = testUser.copy(password = faker.lorem().characters(6))

        val response = userApi.registerUser(minLengthPasswordUser)

        response.shouldBeSuccessfullyRegistered()
    }

    @Test
    fun `should successfully register when password has maximum allowed length`() {
        val maxLengthPasswordUser = testUser.copy(password = faker.internet().password(6, 12))

        val response = userApi.registerUser(maxLengthPasswordUser)

        response.shouldBeSuccessfullyRegistered()
    }

    @Test
    fun `should prevent registration when user login already exists`() {
        userApi.registerUser(testUser)

        val duplicateLoginUser = testUser.copy(
            password = faker.internet().password(6, 12),
            email = faker.internet().emailAddress()
        )

        val response = userApi.registerUser(duplicateLoginUser)

        response.shouldHaveRegistrationError("Пользователь с логином '${testUser.login}' уже существует")
    }

    @Test
    fun `should prevent registration when user email already exists`() {
        userApi.registerUser(testUser)

        val duplicateEmailUser = UserRegistrationRequest(
            login = faker.name().username(),
            password = faker.internet().password(6, 12),
            email = testUser.email
        )

        val response = userApi.registerUser(duplicateEmailUser)

        response.shouldHaveRegistrationError("Пользователь с email '${testUser.email}' уже существует")
    }

    @Test
    fun `should reject registration when email format is invalid`() {
        val invalidEmailUser = testUser.copy(email = "not-an-email")

        val response = userApi.registerUser(invalidEmailUser)

        response.shouldHaveRegistrationError("Некорректный формат email")
    }

    @Test
    fun `should reject registration when login is empty`() {
        val emptyLoginUser = testUser.copy(login = "")

        val response = userApi.registerUser(emptyLoginUser)

        response.shouldHaveRegistrationError(
            "Логин не может быть пустым",
            "Логин должен быть от 3 до 50 символов"
        )
    }

    @Test
    fun `should reject registration when login is too short`() {
        val shortLoginUser = testUser.copy(login = "ab")

        val response = userApi.registerUser(shortLoginUser)

        response.shouldHaveRegistrationError("Логин должен быть от 3 до 50 символов")
    }

    @Test
    fun `should reject registration when login contains only whitespace`() {
        val blankLoginUser = testUser.copy(login = "  ")

        val response = userApi.registerUser(blankLoginUser)

        response.shouldHaveRegistrationError(
            "Логин должен быть от 3 до 50 символов",
            "Логин не может быть пустым"
        )
    }

    @Test
    fun `should reject registration when password is empty`() {
        val emptyPasswordUser = testUser.copy(password = "")

        val response = userApi.registerUser(emptyPasswordUser)

        response.shouldHaveRegistrationError(
            "Пароль должен быть не менее 6 символов",
            "Пароль не может быть пустым"
        )
    }

    @Test
    fun `should reject registration when password is too short`() {
        val shortPasswordUser = testUser.copy(password = "123")

        val response = userApi.registerUser(shortPasswordUser)

        response.shouldHaveRegistrationError("Пароль должен быть не менее 6 и не более 12 символов")
    }

    @Test
    fun `should reject registration when login is null`() {
        val nullLoginUser = testUser.copy(login = null)

        val response = userApi.registerUser(nullLoginUser)

        response.shouldHaveRegistrationError("Некорректный запрос: отсутствуют или неверно указаны обязательные поля")
    }

    @Test
    fun `should reject registration when password is null`() {
        val nullPasswordUser = testUser.copy(password = null)

        val response = userApi.registerUser(nullPasswordUser)

        response.shouldHaveRegistrationError("Некорректный запрос: отсутствуют или неверно указаны обязательные поля")
    }

    @Test
    fun `should reject registration when email is null`() {
        val nullEmailUser = testUser.copy(email = null)

        val response = userApi.registerUser(nullEmailUser)

        response.shouldHaveRegistrationError("Некорректный запрос: отсутствуют или неверно указаны обязательные поля")
    }

    @Test
    fun `should reject registration when all required fields are null`() {
        val allNullUser = UserRegistrationRequest(
            login = null,
            password = null,
            email = null
        )

        val response = userApi.registerUser(allNullUser)

        response.shouldHaveRegistrationError("Некорректный запрос: отсутствуют или неверно указаны обязательные поля")
    }

    @Test
    fun `should reject registration when login exceeds maximum length`() {
        val longLoginUser = testUser.copy(login = faker.lorem().characters(51))

        val response = userApi.registerUser(longLoginUser)

        response.shouldHaveRegistrationError("Логин должен быть от 3 до 50 символов")
    }

    @Test
    fun `should reject registration when password exceeds maximum length`() {
        val longPasswordUser = testUser.copy(password = faker.internet().password(13, 14))

        val response = userApi.registerUser(longPasswordUser)

        response.shouldHaveRegistrationError("Пароль должен быть не менее 6 и не более 12 символов")
    }

    @Test
    fun `should reject registration when password contains only whitespace`() {
        val whitespacePasswordUser = testUser.copy(password = "     ")

        val response = userApi.registerUser(whitespacePasswordUser)

        response.shouldHaveRegistrationError("Пароль не может быть пустым", "Пароль должен быть не менее 6 символов")
    }

    @Test
    fun `should reject registration when email missing at symbol`() {
        val invalidEmailUser = testUser.copy(email = "invalid-email.example.com")

        val response = userApi.registerUser(invalidEmailUser)

        response.shouldHaveRegistrationError("Некорректный формат email")
    }

    @Test
    fun `should reject registration when email missing domain part`() {
        val invalidEmailUser = testUser.copy(email = "test@")

        val response = userApi.registerUser(invalidEmailUser)

        response.shouldHaveRegistrationError("Некорректный формат email")
    }

    @Test
    fun `should reject registration with multiple validation errors`() {
        val invalidUser = UserRegistrationRequest(
            login = "",
            password = "123",
            email = "invalid-email"
        )

        val response = userApi.registerUser(invalidUser)

        response.shouldHaveRegistrationError(
            "Логин не может быть пустым",
            "Логин должен быть от 3 до 50 символов",
            "Пароль должен быть не менее 6 символов",
            "Некорректный формат email"
        )
    }
}