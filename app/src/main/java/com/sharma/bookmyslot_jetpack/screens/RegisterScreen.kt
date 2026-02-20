package com.sharma.bookmyslot_jetpack.screens

import android.graphics.Paint.Align
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.google.rpc.context.AttributeContext.Auth
import com.sharma.bookmyslot_jetpack.R
import com.sharma.bookmyslot_jetpack.repository.AuthRepository
import com.sharma.bookmyslot_jetpack.viewmodel.AuthViewModel

@Composable
fun RegisterScreen(modifier: Modifier = Modifier, navController: NavController, viewModel: AuthViewModel = viewModel()) {


    var confirmPassword by remember { mutableStateOf("") }
    val context = androidx.compose.ui.platform.LocalContext.current
    var isPasswordVisible by remember { mutableStateOf(false) }
    var toastMessage by remember { mutableStateOf("") }


    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF55050))
        , contentAlignment = Alignment.Center
    ){
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(painter = painterResource(R.drawable.splash_screen),
                contentDescription = "app_logo",
                modifier =  Modifier
                    .size(100.dp)
                    .clip(
                        RoundedCornerShape(14.dp)
                    ))
//          Spacer(modifier = Modifier.padding(8.dp))
            Spacer(modifier = Modifier.padding(30.dp))

            Text(text = "Sign Up", fontSize = 20.sp,
                fontWeight = FontWeight.Bold, color = Color.White)

            Spacer(modifier = Modifier.padding(10.dp))

            OutlinedTextField(
                value = viewModel.name.value,
                onValueChange = {viewModel.name.value = it},
                label = { Text("Name") },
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
                value = viewModel.email.value,
                onValueChange = {viewModel.email.value = it},
                label = { Text("Email Address") },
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

            Spacer(modifier = Modifier.padding(10.dp))

            OutlinedTextField(
                value = confirmPassword,
                onValueChange = {confirmPassword = it},
                label = { Text("Confirm Password") },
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

            Spacer(modifier = Modifier.padding(10.dp))

            androidx.compose.material3.Button(
                onClick = {
                        if(viewModel.password.value != confirmPassword){
                            toastMessage = "Passwords do not match!"
                        }else{
                            viewModel.onRegister {
                                toastMessage = "Account Created Successfully!"
                                //android.widget.Toast.makeText(context, "", android.widget.Toast.LENGTH_LONG).show()
                                navController.navigate("login"){
                                    popUpTo("register"){
                                        inclusive = true
                                    }
                                }
                            }
                        }
                },
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .size(55.dp),
                shape = RoundedCornerShape(12.dp),
                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Color(0xFFF55050)
                )
            ) {
                Text(
                    text = "Sign Up",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            androidx.compose.material3.TextButton(onClick = {
                navController.navigate("login")
            },
                modifier  = Modifier
                    .fillMaxWidth(0.8f)
                    .align(Alignment.End)
                    .padding(end = 5.dp)
            ) {
                Text(
                    text = "Already have an account? Login",
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 14.sp ,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = androidx.compose.ui.text.style.TextAlign.End
                )
            }
        }
        ModernToast(message = toastMessage, onDismiss = { toastMessage = "" })
    }
}

@Composable
fun ModernToast(message: String, onDismiss: () -> Unit) {
    androidx.compose.animation.AnimatedVisibility(
        visible = message.isNotEmpty(),
        enter = androidx.compose.animation.fadeIn() + androidx.compose.animation.slideInVertically(),
        exit = androidx.compose.animation.fadeOut() + androidx.compose.animation.slideOutVertically()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 40.dp), // Shows at the top
            contentAlignment = Alignment.TopCenter
        ) {
            androidx.compose.material3.Surface(
                color = Color.White.copy(alpha = 0.95f),
                shape = RoundedCornerShape(25.dp),
                shadowElevation = 8.dp,
                modifier = Modifier.padding(horizontal = 20.dp)
            ) {
                androidx.compose.foundation.layout.Row(
                    modifier = Modifier.padding(vertical = 12.dp, horizontal = 24.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {Icon(
                    imageVector = androidx.compose.material.icons.Icons.Default.Info,
                    contentDescription = null,
                    tint = Color(0xFFF55050),
                    modifier = Modifier.size(20.dp)
                )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = message,
                        color = Color.Black,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
    LaunchedEffect(message) {
        if (message.isNotEmpty()) {
            kotlinx.coroutines.delay(3000)
            onDismiss()
        }
    }
}

