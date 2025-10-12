package com.example.testdatapatternsdemo.util

import net.datafaker.Faker
import java.util.*

object TestDataUtils {
    private val faker = Faker(Locale("ru"))

    fun randomLogin(): String = faker.name().username()

    fun randomPassword(): String = faker.internet().password(6, 12)

    fun randomPassword(length: Int): String = faker.lorem().characters(length)

    fun randomEmail(): String = faker.internet().emailAddress()

    fun randomPhone(): String = faker.phoneNumber().phoneNumberNational()

    fun randomLastName(): String = faker.name().lastName()

    fun randomFirstName(): String = faker.name().firstName()

    fun randomMiddleName(): String = faker.name().firstName()

    fun randomCountry(): String = faker.address().country()

    fun randomCity(): String = faker.address().city()

    fun randomOrganization(): String = faker.company().name()

    fun randomPosition(): String = faker.job().position()

    fun randomString(length: Int): String = faker.lorem().characters(length)
}