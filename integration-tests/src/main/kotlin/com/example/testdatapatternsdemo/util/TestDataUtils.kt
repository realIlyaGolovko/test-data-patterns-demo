package com.example.testdatapatternsdemo.util

import net.datafaker.Faker
import java.util.*

object TestDataUtils {
    private val faker = Faker(Locale("ru"))

    fun randomLogin(): String = faker.name().username()

    fun randomPassword(): String = faker.internet().password(
        8, 16,
        true, true, true
    )

    fun randomEmail(): String = faker.internet().emailAddress()

    fun randomFullName(): String = faker.name().fullName()

    fun randomPhone(): String = faker.phoneNumber().phoneNumber()
}