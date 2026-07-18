package com.studysiege.backend.dto

import com.studysiege.backend.model.Task


data class TaskUploadRequest(

    val studyId: String,

    val tasks: List<Task>
)