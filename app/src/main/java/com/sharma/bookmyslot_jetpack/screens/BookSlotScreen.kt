package com.sharma.bookmyslot_jetpack.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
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
import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.sharma.bookmyslot_jetpack.viewmodel.AuthViewModel
import com.sharma.bookmyslot_jetpack.viewmodel.InterviewSlotsViewModel
import java.text.SimpleDateFormat
import java.util.Date


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookSlotScreen(modifier: Modifier = Modifier, navController: NavController,
                   viewModel: AuthViewModel, interviewSlotsViewModel: InterviewSlotsViewModel) {

    val context = LocalContext.current
    LaunchedEffect(Unit) {
        viewModel.getAllJobRoles()
    }
    val jobRoles = viewModel.jobList.value.map { it.title }


    var expanded by remember { mutableStateOf(false) }

    //Date picker state
    var showDatePicker by remember { mutableStateOf(false) }
    var datePickerState = rememberDatePickerState()
    val formattedDate = datePickerState.selectedDateMillis?.let {
        SimpleDateFormat("dd MMM yyyy", java.util.Locale.getDefault()).format(Date(it))
    } ?: "Select Date"

    //Time Picker State
    var showTimePicker by remember { mutableStateOf(false) }
    val timePickerState = rememberTimePickerState()
    val formattedTime =
        "${timePickerState.hour}: ${timePickerState.minute.toString().padStart(2, '0')}"

    val isEditing = interviewSlotsViewModel.editingInterviewSlotId.value != null


    //UI Code
    Column(
        modifier = Modifier
            .fillMaxSize(1f)
            .background(Color(0xFFF55050).copy(alpha = 0.08f)),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
             if(isEditing) "Update Interview Slot" else "Book Interview Slot",
            modifier = Modifier.padding(top = 60.dp),
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold,
            fontFamily = androidx.compose.ui.text.font.FontFamily.SansSerif,
            letterSpacing = 0.5.sp,
            color = Color(0xFF333333),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.padding(20.dp))

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded },
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .padding(horizontal = 16.dp)
        ) {
            OutlinedTextField(
                value = interviewSlotsViewModel.selectedRole.value,
                onValueChange = {},
                readOnly = true,
                label = { Text("Select Job Role") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                jobRoles.forEach { role ->
                    DropdownMenuItem(
                        text = { Text(text = role) },
                        onClick = {
                            interviewSlotsViewModel.selectedRole.value = role
                            expanded = false
                        },
                        contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                    )
                }
            }
        }

        Spacer(modifier = Modifier.padding(10.dp))

        OutlinedTextField(
            value = interviewSlotsViewModel.interviewerName.value,
            onValueChange = { interviewSlotsViewModel.interviewerName.value = it },
            label = { Text("Interviewer Name") },
            modifier = Modifier.fillMaxWidth(0.82f),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Black,
                unfocusedBorderColor = Color.Black.copy(alpha = 0.7f),
                focusedLabelColor = Color.Black,
                unfocusedLabelColor = Color.Black,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            )
        )

        Spacer(modifier = Modifier.padding(10.dp))

        OutlinedTextField(
            value = interviewSlotsViewModel.designation.value,
            onValueChange = { interviewSlotsViewModel.designation.value = it },
            label = { Text("Designation") },
            modifier = Modifier.fillMaxWidth(0.82f),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Black,
                unfocusedBorderColor = Color.Black.copy(alpha = 0.7f),
                focusedLabelColor = Color.Black,
                unfocusedLabelColor = Color.Black,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            )
        )

        Spacer(modifier = Modifier.padding(10.dp))

        OutlinedTextField(
            value = interviewSlotsViewModel.selectedDate.value,
            onValueChange = {interviewSlotsViewModel.selectedDate.value = it},
            readOnly = true,
            label = { Text("Interview Date") },
            trailingIcon = {
                IconButton(onClick = { showDatePicker = true }) {
                    Icon(Icons.Default.DateRange, contentDescription = "Select Date")
                }
            },
            modifier = Modifier
                .fillMaxWidth(0.82f)
                .align(Alignment.CenterHorizontally)
                .wrapContentWidth(Alignment.Start)
                .fillMaxWidth(0.6f),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFFF55050),
                unfocusedBorderColor = Color.Gray,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            )
        )

        Spacer(modifier = Modifier.padding(10.dp))

        OutlinedTextField(
            value = if (interviewSlotsViewModel.selectedTime.value.isEmpty() || interviewSlotsViewModel.selectedTime.value.contains("0: 00")) "Select Time" else interviewSlotsViewModel.selectedTime.value,
            onValueChange = {interviewSlotsViewModel.selectedTime.value = it},
            readOnly = true,
            label = { Text("Interview Time") },
            trailingIcon = {
                IconButton(onClick = { showTimePicker = true }) {
                    Icon(Icons.Default.DateRange, contentDescription = "Select Time") // Use Timer or Info icon
                }
            },

            modifier = Modifier
                .fillMaxWidth(0.82f)
                .align(Alignment.CenterHorizontally)
                .wrapContentWidth(Alignment.Start)
                .fillMaxWidth(0.6f),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFFF55050),
                unfocusedBorderColor = Color.Gray,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            )
        )

        Spacer(modifier = Modifier.padding(22.dp))

        Button(
            onClick = {
                if(interviewSlotsViewModel.interviewerName.value.isNotEmpty() && interviewSlotsViewModel.selectedDate.value.isNotEmpty()){
                    interviewSlotsViewModel.addInterviewSlot {
                        interviewSlotsViewModel.interviewerName.value = ""
                        interviewSlotsViewModel.designation.value = ""
                        interviewSlotsViewModel.selectedDate.value = ""
                        interviewSlotsViewModel.selectedTime.value = ""

                        navController.popBackStack()
                    }
                }else{
                    Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier
                .fillMaxWidth(0.82f)
                .height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF55050)),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
        ) {
            if (interviewSlotsViewModel.isLoading.value) {
                CircularProgressIndicator(color = Color.White)
            } else {
                Text(
                    text = if(isEditing) "Update Interview Slot" else "Confirm Booking",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }

        if(showDatePicker){
            DatePickerDialog(
                onDismissRequest = {showDatePicker = false},
                confirmButton = {
                    TextButton(onClick = {
                        interviewSlotsViewModel.selectedDate.value = formattedDate
                        showDatePicker = false
                    }) { Text("OK") }
                }
            ) {
                DatePicker(state = datePickerState)
            }
        }

        if(showTimePicker){
            AlertDialog(
                onDismissRequest = {showTimePicker = false},
                confirmButton = {
                    TextButton(onClick = {
                        interviewSlotsViewModel.selectedTime.value = formattedTime
                        showTimePicker = false
                    }) { Text("OK") }
                },
                text = {
                    TimePicker(state = timePickerState)
                }
            )
        }
    }
}
