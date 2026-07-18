package com.example.studysiege.service

/*

import android.content.Context
import com.example.studysiege.notification.NotificationHelper
import com.example.studysiege.room.database.DatabaseProvider
import com.example.studysiege.room.entity.TaskEntity
import com.example.studysiege.viewModel.TaskViewModel


object TaskSessionManager {

    fun pauseTask(
        context: Context,
        task: TaskEntity
    ) {

        val taskDao =
            DatabaseProvider
                .getDatabase(context)
                .taskDao()

        val viewModel =
            TaskViewModel(taskDao)

        viewModel.pauseTask(task)

    //    NotificationHelper.stopTimerService(context)
    }

    fun resumeTask(
        context: Context,
        task: TaskEntity
    ) {

        val taskDao =
            DatabaseProvider
                .getDatabase(context)
                .taskDao()

        val viewModel =
            TaskViewModel(taskDao)

        viewModel.resumeTaskAndPauseOthers(task)

        NotificationHelper.startTimerService(
            context = context,
            title = task.title,
            taskId = ,
            type = task.type,
            mode = task.mode,
            elapsedSeconds = task.elapsedSeconds,
            lastResumeTime = System.currentTimeMillis()
        )
    }

    fun completeTask(
        context: Context,
        task: TaskEntity
    ) {

        val taskDao =
            DatabaseProvider
                .getDatabase(context)
                .taskDao()

        val viewModel =
            TaskViewModel(taskDao)

        viewModel.completeTask(task)

        NotificationHelper.stopTimerService(context)
    }

    suspend fun pauseById(
        context: Context,
        taskId: Int
    ) {

        val taskDao =
            DatabaseProvider
                .getDatabase(context)
                .taskDao()

        val task =
            taskDao.getTaskByIdOnce(taskId)
                ?: return

        pauseTask(
            context = context,
            task = task
        )
    }

    suspend fun resumeById(
        context: Context,
        taskId: Int
    ) {

        val taskDao =
            DatabaseProvider
                .getDatabase(context)
                .taskDao()

        val task =
            taskDao.getTaskByIdOnce(taskId)
                ?: return

        resumeTask(
            context = context,
            task = task
        )
    }

    suspend fun completeById(
        context: Context,
        taskId: Int
    ) {

        val taskDao =
            DatabaseProvider
                .getDatabase(context)
                .taskDao()

        val task =
            taskDao.getTaskByIdOnce(taskId)
                ?: return

        completeTask(
            context = context,
            task = task
        )
    }
}

 */