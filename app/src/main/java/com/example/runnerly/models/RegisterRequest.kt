package com.example.runnerly.models

data class RegisterRequest (
    val email : String,
    val password : String,
    val fullname : String,
    val age : Int
)