package com.sharma.bookmyslot_jetpack.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.sharma.bookmyslot_jetpack.R
import com.sharma.bookmyslot_jetpack.viewmodel.AuthViewModel


@Composable
fun LoginScreen(modifier: Modifier = Modifier, navController: NavController, viewModel: AuthViewModel = viewModel()) {


    var isPasswordVisible by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier.fillMaxSize().background(Color(0xFFF55050)),
        contentAlignment = Alignment.Center
    ){
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Image(painter = painterResource(R.drawable.splash_screen),
                contentDescription = "app_logo",
                modifier =  Modifier.size(100.dp).clip(RoundedCornerShape(14.dp)
            ))
//          Spacer(modifier = Modifier.padding(8.dp))
          Spacer(modifier = Modifier.padding(30.dp))

            Text(text = "Welcome Back!", fontSize = 20.sp,
                fontWeight = FontWeight.Bold, color = Color.White)

            Spacer(modifier = Modifier.padding(10.dp))

            OutlinedTextField(
                value = viewModel.email.value,
                onValueChange = {viewModel.email.value = it},
                label = {Text("Email Address")},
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
                value = viewModel.password.value,
                onValueChange = {viewModel.password.value = it},
                label = { Text("Password") },
                modifier = Modifier.fillMaxWidth(0.8f),
                shape = RoundedCornerShape(12.dp),

                visualTransformation =
                    if(isPasswordVisible){ androidx.compose.ui.text.input.VisualTransformation.None}
                    else androidx.compose.ui.text.input.PasswordVisualTransformation(),

                trailingIcon = {
                    val icon = if(isPasswordVisible) painterResource(id = android.R.drawable.ic_menu_view)
                    else painterResource(id = android.R.drawable.ic_menu_close_clear_cancel)

                    IconButton(
                        onClick = { isPasswordVisible = !isPasswordVisible }
                    ) {
                        Icon(
                            imageVector = if (isPasswordVisible) Icons.Default.Visibility
                            else Icons.Default.VisibilityOff, contentDescription = "toggle password",
                            tint = Color.White
                        )
                    }
                },

                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.White,
                    unfocusedBorderColor = Color.White.copy(alpha = 0.7f),
                    focusedLabelColor = Color.White,
                    unfocusedLabelColor = Color.White,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                )
            )

            androidx.compose.material3.TextButton(onClick = {
                viewModel.resetPassword(viewModel.email.value)
            },
                modifier  = Modifier.fillMaxWidth(0.8f).align(Alignment.End)
                    .padding(top = 5.dp),contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp)
            ) {
                Text(
                    text = "Forgot Password?",
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 14.sp ,
                    modifier = Modifier.fillMaxWidth(),
                    //modifier = Modifier.padding(end = 5.dp),
                    textAlign = androidx.compose.ui.text.style.TextAlign.End
                )
            }

            //Spacer(modifier = Modifier.padding(10.dp))
            Spacer(modifier = Modifier.size(16.dp))

            androidx.compose.material3.Button(
                onClick = {
                    viewModel.onLogin { role ->
                        if(role == "Admin"){
                            navController.navigate("admin_home"){
                                popUpTo("login"){
                                    inclusive = true
                                }
                            }
                        }else{
                            navController.navigate("home"){
                                popUpTo("login"){
                                    inclusive = true
                                }
                            }
                        }
                    }
                },

                enabled = !viewModel.isLoading.value,
                modifier = Modifier.fillMaxWidth(0.8f).size(55.dp),
                shape = RoundedCornerShape(12.dp),
                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Color(0xFFF55050),
                    disabledContainerColor = Color.White.copy(alpha = 0.6f)
                )
            ) {
                if (viewModel.isLoading.value) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = Color(0xFFF55050),
                        strokeWidth = 2.dp
                    )
                } else {
                    Text(
                        text = "Login",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.padding(10.dp))

            androidx.compose.material3.OutlinedButton(
                onClick = {
                    navController.navigate("register")
                },
                modifier = Modifier.fillMaxWidth(0.8f)
                    .size(55.dp),
                shape = RoundedCornerShape(12.dp),
                border = androidx.compose.foundation.BorderStroke(2.dp, Color.White),
                colors = androidx.compose.material3.ButtonDefaults.outlinedButtonColors(
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "Create Account",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            //Spacer(modifier = Modifier.padding(10.dp))


        }
    }
}


