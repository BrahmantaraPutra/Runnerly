package com.example.runnerly.models

data class LogRunRequest (
    val userId : Int,
    val date :  String,
    val distance : Int,
    val duration : DurationRequest
)