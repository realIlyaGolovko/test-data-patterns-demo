package com.example.test_data_patterns_demo.web.controller

import com.example.test_data_patterns_demo.domain.service.UserService
import com.example.test_data_patterns_demo.web.dto.ErrorResponse
import com.example.test_data_patterns_demo.web.dto.UserRegistrationRequest
import com.example.test_data_patterns_demo.web.dto.UserRegistrationResponse
import com.example.test_data_patterns_demo.web.dto.UserResponse
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/users")
@Tag(name = "Управление пользователями", description = "API для регистрации и управления пользователями")
class UserController(private val userService: UserService) {

    @Operation(
        summary = "Регистрация нового пользователя",
        description = "Создает нового пользователя в системе. Проверяет уникальность логина и email."
    )
    @ApiResponses(
        value = [
            ApiResponse(
                responseCode = "201",
                description = "Пользователь успешно создан",
                content = [Content(schema = Schema(implementation = UserRegistrationResponse::class))]
            ),
            ApiResponse(
                responseCode = "400",
                description = "Ошибка валидации или пользователь уже существует",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))]
            ),
            ApiResponse(
                responseCode = "500",
                description = "Внутренняя ошибка сервера",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))]
            )
        ]
    )
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    fun registerUser(
        @Parameter(description = "Данные для регистрации пользователя", required = true)
        @Valid @RequestBody request: UserRegistrationRequest
    ): UserRegistrationResponse {
        return userService.registerUser(request)
    }

    @Operation(
        summary = "Получить пользователя по логину",
        description = "Возвращает информацию о пользователе по его логину."
    )
    @ApiResponses(
        value = [
            ApiResponse(
                responseCode = "200",
                description = "Пользователь найден",
                content = [Content(schema = Schema(implementation = UserResponse::class))]
            ),
            ApiResponse(
                responseCode = "404",
                description = "Пользователь не найден",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))]
            ),
            ApiResponse(
                responseCode = "500",
                description = "Внутренняя ошибка сервера",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))]
            )
        ]
    )
    @GetMapping("/{login}")
    fun getUser(
        @Parameter(description = "Логин пользователя", required = true, example = "ivan_petrov")
        @PathVariable login: String
    ): UserResponse {
        return userService.getUserByLogin(login)
    }

    @Operation(
        summary = "Получить всех пользователей",
        description = "Возвращает список всех зарегистрированных пользователей."
    )
    @ApiResponses(
        value = [
            ApiResponse(
                responseCode = "200",
                description = "Список пользователей получен (может быть пустым)",
                content = [Content(schema = Schema(implementation = UserResponse::class))]
            ),
            ApiResponse(
                responseCode = "500",
                description = "Внутренняя ошибка сервера",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))]
            )
        ]
    )
    @GetMapping
    fun getAllUsers(): List<UserResponse> {
        return userService.getAllUsers()
    }
}