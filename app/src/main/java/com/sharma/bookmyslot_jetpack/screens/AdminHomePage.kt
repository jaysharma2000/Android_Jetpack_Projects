package com.sharma.bookmyslot_jetpack.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.sharma.bookmyslot_jetpack.R
import com.sharma.bookmyslot_jetpack.model.JobSlot
import com.sharma.bookmyslot_jetpack.viewmodel.AdminViewModel
import androidx.compose.material3.Icon
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.ui.draw.clip
import androidx.compose.material.icons.Icons
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.material.icons.filled.Delete


//@Preview(showBackground = true)
@Composable
fun AdminHomePage(modifier: Modifier = Modifier, navController: NavController, adminViewModel: AdminViewModel) {

    androidx.compose.runtime.LaunchedEffect(Unit) {
        adminViewModel.getAllJobRoles()
    }

    Scaffold(
        bottomBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.White,
                tonalElevation = 8.dp
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(0.72f).padding(40.dp, 16.dp, 40.dp, 16.dp),

                ) {
//                    OutlinedButton(
//                        onClick = {},
//                        modifier = Modifier.weight(1f).height(50.dp),
//                        shape = RoundedCornerShape(12.dp)
//                    ) {
//                        Text("View Your Slots")
//                    }

                    Button(
                        onClick = {
                            navController.navigate("admin_add_job_role")
                        },
                        modifier = Modifier.weight(1f).height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF55050))
                    ) {
                        Text("Add Job Role", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier.fillMaxSize(1f).padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text("Available Job Roles", modifier = Modifier.padding(top = 60.dp), fontSize = 20.sp, fontWeight = FontWeight.ExtraBold,
                fontFamily = FontFamily.SansSerif,
                letterSpacing = 0.5.sp,
                color = Color(0xFF333333)  )


            if (adminViewModel.isLoading.value) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    androidx.compose.material3.CircularProgressIndicator(color = Color(0xFFF55050))
                }
            } else if (adminViewModel.jobList.value.isEmpty()) {

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No job roles found. Click 'Add Job Role' to start.", color = Color.Gray)
                }
            }else{
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = PaddingValues(top = 55.dp, bottom = 16.dp)
                ) {

//                    items(adminViewModel.jobList.value){ slot ->
//                        AdminSlotCard(slot, adminViewModel, navController)
//                    }

                    items(
                        adminViewModel.jobList.value,
                        key = { it.jobId }
                    ) { slot ->

                        val dismissState = rememberSwipeToDismissBoxState(
                            confirmValueChange = { dismissValue ->
                                if (dismissValue == SwipeToDismissBoxValue.EndToStart) {
                                    adminViewModel.deleteSelectedJobRole(slot.jobId, slot.title)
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
                                // Swipe progress in [0f..1f]
                                val progress = dismissState.progress.coerceIn(0f, 1f)
                                val isEndToStart = dismissState.dismissDirection == SwipeToDismissBoxValue.EndToStart

                                Box(Modifier.fillMaxSize()) {
                                    if (isEndToStart && progress > 0f) {
                                        // Draw red only on the right side proportional to progress
                                        Box(
                                            Modifier
                                                .align(Alignment.CenterEnd)
                                                .fillMaxHeight()
                                                .fillMaxWidth(progress) // <- only a fraction gets colored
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
                            // Foreground content (make sure it’s clipped to the same shape)
                            Box(
                                Modifier
                                    .padding(horizontal = 20.dp)
                                    .clip(RoundedCornerShape(16.dp))
                            ) {
                                AdminSlotCard(slot, adminViewModel, navController)
                            }
                        }
                    }



                }
            }
        }
    }
}

@Composable
fun AdminSlotCard(slot: JobSlot, adminViewModel: AdminViewModel, navController: NavController) {
    Card(
        modifier = Modifier.fillMaxWidth(0.9f).padding(horizontal = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF55050).copy(alpha = 0.08f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),

        ){
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column() {
                    Text(
                        text = slot.title,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFD32F2F)
                    )

                    Text(
                        text = slot.teamName,
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                }

                Image(painter = painterResource(R.drawable.update_img), contentDescription = "update_img",
                     modifier = Modifier.size(60.dp).clickable {
                         adminViewModel.editingJobId.value = slot.jobId
                         adminViewModel.title.value = slot.title
                         adminViewModel.teamName.value = slot.teamName
                         adminViewModel.skills.value = slot.skills
                         navController.navigate("admin_add_job_role")
                     }
                    )
            }

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 12.dp),
                thickness = 0.5.dp,
                color = Color.LightGray
            )

            Text(
                text = "Technical Skills: ",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.DarkGray
            )
            Text(
                text = slot.skills,
                fontSize = 14.sp,
                color = Color.Black
            )

            Spacer(modifier = Modifier.padding(10.dp))

            Button(
                onClick = {
                    adminViewModel.clickedJobRole.value = slot.title
                    navController.navigate("admin_interview_slots")
                },
                modifier = Modifier.fillMaxWidth(0.5f)
                    .size(35.dp),
                shape = RoundedCornerShape(12.dp),
                //border = androidx.compose.foundation.BorderStroke(2.dp, Color.Red),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Color(0xFFF55050),
                    disabledContainerColor = Color.White.copy(alpha = 0.6f)
                )
            ) {
                Text(
                    text = "Available Slots",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}
