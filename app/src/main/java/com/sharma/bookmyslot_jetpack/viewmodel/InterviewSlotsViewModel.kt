package com.sharma.bookmyslot_jetpack.viewmodel

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.sharma.bookmyslot_jetpack.model.InterviewSlot
import com.sharma.bookmyslot_jetpack.repository.AuthRepository
import kotlinx.coroutines.launch

class InterviewSlotsViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = AuthRepository(application.applicationContext)

    var interviewerName = mutableStateOf("")
    var designation = mutableStateOf("")
    var selectedDate = mutableStateOf("")
    var selectedTime = mutableStateOf("")
    var selectedRole = mutableStateOf("")
    var isLoading = mutableStateOf(false)
    var statusMessage = mutableStateOf<String?>(null)

    var myInterviewSLots = mutableStateOf<List<InterviewSlot>>(emptyList())

    var editingInterviewSlotId = mutableStateOf<String?>(null)


    fun addInterviewSlot(onSuccess: () -> Unit){

        if(interviewerName.value.isEmpty() || designation.value.isEmpty() || selectedRole.value.isEmpty() || selectedDate.value.isEmpty() || selectedTime.value.isEmpty()){
            statusMessage.value = "Please fill all fields"
            return
        }

        viewModelScope.launch{

            isLoading.value = true
            val slot = InterviewSlot(
                id = editingInterviewSlotId.value ?: "",
                userId = repository.getCurrentUserId() ?: "",
                job_role = selectedRole.value,
                interviewer_name = interviewerName.value,
                designation = designation.value,
                interview_date = selectedDate.value,
                interview_time = selectedTime.value,
                booking_Status = "pending"
            )


            val result =  if(editingInterviewSlotId.value == null) repository.bookInterviewSlot(slot)
                          else repository.updateInterviewSlot(editingInterviewSlotId.value!!, slot)

            if(result.isSuccess){
                statusMessage.value = if(editingInterviewSlotId.value == null) "Slot Added Successfully" else "Slot Updated Successfully"
                editingInterviewSlotId.value = null
                isLoading.value = false
                getInterviewSLotsForLoggedInUser()
                onSuccess()
            }else{
                statusMessage.value = "Error: ${result.exceptionOrNull()?.message}"
                isLoading.value = false
            }
        }
    }

    fun getInterviewSLotsForLoggedInUser(){
        viewModelScope.launch {
            isLoading.value = true
            val result = repository.getMyInterviewSlots()
            if(result.isSuccess){
                myInterviewSLots.value = result.getOrDefault(emptyList())
            }
            isLoading.value = false
        }
    }

    fun deleteSlot(slotId : String){
        viewModelScope.launch {
            val result = repository.deleteInterviewSlot(slotId)
            if(result.isSuccess){
                getInterviewSLotsForLoggedInUser()
            }
        }
    }
}