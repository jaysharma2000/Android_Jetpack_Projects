package com.sharma.bookmyslot_jetpack.screens

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sharma.bookmyslot_jetpack.model.InterviewSlot
import com.sharma.bookmyslot_jetpack.model.JobSlot
import com.sharma.bookmyslot_jetpack.viewmodel.AdminViewModel


//@Preview(showBackground = true)
@Composable
fun AdminInterviewSlotsPage(modifier: Modifier = Modifier, adminViewModel: AdminViewModel) {

    var isBooked by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        adminViewModel.getInterviewSlotForSpecificJobRole()
    }


    Column(
        modifier = Modifier
            .fillMaxSize(1f)
            .padding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Available Interview Slots", modifier = Modifier.padding(top = 60.dp), fontSize = 20.sp, fontWeight = FontWeight.ExtraBold,
            fontFamily = androidx.compose.ui.text.font.FontFamily.SansSerif,
            letterSpacing = 0.5.sp,
            color = Color(0xFF333333)  )

        if (adminViewModel.isLoading.value) {

            CircularProgressIndicator(modifier = Modifier.padding(top = 100.dp), color = Color(0xFFF55050))
        } else if (adminViewModel.selectedJobRoleSlots.value.isEmpty()) {
            Text("No slots booked yet.", modifier = Modifier.padding(top = 50.dp))
        }else{
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(top = 55.dp, bottom = 16.dp)
            ) {

                items(adminViewModel.selectedJobRoleSlots.value){ slot ->
                    AdminInterviewSlotCard(slot, isBooked, onBookClick = {isBooked = !isBooked}, adminViewModel)
                }
            }
        }
    }
}


@Composable
fun AdminInterviewSlotCard(
    slot: InterviewSlot,
    isBooked: Boolean,
    onBookClick: () -> Unit,
    adminViewModel: AdminViewModel
) {
    Card(
        modifier = Modifier
            .fillMaxWidth(0.9f)
            .padding(horizontal = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF55050).copy(alpha = 0.08f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),


        ){
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Job Role: ${slot.job_role}",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFD32F2F),
                modifier = Modifier.padding(5.dp)
            )

            Text(
                text = buildAnnotatedString {
                    withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                        append("Interviewer Name: ")
                    }
                    append(slot.interviewer_name)
                },
                fontSize = 14.sp,
                color = Color.Gray,
                modifier = Modifier.padding(5.dp)
            )

            Text(
                text = buildAnnotatedString {
                    withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                        append("Designation: ")
                    }
                    append(slot.designation)
                },
                fontSize = 14.sp,
                color = Color.Gray,
                modifier = Modifier.padding(5.dp)
            )

            Text(
                text = buildAnnotatedString {
                    withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                        append("Booking Status: ")
                    }
                    append(slot.booking_Status)
                },
                fontSize = 14.sp,
                color = Color.Gray,
                modifier = Modifier.padding(5.dp)
            )

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 12.dp),
                thickness = 0.5.dp,
                color = Color.LightGray,
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ){
                Column(){
                    Text(
                        text = "Date: ${slot.interview_date}",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.DarkGray,
                        modifier = Modifier.padding(5.dp)
                    )

                    Text(
                        text = "Time: ${slot.interview_time}",
                        fontSize = 14.sp,
                        color = Color.Black,
                        modifier = Modifier.padding(5.dp)
                    )
                }

                Button(
                    onClick = {
                        //adminViewModel.selectedSlotForEmail.value = slot
                        adminViewModel.showBookingDialog.value = true
                    },
                    modifier = Modifier
                        .fillMaxWidth(0.5f)
                        .height(40.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                        containerColor = if(isBooked) Color(0xFFF67171) else Color(0xFFA3F1A7),
                        contentColor = Color(0xFF484646)
                    )
                ) {
                    Text(
                        //text = if (isBooked) "Booked" else "Book",
                        text = "Book Slot",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                    )
                }
            }
        }
    }

    val context = androidx.compose.ui.platform.LocalContext.current

    if (adminViewModel.showBookingDialog.value) {
        BookingEmailDialog(
            onDismiss = { adminViewModel.showBookingDialog.value = false },
            onConfirm = { candidate, hr ->
                adminViewModel.showBookingDialog.value = false

                // Trigger the email
                //val slot = adminViewModel.selectedSlotForEmail.value
                if (slot != null) {
                    sendInterviewEmail(
                        context = context,
                        candidateEmail = candidate,
                        hrEmail = hr,
                        interviewerEmail = "interviewer@company.com",
                        jobSlot = slot
                    )
                }
            }
        )
    }
}

@Composable
fun BookingEmailDialog(onDismiss: () -> Unit, onConfirm: (String, String) -> Unit) {
    var candidateByAdmin by remember{ mutableStateOf("") }
    var hrByAdmin by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Confirm Booking & Notify") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Enter emails to send the invite:")
                OutlinedTextField(
                    value = candidateByAdmin,
                    onValueChange = {candidateByAdmin = it},
                    label = { Text("Candidate Email") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = hrByAdmin,
                    onValueChange = {hrByAdmin = it},
                    label = { Text("HR Email (CC)") },
                    modifier = Modifier.fillMaxWidth()
                )

            }
        },
        confirmButton = {
            Button(
                onClick = {onConfirm(candidateByAdmin, hrByAdmin)}
            ) {
                Text("Open Email App")
            }
        },
        dismissButton = {
            TextButton(onClick =
                onDismiss
            ) {
                Text("Cancel")
            }
        }
    )
}

fun sendInterviewEmail(
    context: android.content.Context,
    candidateEmail: String,
    hrEmail: String,
    interviewerEmail: String,
    jobSlot: InterviewSlot
){
    val intent = Intent(Intent.ACTION_SENDTO).apply {
        data = android.net.Uri.parse("mailto:")

        putExtra(Intent.EXTRA_EMAIL, arrayOf(candidateEmail))
        putExtra(Intent.EXTRA_CC, arrayOf(hrEmail,interviewerEmail))
        putExtra(Intent.EXTRA_SUBJECT, "Interview Invitation: ${jobSlot.job_role}")

        val emailBody = """
            Hello,
            
            An interview has been scheduled for the position of ${jobSlot.job_role}.
            
            Details:
            Date: ${jobSlot.interview_date}
            Time: ${jobSlot.interview_time}
            Interviewer: ${jobSlot.interviewer_name} (${jobSlot.designation})
            
            Please confirm your availability.
            
            Regards,
            HR Team
        """.trimIndent()
        putExtra(Intent.EXTRA_TEXT, emailBody)


    }
    context.startActivity(Intent.createChooser(intent, "Send Email..."))
}

