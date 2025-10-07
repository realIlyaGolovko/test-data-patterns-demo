package com.example.test_data_patterns_demo.domain.exception

class UserAlreadyExistsException(message: String) : RuntimeException(message)
class UserNotFoundException(message: String) : RuntimeException(message)