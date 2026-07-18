package com.studysiege.backend.model



import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.index.Indexed
import org.springframework.data.mongodb.core.mapping.Document

@Document(collection = "users")
data class User(

    @Id
    val id: String? = null,

    @Indexed(unique = true)
    val studyId: String,

    val password: String,

    val tasks: List<Task> = emptyList()
)