package com.studysiege.backend.dto




import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Size

data class RegisterRequest(

    @field:NotBlank(message = "Study ID is required")
    @field:Size(min = 4, max = 20, message = "Study ID must be 4 to 20 characters")
    @field:Pattern(
        regexp = "^[A-Za-z0-9]+$",
        message = "Study ID can contain only letters and numbers"
    )
    val studyId: String,

    @field:NotBlank(message = "Password is required")
    @field:Size(min = 6, message = "Password must be at least 6 characters")
    val password: String
)