package com.studysiege.backend.controller


import com.studysiege.backend.dto.AuthResponse
import com.studysiege.backend.dto.LoginRequest
import com.studysiege.backend.dto.RegisterRequest
import com.studysiege.backend.service.UserService
import org.springframework.web.bind.annotation.*
import jakarta.validation.Valid


@RestController
@RequestMapping("/api/auth")
class AuthController(
    private val userService: UserService
) {

    @PostMapping("/register")
    fun register(
        @Valid @RequestBody request: RegisterRequest
    ): AuthResponse {
        return userService.register(request)
    }

    @PostMapping("/login")
    fun login(
        @Valid @RequestBody request: LoginRequest
    ): AuthResponse {
        return userService.login(request)
    }
}