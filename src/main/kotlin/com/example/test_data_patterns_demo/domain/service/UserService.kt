package com.example.test_data_patterns_demo.domain.service

import com.example.test_data_patterns_demo.domain.exception.UserAlreadyExistsException
import com.example.test_data_patterns_demo.domain.exception.UserNotFoundException
import com.example.test_data_patterns_demo.domain.repository.UserRepository
import com.example.test_data_patterns_demo.web.dto.UserRegistrationRequest
import com.example.test_data_patterns_demo.web.dto.UserRegistrationResponse
import com.example.test_data_patterns_demo.web.dto.UserResponse
import com.example.test_data_patterns_demo.web.mapper.toEntity
import com.example.test_data_patterns_demo.web.mapper.toResponse
import mu.KLogging
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class UserService(private val userRepository: UserRepository) {

    @Transactional
    fun registerUser(request: UserRegistrationRequest): UserRegistrationResponse {
        logger.info {
            "Попытка регистрации пользователя: login=${request.account.login}, email=${request.personalData.email}, " +
                    "phone=${request.personalData.phone}"
        }

        validateUserUniqueness(request)

        val savedUser = userRepository.save(request.toEntity())

        logger.info { "Пользователь успешно зарегистрирован: id=${savedUser.id}, login=${savedUser.account.login}" }

        return UserRegistrationResponse(
            userId = savedUser.id!!,
            status = "SUCCESS"
        )
    }

    @Transactional(readOnly = true)
    fun getUserByLogin(login: String): UserResponse {
        logger.debug { "Поиск пользователя по логину: $login" }

        val user = userRepository.findByAccountLogin(login)
            .orElseThrow {
                logger.warn { "Пользователь не найден: $login" }
                UserNotFoundException("Пользователь с логином '$login' не найден")
            }

        logger.debug { "Пользователь найден: id=${user.id}, login=${user.account.login}" }

        return user.toResponse()
    }

    @Transactional(readOnly = true)
    fun getAllUsers(): List<UserResponse> {
        logger.debug { "Запрос списка всех пользователей" }

        val users = userRepository.findAll().map { it.toResponse() }

        logger.debug { "Найдено пользователей: ${users.size}" }

        return users
    }

    private fun validateUserUniqueness(request: UserRegistrationRequest) {
        when {
            userRepository.existsByAccountLogin(request.account.login) -> {
                logger.warn { "Попытка регистрации с существующим логином: ${request.account.login}" }
                throw UserAlreadyExistsException("Пользователь с логином '${request.account.login}' уже существует")
            }
            userRepository.existsByPersonalDataEmail(request.personalData.email) -> {
                logger.warn { "Попытка регистрации с существующим email: ${request.personalData.email}" }
                throw UserAlreadyExistsException("Пользователь с email '${request.personalData.email}' уже существует")
            }
            userRepository.existsByPersonalDataPhone(request.personalData.phone) -> {
                logger.warn { "Попытка регистрации с существующим телефоном: ${request.personalData.phone}" }
                throw UserAlreadyExistsException("Пользователь с телефоном '${request.personalData.phone}' уже существует")
            }
        }
    }

    companion object : KLogging()
}