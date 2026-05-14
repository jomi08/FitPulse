package com.example.fitpulse.data

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Path
import retrofit2.http.Query

interface ExerciseApiService {

    // get exercises by body part
    @GET("exercises/bodyPart/{bodyPart}")
    suspend fun getExercisesByBodyPart(
        @Path("bodyPart") bodyPart: String,
        @Header("X-RapidAPI-Key") apiKey: String = ExerciseApi.API_KEY,
        @Header("X-RapidAPI-Host") apiHost: String = ExerciseApi.API_HOST,
        @Query("limit") limit: Int = 20,
        @Query("offset") offset: Int = 0
    ): List<Exercise>

    // search exercises by name
    @GET("exercises/name/{name}")
    suspend fun searchExercises(
        @Path("name") name: String,
        @Header("X-RapidAPI-Key") apiKey: String = ExerciseApi.API_KEY,
        @Header("X-RapidAPI-Host") apiHost: String = ExerciseApi.API_HOST,
        @Query("limit") limit: Int = 20
    ): List<Exercise>

    // get all body parts
    @GET("exercises/bodyPartList")
    suspend fun getBodyParts(
        @Header("X-RapidAPI-Key") apiKey: String = ExerciseApi.API_KEY,
        @Header("X-RapidAPI-Host") apiHost: String = ExerciseApi.API_HOST
    ): List<String>
}

object ExerciseApi {
    // Free tier from RapidAPI — sign up at rapidapi.com
    // search "ExerciseDB" — free plan gives 500 requests/day
    const val API_KEY  = "2944eab82dmsh761bcaa006c5233p108ba2jsn89fcbd804baf"
    const val API_HOST = "exercisedb.p.rapidapi.com"
    private const val BASE_URL = "https://exercisedb.p.rapidapi.com/"

    val service: ExerciseApiService by lazy {
        val logging = HttpLoggingInterceptor()
            .apply { level = HttpLoggingInterceptor.Level.BASIC }

        val client = OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()

        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ExerciseApiService::class.java)
    }
}