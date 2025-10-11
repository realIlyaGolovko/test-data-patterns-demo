package com.example.test_data_patterns_demo.web.controller

import com.example.test_data_patterns_demo.domain.exception.UserAlreadyExistsException
import com.example.test_data_patterns_demo.domain.exception.UserNotFoundException
import com.example.test_data_patterns_demo.web.dto.InternalServerErrorResponse
import com.example.test_data_patterns_demo.web.dto.ValidationErrorResponse
import jakarta.servlet.http.HttpServletRequest
import mu.KLogging
import org.springframework.http.HttpStatus
import org.springframework.http.converter.HttpMessageNotReadableException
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
    ): ValidationErrorResponse {
        val errorMessage = ex.bindingResult.fieldErrors.joinToString { error ->
            error.defaultMessage ?: "Ошибка валидации"
        }

        logger.warn { "Ошибка валидации: $errorMessage, path=${request.requestURI}" }

        return ValidationErrorResponse(
            status = HttpStatus.BAD_REQUEST.value(),
            message = errorMessage,
            path = request.requestURI
        )
    }

    @ExceptionHandler(UserAlreadyExistsException::class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    fun handleUserAlreadyExists(
        ex: UserAlreadyExistsException,
        request: HttpServletRequest
    ): ValidationErrorResponse {
        logger.warn { "Конфликт при создании пользователя: ${ex.message}, path=${request.requestURI}" }

        return ValidationErrorResponse(
            status = HttpStatus.BAD_REQUEST.value(),
            message = ex.message ?: "Пользователь с такими данными уже существует",
            path = request.requestURI
        )
    }

    @ExceptionHandler(UserNotFoundException::class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    fun handleUserNotFound(
        ex: UserNotFoundException,
        request: HttpServletRequest
    ): ValidationErrorResponse {
        logger.warn { "Пользователь не найден: ${ex.message}, path=${request.requestURI}" }

        return ValidationErrorResponse(
            status = HttpStatus.NOT_FOUND.value(),
            message = ex.message ?: "Пользователь не найден",
            path = request.requestURI
        )
    }

    @ExceptionHandler(HttpMessageNotReadableException::class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    fun handleHttpMessageNotReadable(
        ex: HttpMessageNotReadableException,
        request: HttpServletRequest
    ): ValidationErrorResponse {
        logger.warn { "Некорректный JSON или отсутствуют обязательные поля: ${ex.message}, path=${request.requestURI}" }

        return ValidationErrorResponse(
            status = HttpStatus.BAD_REQUEST.value(),
            message = "Некорректный запрос: отсутствуют или неверно указаны обязательные поля",
            path = request.requestURI
        )
    }

    @ExceptionHandler(Exception::class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    fun handleGenericException(
        ex: Exception,
        request: HttpServletRequest
    ): InternalServerErrorResponse {
        logger.error(ex) { "Непредвиденная ошибка: ${ex.message}, path=${request.requestURI}" }

        return InternalServerErrorResponse(
            status = HttpStatus.INTERNAL_SERVER_ERROR.value(),
            message = "Произошла непредвиденная ошибка",
            path = request.requestURI
        )
    }

    companion object : KLogging()
}