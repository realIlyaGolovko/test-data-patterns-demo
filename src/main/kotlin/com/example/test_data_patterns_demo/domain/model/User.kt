package com.example.test_data_patterns_demo.domain.model

import jakarta.persistence.*
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size
import java.util.*

@Entity
@Table(name = "users")
data class User(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    val id: UUID? = null,

    @Embedded
    val account: AccountData,

    @Embedded
    val personalData: PersonalData,

    @Embedded
    val organizationData: OrganizationData
)

@Embeddable
data class AccountData(
    @Column(unique = true, nullable = false)
    @NotBlank(message = "Login cannot be blank")
    @Size(min = 3, max = 50, message = "Login must be between 3 and 50 characters")
    val login: String,

    @Column(nullable = false)
    @NotBlank(message = "Password cannot be blank")
    @Size(min = 6, max = 12, message = "Password must be between 6 and 12 characters")
    val password: String
)

@Embeddable
data class PersonalData(
    @Column(nullable = false)
    @NotBlank(message = "Last name cannot be blank")
    val lastName: String,

    @Column(nullable = false)
    @NotBlank(message = "First name cannot be blank")
    val firstName: String,

    val middleName: String?,

    @Column(unique = true, nullable = false)
    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Email should be valid")
    val email: String,

    @Column(unique = true, nullable = false)
    @NotBlank(message = "Phone cannot be blank")
    val phone: String,

    @Column(nullable = false)
    @NotBlank(message = "Country cannot be blank")
    val country: String,

    @Column(nullable = false)
    @NotBlank(message = "City cannot be blank")
    val city: String
)

@Embeddable
data class OrganizationData(
    @Column(nullable = false)
    @NotBlank(message = "Organization cannot be blank")
    val organization: String,

    @Column(nullable = false)
    @NotBlank(message = "Company name cannot be blank")
    val companyName: String,

    val badgeCompanyName: String?,

    @Column(nullable = false)
    @NotBlank(message = "Position cannot be blank")
    val position: String
)