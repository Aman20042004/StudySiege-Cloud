package com.studysiege.backend.dto




import jakarta.validation.constraints.NotBlank

data class LoginRequest(

    @field:NotBlank(message = "Study ID is required")
    val studyId: String,

    @field:NotBlank(message = "Password is required")
    val password: String
)