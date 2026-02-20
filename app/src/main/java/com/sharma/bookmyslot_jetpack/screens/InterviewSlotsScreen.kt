package com.sharma.bookmyslot_jetpack.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.sharma.bookmyslot_jetpack.R
import com.sharma.bookmyslot_jetpack.model.InterviewSlot
import com.sharma.bookmyslot_jetpack.viewmodel.InterviewSlotsViewModel

@Composable
fun InterviewSlotsScreen(navController: NavController,  interviewSlotsViewModel: InterviewSlotsViewModel) {

    LaunchedEffect(Unit) {
         interviewSlotsViewModel.getInterviewSLotsForLoggedInUser()
    }

    Column(
        modifier = Modifier
            .fillMaxSize(1f)
            .padding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Your Interview Slots", modifier = Modifier.padding(top = 60.dp), fontSize = 20.sp, fontWeight = FontWeight.ExtraBold,
            fontFamily = androidx.compose.ui.text.font.FontFamily.SansSerif,
            letterSpacing = 0.5.sp,
            color = Color(0xFF333333)  )

        if (interviewSlotsViewModel.isLoading.value) {

            CircularProgressIndicator(modifier = Modifier.padding(top = 100.dp), color = Color(0xFFF55050))
        } else if (interviewSlotsViewModel.myInterviewSLots.value.isEmpty()) {
            Text("No slots booked yet.", modifier = Modifier.padding(top = 50.dp))
        }else{
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(top = 55.dp, bottom = 16.dp)
            ) {

                items(
                    interviewSlotsViewModel.myInterviewSLots.value,
                    key = { it.id }
                ) { slot ->

                    val dismissState = rememberSwipeToDismissBoxState(
                        confirmValueChange = { dismissValue ->
                            if (dismissValue == SwipeToDismissBoxValue.EndToStart) {
                                interviewSlotsViewModel.deleteSlot(slot.id)
                                true
                            } else {
                                false
                            }
                        }
                    )

                    SwipeToDismissBox(
                        state = dismissState,
                        enableDismissFromStartToEnd = false,
                        backgroundContent = {
                            val progress = dismissState.progress.coerceIn(0f, 1f)
                            val isEndToStart = dismissState.dismissDirection == SwipeToDismissBoxValue.EndToStart

                            Box(Modifier.fillMaxSize()) {
                                if (isEndToStart && progress > 0f) {
                                    Box(
                                        Modifier
                                            .align(Alignment.CenterEnd)
                                            .fillMaxHeight()
                                            .fillMaxWidth(progress)
                                            .clip(RoundedCornerShape(16.dp))
                                            .background(Color.Red.copy(alpha = 0.8f))
                                    )
                                }

                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Delete",
                                    tint = Color.White,
                                    modifier = Modifier
                                        .align(Alignment.CenterEnd)
                                        .padding(16.dp)
                                        .size(24.dp)
                                )
                            }
                        }
                    ) {
                        Box(
                            Modifier
                                .padding(horizontal = 20.dp)
                                .clip(RoundedCornerShape(16.dp))
                        ) {
                            InterviewSlotCard(slot, navController, interviewSlotsViewModel)
                        }
                    }
                }
            }
        }
    }
}


@Composable
fun InterviewSlotCard(
    slot: InterviewSlot,
    navController: NavController,
    interviewSlotsViewModel: InterviewSlotsViewModel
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

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 12.dp),
                thickness = 0.5.dp,
                color = Color.LightGray,
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column() {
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

                Image(painter = painterResource(R.drawable.update_img), contentDescription = "update_img",
                    modifier = Modifier.size(75.dp).padding(10.dp).clickable {
                        interviewSlotsViewModel.editingInterviewSlotId.value = slot.id
                        interviewSlotsViewModel.interviewerName.value = slot.interviewer_name
                        interviewSlotsViewModel.designation.value = slot.designation
                        interviewSlotsViewModel.selectedDate.value = slot.interview_date
                        interviewSlotsViewModel.selectedTime.value = slot.interview_time
                        interviewSlotsViewModel.selectedRole.value = slot.job_role
                        navController.navigate("book_slot")
                    }
                )
            }
        }
    }
}