package com.example.testdatapatterndemo

import com.example.testdatapatternsdemo.api.HttpClient
import com.example.testdatapatternsdemo.dto.UserRegistrationRequest
import net.datafaker.Faker
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import java.util.*

class UserRegistrationTest {

    private val api = HttpClient.createDefault()
    private val faker = Faker(Locale("ru"))

    @Test
    fun `given valid user data when register user then returns success status`() {
        val request = UserRegistrationRequest(
            login = faker.name().username(),
            password = faker.internet().password(),
            email = faker.internet().emailAddress()
        )

        val response = api.registerUser(request)

        assertThat(response.code()).isEqualTo(201)
        assertThat(response.body()!!.status).isEqualTo("SUCCESS")
    }

    @Test
    fun `given duplicate login when register user then returns error`() {

        val firstUser = UserRegistrationRequest(
            login = faker.name().username(),
            password = faker.internet().password(),
            email = faker.internet().emailAddress()
        )
        api.registerUser(firstUser)
        val secondUser = UserRegistrationRequest(
            login = firstUser.login,
            password = faker.internet().password(),
            email = faker.internet().emailAddress()
        )

        val response = api.registerUser(secondUser)

        assertThat(response.code()).isEqualTo(400)
    }

    @Test
    fun `given duplicate email when register user then returns error`() {
        val firstUser = UserRegistrationRequest(
            login = faker.name().username(),
            password = faker.internet().password(),
            email = faker.internet().emailAddress()
        )
        api.registerUser(firstUser)
        val secondUser = UserRegistrationRequest(
            login = faker.name().username(),
            password = faker.internet().password(),
            email = firstUser.email
        )
        
        val response = api.registerUser(secondUser)

        assertThat(response.code()).isEqualTo(400)
    }
}