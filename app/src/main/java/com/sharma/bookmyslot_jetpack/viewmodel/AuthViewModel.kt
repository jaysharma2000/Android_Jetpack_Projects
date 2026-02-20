package com.sharma.bookmyslot_jetpack.viewmodel

import android.app.Application
import android.widget.Toast
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.application
import androidx.lifecycle.viewModelScope
import com.google.rpc.context.AttributeContext.Auth
import com.sharma.bookmyslot_jetpack.model.JobSlot
import com.sharma.bookmyslot_jetpack.repository.AuthRepository
import kotlinx.coroutines.launch


class AuthViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = AuthRepository(application.applicationContext)

    var name = mutableStateOf("")
    var email = mutableStateOf("")
    var password = mutableStateOf("")

    var isLoading = mutableStateOf(false)
    var errorMessage = mutableStateOf<String?>(null)

    var jobList = mutableStateOf<List<JobSlot>>(emptyList())

    fun onLogin(onSuccess: (String) -> Unit){
        viewModelScope.launch {
            isLoading.value = true
            var result = repository.loginUser(email.value, password.value)
            isLoading.value = false
            if(result.isSuccess){
                val uid = com.google.firebase.auth.FirebaseAuth.getInstance().currentUser?.uid
                if(uid != null){
                    val role = repository.getUserRole(uid)
                    onSuccess(role)
                }
            }
            else errorMessage.value = result.exceptionOrNull()?.message
        }
    }

    fun onRegister(onSuccess: () -> Unit){
        viewModelScope.launch {
            isLoading.value = true
            var result = repository.registerUser(name.value, email.value, password.value)
            isLoading.value = false
            if(result.isSuccess) onSuccess()
            else errorMessage.value = result.exceptionOrNull()?.message
        }
    }

    fun getAllJobRoles(){
        viewModelScope.launch {
            isLoading.value = true
            val result = repository.getAllJobs()
            if(result.isSuccess){
                jobList.value = result.getOrDefault(emptyList())
            }else{
                errorMessage.value = result.exceptionOrNull()?.message
            }
            isLoading.value = false
        }
    }

    fun resetPassword(email: String){
        if(email.isEmpty()){
            errorMessage.value = "Please enter your email address"
            Toast.makeText(application.applicationContext, "Please enter your email address", Toast.LENGTH_SHORT).show()
            return
        }
        viewModelScope.launch {
            isLoading.value = true
            val result = repository.sendPasswordResetEmail(email)

            if(result.isSuccess){
                Toast.makeText(application.applicationContext, "Password reset email sent", Toast.LENGTH_SHORT).show()
            }else{
                errorMessage.value = result.exceptionOrNull()?.message ?: "Unknown error occurred"
                Toast.makeText(application.applicationContext, errorMessage.value, Toast.LENGTH_SHORT).show()
            }
        }
    }
}
