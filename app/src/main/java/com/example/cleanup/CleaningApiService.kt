package com.example.cleanup

import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.http.GET

private const val BASE_URL =
    "https://raw.githubusercontent.com/Marius55XD/CleanUp_Mobile_Integration_CA3/master/"

private val retrofit = Retrofit.Builder()
    .addConverterFactory(
        Json.asConverterFactory("application/json".toMediaType())
    )
    .baseUrl(BASE_URL)
    .build()

interface CleaningApiService {

    @GET("cleaning-tips.json")
    suspend fun getTips(): List<CleaningTip>
}

object CleaningApi {
    val retrofitService: CleaningApiService by lazy {
        retrofit.create(CleaningApiService::class.java)
    }
}