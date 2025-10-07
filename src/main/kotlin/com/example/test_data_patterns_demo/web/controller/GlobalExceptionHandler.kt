package com.example.test_data_patterns_demo.web.controller

import com.example.test_data_patterns_demo.domain.exception.UserAlreadyExistsException
import com.example.test_data_patterns_demo.domain.exception.UserNotFoundException
import com.example.test_data_patterns_demo.web.dto.ErrorResponse
import jakarta.servlet.http.HttpServletRequest
import mu.KLogging
import org.springframework.http.HttpStatus
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestControllerAdvice


@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException::class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    fun handleValidationException(
        ex: MethodArgumentNotValidException,
        request: HttpServletRequest
    ): ErrorResponse {
        val errorMessage = ex.bindingResult.fieldErrors.joinToString { error ->
            error.defaultMessage ?: "Ошибка валидации"
        }

        logger.warn { "Ошибка валидации: $errorMessage, path=${request.requestURI}" }

        return ErrorResponse(
            status = HttpStatus.BAD_REQUEST.value(),
            error = "Ошибка валидации",
            message = errorMessage,
            path = request.requestURI
        )
    }

    @ExceptionHandler(UserAlreadyExistsException::class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    fun handleUserAlreadyExists(
        ex: UserAlreadyExistsException,
        request: HttpServletRequest
    ): ErrorResponse {
        logger.warn { "Конфликт при создании пользователя: ${ex.message}, path=${request.requestURI}" }

        return ErrorResponse(
            status = HttpStatus.BAD_REQUEST.value(),
            error = "Ошибка создания пользователя",
            message = ex.message ?: "Пользователь с такими данными уже существует",
            path = request.requestURI
        )
    }

    @ExceptionHandler(UserNotFoundException::class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    fun handleUserNotFound(
        ex: UserNotFoundException,
        request: HttpServletRequest
    ): ErrorResponse {
        logger.warn { "Пользователь не найден: ${ex.message}, path=${request.requestURI}" }

        return ErrorResponse(
            status = HttpStatus.NOT_FOUND.value(),
            error = "Пользователь не найден",
            message = ex.message ?: "Пользователь не найден",
            path = request.requestURI
        )
    }

    @ExceptionHandler(Exception::class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    fun handleGenericException(
        ex: Exception,
        request: HttpServletRequest
    ): ErrorResponse {
        logger.error(ex) { "Непредвиденная ошибка: ${ex.message}, path=${request.requestURI}" }

        return ErrorResponse(
            status = HttpStatus.INTERNAL_SERVER_ERROR.value(),
            error = "Внутренняя ошибка сервера",
            message = "Произошла непредвиденная ошибка",
            path = request.requestURI
        )
    }

    companion object : KLogging()
}