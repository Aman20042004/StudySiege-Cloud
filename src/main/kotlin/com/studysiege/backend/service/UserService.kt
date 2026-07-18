package com.studysiege.backend.service


import com.studysiege.backend.dto.AuthResponse
import com.studysiege.backend.dto.LoginRequest
import com.studysiege.backend.dto.RegisterRequest
import com.studysiege.backend.model.User
import com.studysiege.backend.repository.UserRepository
import org.springframework.stereotype.Service

import com.studysiege.backend.dto.TaskUploadRequest
import com.studysiege.backend.model.Task

@Service
class UserService(
    private val userRepository: UserRepository
) {

    fun register(request: RegisterRequest): AuthResponse {

        if (userRepository.existsByStudyId(request.studyId)) {
            return AuthResponse(
                success = false,
                message = "Study ID already exists"
            )
        }

        val user = User(
            studyId = request.studyId,
            password = request.password
        )

        userRepository.save(user)

        return AuthResponse(
            success = true,
            message = "Registration successful"
        )
    }

    fun login(request: LoginRequest): AuthResponse {

        val user = userRepository.findByStudyId(request.studyId)
            ?: return AuthResponse(false, "User not found")

        if (user.password != request.password) {
            return AuthResponse(false, "Incorrect password")
        }

        return AuthResponse(true, "Login successful")
    }

    fun uploadTasks(request: TaskUploadRequest) {

        val user = userRepository.findByStudyId(request.studyId)
            ?: throw RuntimeException("User not found")

        val newTasks = request.tasks.map {

            Task(
                id = it.id,
                title = it.title,
                type = it.type,
                status = it.status,
                mode = it.mode,
                elapsedSeconds = it.elapsedSeconds,
                targetDuration = it.targetDuration,
                createdAt = it.createdAt,
                completedAt = it.completedAt,
                lastResumeTime = it.lastResumeTime,
                isSynced = true
            )
        }

        val updatedUser = user.copy(
            tasks = user.tasks + newTasks
        )

        userRepository.save(updatedUser)
    }

    fun downloadTasks(studyId: String): List<Task> {

        val user = userRepository.findByStudyId(studyId)
            ?: throw RuntimeException("User not found")

        return user.tasks.map {

            Task(
                id = it.id,
                title = it.title,
                type = it.type,
                status = it.status,
                mode = it.mode,
                elapsedSeconds = it.elapsedSeconds,
                targetDuration = it.targetDuration,
                createdAt = it.createdAt,
                completedAt = it.completedAt,
                lastResumeTime = it.lastResumeTime,
                isSynced = true
            )
        }
    }

}