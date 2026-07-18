package com.studysiege.backend.repository



import com.studysiege.backend.model.User
import org.springframework.data.mongodb.repository.MongoRepository
import org.springframework.stereotype.Repository

@Repository
interface UserRepository : MongoRepository<User, String> {

    fun existsByStudyId(studyId: String): Boolean

    fun findByStudyId(studyId: String): User?
}