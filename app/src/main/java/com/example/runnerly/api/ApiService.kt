package com.example.runnerly.api

import com.example.runnerly.models.*
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.Call
import  retrofit2.Callback
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

        @POST("api/Auth/register")
        fun register(@Body request: RegisterRequest): Call<RegisterResponse>

        @POST("api/Auth/login")
        fun login(@Body request: LoginRequest): Call<LoginResponse>

        @POST("api/Activities")
        fun logrun(@Body request: LogRunRequest): Call<LogRunResponse>


}