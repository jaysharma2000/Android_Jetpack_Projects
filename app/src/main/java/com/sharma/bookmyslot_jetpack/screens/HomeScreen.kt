package com.sharma.bookmyslot_jetpack.screens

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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.sharma.bookmyslot_jetpack.model.JobSlot
import com.sharma.bookmyslot_jetpack.viewmodel.AuthViewModel

//@Preview(showBackground = true)
@Composable
fun HomeScreen(modifier: Modifier = Modifier, navController: NavController, authViewModel: AuthViewModel) {

    LaunchedEffect(Unit) {
        authViewModel.getAllJobRoles()
    }
    Scaffold(
        bottomBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.White,
                tonalElevation = 8.dp
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                               navController.navigate("interview_slots_screen")
                        },
                        modifier = Modifier.weight(1f).height(50.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("View Your Slots")
                    }

                    Button(
                        onClick = {
                            navController.navigate("book_slot")
                        },
                        modifier = Modifier.weight(1f).height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF55050))
                    ) {
                        Text("Book Your Slots")
                    }
                }
            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier.fillMaxSize(1f).padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text("Available Job Roles", modifier = Modifier.padding(top = 30.dp, bottom = 25.dp), fontSize = 20.sp, fontWeight = FontWeight.ExtraBold,
                fontFamily = androidx.compose.ui.text.font.FontFamily.SansSerif,
                letterSpacing = 0.5.sp,
                color = Color(0xFF333333)  )

            if (authViewModel.isLoading.value) {
                androidx.compose.foundation.layout.Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    androidx.compose.material3.CircularProgressIndicator(color = Color(0xFFF55050))
                }
            } else if (authViewModel.jobList.value.isEmpty()) {

                androidx.compose.foundation.layout.Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No job roles found. Wait for HR to add roles.", color = Color.Gray)
                }
            }else{
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(top = 55.dp, bottom = 16.dp)
                ) {

                    items(authViewModel.jobList.value){ slot ->
                        SlotCard(slot)
                    }
                }
            }
        }
    }
}

@Composable
fun SlotCard(slot: JobSlot) {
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
            Text(
                text = slot.title,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFD32F2F)
            )

            Text(
                text = slot.teamName,
                fontSize = 14.sp,
                color = Color.Gray ,
                modifier = Modifier.padding(vertical = 2.dp),
            )

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 12.dp),
                thickness = 0.5.dp,
                color = Color.LightGray
            )

            Text(
                text = "Technical Skills: ",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.DarkGray
            )
            Text(
                modifier = Modifier.padding(vertical = 2.dp),
                text = slot.skills,
                fontSize = 14.sp,
                color = Color.Black
            )
        }
    }

}
