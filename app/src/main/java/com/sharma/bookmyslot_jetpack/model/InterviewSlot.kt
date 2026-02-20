package com.sharma.bookmyslot_jetpack.model

data class InterviewSlot(
    val id: String = "",
    val userId: String = "",
    val job_role : String = "",
    val interviewer_name : String = "",
    val designation : String = "",
    val interview_date : String = "",
    val interview_time : String = "",
    val booking_Status: String = "Pending"
)