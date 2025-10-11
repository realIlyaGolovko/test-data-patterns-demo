package com.example.test_data_patterns_demo.domain.repository

import com.example.test_data_patterns_demo.domain.model.User
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface UserRepository : JpaRepository<User, UUID> {
    fun existsByLogin(login: String): Boolean
    fun existsByEmail(email: String): Boolean
    fun findByLogin(login: String): Optional<User>
    fun existsByPhone(phone: String): Boolean
}