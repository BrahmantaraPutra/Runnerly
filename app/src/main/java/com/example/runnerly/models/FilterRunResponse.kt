package com.example.runnerly.models

data class FilterRunResponse (
    val id: Int,
    val userId : Int,
    val title : String,
    val activityType: String,
    val distance : Int,
    val duration: String,
    val averagePace : Double,
    val calories : Int,
    val endTime: String,
    val createAt: String,
    val username: String,
    val isPublic : String
)