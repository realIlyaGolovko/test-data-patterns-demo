package com.example.testdatapatternsdemo.assert

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import io.kotest.assertions.asClue
import io.kotest.assertions.assertSoftly
import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe
import io.qameta.allure.Step
import okhttp3.ResponseBody
import retrofit2.Response

private val mapper = jacksonObjectMapper()

@Step("Успешная регистрация пользователя")
fun Response<ResponseBody>.shouldBeSuccessfullyRegistered() {
    assertSoftly {
        code() shouldBe 201
        val responseBody = body()
        responseBody shouldNotBe null

        val responseString = responseBody!!.string()
        val responseMap = mapper.readValue(responseString, Map::class.java) as Map<*, *>
        responseMap.asClue {
            responseMap["status"] shouldBe "SUCCESS"
        }
    }
}

@Step("Ошибка регистрации содержит одно из ожидаемых сообщений")
fun Response<ResponseBody>.shouldHaveRegistrationError(vararg expectedMessages: String) {
    assertSoftly {
        code() shouldBe 400
        val errorBody = errorBody()
        errorBody shouldNotBe null

        val errorString = errorBody!!.string()
        val errorMap = mapper.readValue(errorString, Map::class.java) as Map<*, *>

        val actualMessage = errorMap["message"] as String

        val foundMatch = expectedMessages.any { expected ->
            actualMessage.contains(expected)
        }

        if (!foundMatch) {
            throw AssertionError(
                "Сообщение об ошибке не содержит ожидаемых подстрок.\n" +
                        "Фактическое сообщение: '$actualMessage'\n" +
                        "Ожидаемые подстроки: ${expectedMessages.joinToString()}"
            )
        }
    }
}