package com.example.runnerly.models

data class LogRunResponse (
    val Id : Int,
    val userId : Int,
    val title : String,
    val activityType : String,
    val distance : Int,
    val duration : String,
    val averagePacec : Double,
    val calories : Int,
    val endTime : String,
    val isPublic : Boolean,
    val createAt : String
)