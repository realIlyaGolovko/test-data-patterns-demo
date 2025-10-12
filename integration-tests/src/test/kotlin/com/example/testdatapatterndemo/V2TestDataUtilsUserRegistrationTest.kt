package com.example.testdatapatterndemo

import com.example.testdatapatternsdemo.api.HttpClient
import com.example.testdatapatternsdemo.assert.shouldBeSuccessfullyRegistered
import com.example.testdatapatternsdemo.assert.shouldHaveRegistrationError
import com.example.testdatapatternsdemo.dto.UserRegistrationRequest
import com.example.testdatapatternsdemo.util.TestDataUtils
import org.junit.jupiter.api.Test

class V2TestDataUtilsUserRegistrationTest {

    private val userApi = HttpClient.createDefault()

    @Test
    fun `should successfully register user when provided valid credentials`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = TestDataUtils.randomMiddleName(),
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = TestDataUtils.randomOrganization(),
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldBeSuccessfullyRegistered()
    }

    @Test
    fun `should accept registration when login meets minimum length requirement`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin().substring(0, 3),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldBeSuccessfullyRegistered()
    }

    @Test
    fun `should successfully register when login has maximum allowed length`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomString(50),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldBeSuccessfullyRegistered()
    }

    @Test
    fun `should successfully register when password has minimum allowed length`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword(6)
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldBeSuccessfullyRegistered()
    }

    @Test
    fun `should successfully register when password has maximum allowed length`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword(12)
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldBeSuccessfullyRegistered()
    }

    @Test
    fun `should prevent duplicate registration when user login already exists`() {
        val firstUser = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )
        userApi.registerUser(firstUser)
        val secondUser = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = firstUser.account!!.login,
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(secondUser)

        response.shouldHaveRegistrationError("Пользователь с логином '${firstUser.account!!.login}' уже существует")
    }

    @Test
    fun `should prevent duplicate registration when user email already exists`() {
        val firstUser = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )
        userApi.registerUser(firstUser)
        val secondUser = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = firstUser.personalData!!.email,
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(secondUser)

        response.shouldHaveRegistrationError("Пользователь с email '${firstUser.personalData!!.email}' уже существует")
    }

    @Test
    fun `should prevent duplicate registration when user phone already exists`() {
        val firstUser = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )
        userApi.registerUser(firstUser)
        val secondUser = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = firstUser.personalData!!.phone,
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(secondUser)

        response.shouldHaveRegistrationError("Пользователь с телефоном '${firstUser.personalData!!.phone}' уже существует")
    }

    @Test
    fun `should reject registration when email format is invalid`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = "not-an-email",
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Некорректный формат email")
    }

    @Test
    fun `should reject registration when login is empty`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = "",
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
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
            account = UserRegistrationRequest.AccountRequest(
                login = "ab",
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Логин должен быть от 3 до 50 символов")
    }

    @Test
    fun `should reject registration when login contains only whitespace`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = "  ",
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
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
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = ""
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError(
            "Пароль должен быть не менее 6 символов", "Пароль не может быть пустым"
        )
    }

    @Test
    fun `should reject registration when password is too short`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = "123"
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Пароль должен быть не менее 6 и не более 12 символов")
    }

    @Test
    fun `should reject registration when account is null`() {
        val request = UserRegistrationRequest(
            account = null,
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Некорректный запрос: отсутствуют или неверно указаны обязательные поля")
    }

    @Test
    fun `should reject registration when personalData is null`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword()
            ),
            personalData = null,
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Некорректный запрос: отсутствуют или неверно указаны обязательные поля")
    }

    @Test
    fun `should reject registration when organizationData is null`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = null
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Некорректный запрос: отсутствуют или неверно указаны обязательные поля")
    }

    @Test
    fun `should reject registration when account login is null`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = null,
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Некорректный запрос: отсутствуют или неверно указаны обязательные поля")
    }

    @Test
    fun `should reject registration when account password is null`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = null
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Некорректный запрос: отсутствуют или неверно указаны обязательные поля")
    }

    @Test
    fun `should reject registration when personalData email is null`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = null,
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Некорректный запрос: отсутствуют или неверно указаны обязательные поля")
    }

    @Test
    fun `should reject registration when personalData phone is null`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = null,
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Некорректный запрос: отсутствуют или неверно указаны обязательные поля")
    }

    @Test
    fun `should reject registration when all required fields are null`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(null, null),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                null,
                null, null, null, null, null, null
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                null,
                null, null, null
            )
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Некорректный запрос: отсутствуют или неверно указаны обязательные поля")
    }

    @Test
    fun `should reject registration when login exceeds maximum length`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomString(51),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Логин должен быть от 3 до 50 символов")
    }

    @Test
    fun `should reject registration when password exceeds maximum length`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword(13)
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Пароль должен быть не менее 6 и не более 12 символов")
    }

    @Test
    fun `should reject registration when password contains only whitespace`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = "     "
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Пароль не может быть пустым", "Пароль должен быть не менее 6 символов")
    }

    @Test
    fun `should reject registration when phone is empty`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = "",
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Телефон не может быть пустым")
    }

    @Test
    fun `should reject registration when email missing at symbol`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = "invalid-email.example.com",
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Некорректный формат email")
    }

    @Test
    fun `should reject registration when email missing domain part`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = "test@",
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Некорректный формат email")
    }

    @Test
    fun `should reject registration with multiple validation errors`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest("", "123"),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                "", "", null,
                "invalid-email", "", "", ""
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                "", "",
                null, ""
            )
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError(
            "Телефон не может быть пустым",
            "Город не может быть пустым",
            "Логин должен быть от 3 до 50 символов",
            "Должность не может быть пустой",
            "Логин не может быть пустым",
            "Название компании не может быть пустым",
            "Имя не может быть пустым",
            "Пароль должен быть не менее 6 и не более 12 символов",
            "Организация не может быть пустой",
            "Страна не может быть пустой",
            "Фамилия не может быть пустой", "Некорректный формат email"
        )
    }

    @Test
    fun `should reject registration when last name is empty`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = "",
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Фамилия не может быть пустой")
    }

    @Test
    fun `should reject registration when first name is empty`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = "",
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Имя не может быть пустым")
    }

    @Test
    fun `should reject registration when country is empty`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = "",
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Страна не может быть пустой")
    }

    @Test
    fun `should reject registration when city is empty`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = ""
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Город не может быть пустым")
    }

    @Test
    fun `should reject registration when organization is empty`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = "",
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Организация не может быть пустой")
    }

    @Test
    fun `should reject registration when company name is empty`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = "",
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Название компании не может быть пустым")
    }

    @Test
    fun `should reject registration when position is empty`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = ""
            )
        )

        val response = userApi.registerUser(request)

        response.shouldHaveRegistrationError("Должность не может быть пустой")
    }

    @Test
    fun `should successfully register when middle name is null`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldBeSuccessfullyRegistered()
    }

    @Test
    fun `should successfully register when badge company name is null`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldBeSuccessfullyRegistered()
    }

    @Test
    fun `should successfully register when middle name is provided`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = TestDataUtils.randomMiddleName(),
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = null,
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldBeSuccessfullyRegistered()
    }

    @Test
    fun `should successfully register when badge company name is provided`() {
        val request = UserRegistrationRequest(
            account = UserRegistrationRequest.AccountRequest(
                login = TestDataUtils.randomLogin(),
                password = TestDataUtils.randomPassword()
            ),
            personalData = UserRegistrationRequest.PersonalDataRequest(
                lastName = TestDataUtils.randomLastName(),
                firstName = TestDataUtils.randomFirstName(),
                middleName = null,
                email = TestDataUtils.randomEmail(),
                phone = TestDataUtils.randomPhone(),
                country = TestDataUtils.randomCountry(),
                city = TestDataUtils.randomCity()
            ),
            organizationData = UserRegistrationRequest.OrganizationDataRequest(
                organization = TestDataUtils.randomOrganization(),
                companyName = TestDataUtils.randomOrganization(),
                badgeCompanyName = TestDataUtils.randomOrganization(),
                position = TestDataUtils.randomPosition()
            )
        )

        val response = userApi.registerUser(request)

        response.shouldBeSuccessfullyRegistered()
    }
}