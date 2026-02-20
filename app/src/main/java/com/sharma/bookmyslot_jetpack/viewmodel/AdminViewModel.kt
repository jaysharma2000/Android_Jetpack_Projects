package com.sharma.bookmyslot_jetpack.viewmodel

import android.content.Context
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sharma.bookmyslot_jetpack.model.InterviewSlot
import com.sharma.bookmyslot_jetpack.model.JobSlot
import com.sharma.bookmyslot_jetpack.repository.AuthRepository
import com.sharma.bookmyslot_jetpack.screens.sendInterviewEmail
import kotlinx.coroutines.launch

class AdminViewModel(private val repository: AuthRepository) : ViewModel(){
    var title  = mutableStateOf("")
    var teamName = mutableStateOf("")
    var skills = mutableStateOf("")

    var isLoading = mutableStateOf(false)
    var statusMessage = mutableStateOf<String?>(null)

    var jobList = mutableStateOf<List<JobSlot>>(emptyList())

    var editingJobId = mutableStateOf<String?>(null)

    var clickedJobRole = mutableStateOf<String?>(null)
    var selectedJobRoleSlots = mutableStateOf<List<InterviewSlot>>(emptyList())

    //for email
    var showBookingDialog = mutableStateOf(false)
    var candidateEmail = mutableStateOf("")
    var hrEmail = mutableStateOf("")
    var selectedSlotForEmail = mutableStateOf<JobSlot?>(null)

    fun uploadJobRole(onSuccess: () -> Unit){
        if(title.value.isEmpty() || teamName.value.isEmpty() || skills.value.isEmpty()){
            statusMessage.value = "Please fill all fields"
            return
        }

        viewModelScope.launch {
            isLoading.value = true
            val job = JobSlot(
                jobId = editingJobId.value ?: "",
                title = title.value,
                teamName = teamName.value,
                skills = skills.value
            )

            val result = if(editingJobId.value == null){
                repository.addJobRole(job)
            }else{
                repository.updateJobRole(editingJobId.value!!, job)
            }


            if(result.isSuccess){
                statusMessage.value = if(editingJobId.value == null) "Job Added Successfully" else "Updated Successfully"
                editingJobId.value = null
                onSuccess()
                getAllJobRoles()
            }else{
                statusMessage.value = result.exceptionOrNull()?.message
            }
        }
        isLoading.value = false
    }


    fun getAllJobRoles(){
       viewModelScope.launch {
           isLoading.value = true
           val result = repository.getAllJobs()
           if(result.isSuccess){
               jobList.value = result.getOrDefault(emptyList())
           }else{
               statusMessage.value = result.exceptionOrNull()?.message
           }
           isLoading.value = false
       }
    }

    fun prepareUpdate(job: JobSlot){
        editingJobId.value = job.jobId
        title.value = job.title
        teamName.value = job.teamName
        skills.value = job.skills
    }

    fun getInterviewSlotForSpecificJobRole(){
        val roleToSearch = clickedJobRole.value
        if (roleToSearch == null) return

        viewModelScope.launch {
            isLoading.value = true
            val result = repository.getInterviewSlotsForJobRole(roleToSearch)
            if(result.isSuccess){
                selectedJobRoleSlots.value = result.getOrDefault(emptyList())
            }
            isLoading.value = false
        }
    }


    fun deleteSelectedJobRole(jobRoleId : String, jobTitle : String){
        viewModelScope.launch {
            val result = repository.deleteJobRole(jobRoleId, jobTitle)
            if(result.isSuccess){
                getAllJobRoles()
            }
        }
    }

    fun onBookSlotClicked(slot: InterviewSlot, context: Context, candidateEmail: String, hrEmail: String) {
        viewModelScope.launch {
            isLoading.value = true

            // 1. Fetch the interviewer's email using the userId from the slot
            val interviewerEmail = repository.getUserEmailById(slot.userId) ?: "interviewer@company.com"

            // 2. Trigger the Email Intent
            sendInterviewEmail(
                context = context,
                candidateEmail = candidateEmail,
                hrEmail = hrEmail,
                interviewerEmail = interviewerEmail,
                jobSlot = slot
            )

            isLoading.value = false
        }
    }

}
