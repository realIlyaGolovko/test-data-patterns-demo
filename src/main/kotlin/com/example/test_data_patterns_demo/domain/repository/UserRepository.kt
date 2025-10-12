package com.example.test_data_patterns_demo.domain.repository

import com.example.test_data_patterns_demo.domain.model.User
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface UserRepository : JpaRepository<User, UUID> {
    fun existsByAccountLogin(login: String): Boolean
    fun existsByPersonalDataEmail(email: String): Boolean
    fun existsByPersonalDataPhone(phone: String): Boolean
    fun findByAccountLogin(login: String): Optional<User>
}