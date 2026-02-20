package com.sharma.bookmyslot_jetpack.screens

import android.media.Image
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.sharma.bookmyslot_jetpack.R
import com.sharma.bookmyslot_jetpack.repository.AuthRepository
import kotlinx.coroutines.delay


//@Preview(showBackground = true)
@Composable
fun SplashScreen(modifier: Modifier = Modifier, navController: NavController, authRepository: AuthRepository) {

    val scope = rememberCoroutineScope()

    LaunchedEffect(key1 = true) {
        delay(2000)
        if(authRepository.isUserLoggedIn()){
            val role = authRepository.getCurrentUserRole()
            if(role == "Admin") {
                navController.navigate("admin_home") {
                    popUpTo("splash_screen") {
                        inclusive = true
                    }
                }
            }else{
                navController.navigate("home"){
                    popUpTo("splash_screen"){
                        inclusive = true
                    }
                }
            }
        }else{
            navController.navigate("login"){
                popUpTo("splash_screen"){
                    inclusive = true
                }
            }
        }
    }

    Box(
        modifier = Modifier.fillMaxSize().background(Color(0xFFF55050)),
        contentAlignment = Alignment.Center
    ){
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = "BookMySlot", fontSize = 32.sp,
                fontWeight = FontWeight.Bold, color = Color.White )

            Spacer(modifier = Modifier.padding(30.dp))

            Image(painter = painterResource(R.drawable.splash_screen),
                contentDescription = "App logo", modifier =  Modifier.size(300.dp).clip(
                RoundedCornerShape(14)
            ))
        }
    }
}