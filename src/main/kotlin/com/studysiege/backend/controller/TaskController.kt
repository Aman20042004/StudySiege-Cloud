package com.studysiege.backend.controller




import com.studysiege.backend.dto.TaskUploadRequest
import com.studysiege.backend.model.Task
import com.studysiege.backend.service.UserService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/tasks")
class TaskController(

    private val userService: UserService

) {

    @PostMapping("/upload")
    fun uploadTasks(

        @RequestBody request: TaskUploadRequest

    ): String {

        userService.uploadTasks(request)

        return "Tasks uploaded successfully"
    }

    @GetMapping("/download/{studyId}")
    fun downloadTasks(

        @PathVariable studyId: String

    ): List<Task> {

        return userService.downloadTasks(studyId)
    }
}