package com.sharma.bookmyslot_jetpack.model

data class JobSlot(
    val jobId: String = "",
    val adminId: String = "",
    val title: String = "",
    val teamName: String = "",
    val skills: String = "",
   // val availableSlots: Int,
    val dateAdded : Long = System.currentTimeMillis()
)
