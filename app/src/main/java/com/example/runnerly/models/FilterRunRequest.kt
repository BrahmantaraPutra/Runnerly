package com.example.runnerly.models

import java.util.Date

data class FilterRunRequest (
    val userId : Int,
    val startDate : String,
    val enDate : String
)