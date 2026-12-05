package com.example.cleanup.data

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.http.GET
import retrofit2.converter.kotlinx.serialization.asConverterFactory

@Serializable
data class GitHubCleaningTask(
    val title: String,
    val room: String,
    val scheduledDate: String,
    val priority: String,
    val isCompleted: Boolean = false
)

interface GitHubCleaningTasksApi {

    @GET("cleaning_tasks.json")
    suspend fun getCleaningTasks(): List<GitHubCleaningTask>
}

object GitHubCleaningTasksService {

    private val retrofit = Retrofit.Builder()
        .baseUrl(
            "https://raw.githubusercontent.com/Marius55XD/CleanUp_Mobile_Integration_CA3/master/"
        )
        .addConverterFactory(
            Json {
                ignoreUnknownKeys = true
            }.asConverterFactory("application/json".toMediaType())
        )
        .build()

    val api: GitHubCleaningTasksApi =
        retrofit.create(GitHubCleaningTasksApi::class.java)
}