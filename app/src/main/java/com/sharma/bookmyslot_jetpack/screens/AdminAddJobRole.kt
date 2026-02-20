package com.sharma.bookmyslot_jetpack.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.sharma.bookmyslot_jetpack.viewmodel.AdminViewModel

//@Preview(showBackground = true)
@Composable
fun AdminAddJobRole(modifier: Modifier = Modifier, navController: NavController, viewModel: AdminViewModel) {

//    var title by remember { mutableStateOf("") }
//    var positionName by remember{ mutableStateOf("") }
//    var skills by remember{ mutableStateOf("") }
    val context = LocalContext.current
    val isEditing = viewModel.editingJobId.value != null

    Box(
        modifier = Modifier.fillMaxSize().background(Color(0xFAF55050)),
        contentAlignment = Alignment.Center
    ){
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = if(isEditing) "Update Job Role" else "Add Job Role", fontSize = 23.sp,
                fontWeight = FontWeight.Bold, color = Color.White)

            Spacer(modifier = Modifier.padding(10.dp))

            OutlinedTextField(
                value = viewModel.title.value,
                onValueChange = {viewModel.title.value = it},
                label = {Text("Job Title")},
                modifier = Modifier.fillMaxWidth(0.8f),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.White,
                    unfocusedBorderColor = Color.White.copy(alpha = 0.7f),
                    focusedLabelColor = Color.White,
                    unfocusedLabelColor = Color.White,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White

                )
            )

            Spacer(modifier = Modifier.padding(10.dp))

            OutlinedTextField(
                value = viewModel.teamName.value,
                onValueChange = {viewModel.teamName.value = it},
                label = { Text("Team Name") },
                modifier = Modifier.fillMaxWidth(0.8f),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.White,
                    unfocusedBorderColor = Color.White.copy(alpha = 0.7f),
                    focusedLabelColor = Color.White,
                    unfocusedLabelColor = Color.White,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                )
            )

            Spacer(modifier = Modifier.padding(10.dp))

            OutlinedTextField(
                value = viewModel.skills.value,
                onValueChange = {viewModel.skills.value = it},
                label = { Text("Skills Required") },
                modifier = Modifier.fillMaxWidth(0.8f),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.White,
                    unfocusedBorderColor = Color.White.copy(alpha = 0.7f),
                    focusedLabelColor = Color.White,
                    unfocusedLabelColor = Color.White,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                )
            )

            Spacer(modifier = Modifier.padding(15.dp))

            androidx.compose.material3.Button(
                onClick = {
                    navController.popBackStack()
                    viewModel.uploadJobRole {
                        viewModel.title.value = ""
                        viewModel.teamName.value = ""
                        viewModel.skills.value = ""
                    }
                },
                modifier = Modifier.fillMaxWidth(0.8f).size(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Color(0xFFF55050)
                ),
                enabled = !viewModel.isLoading.value
            ) {
                if(viewModel.isLoading.value){
                    CircularProgressIndicator(color = Color(0xFFF55050), modifier = Modifier.size(24.dp))
                }else{
                    Text(
                        text = if(isEditing) "Update Job Role" else "Add Job Role",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }

    viewModel.statusMessage.value?.let{
        LaunchedEffect(it) {
            Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
            viewModel.statusMessage.value = null
        }
    }
}


