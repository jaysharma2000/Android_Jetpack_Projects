package com.sharma.bookmyslot_jetpack.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sharma.bookmyslot_jetpack.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyTopAppBar(modifier: Modifier = Modifier, showLogout: Boolean = true, onLogoutClick: () -> Unit) {
    TopAppBar(
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,

            ) {
                Image(
                    painter = painterResource(R.drawable.splash_screen), contentDescription = "app_logo",modifier = Modifier
                        .size(35.dp)
                        .clip(
                            RoundedCornerShape(8.dp)
                        )
                )
                Spacer(modifier = Modifier.size(12.dp))

                Text(
                    text = "BookMySlot",
                    style = TextStyle(fontWeight = FontWeight.ExtraBold,  fontSize = 20.sp, color = Color(0xFFF55050))
                )

            }
        },
        actions = {
            if(showLogout){
                IconButton(onClick = onLogoutClick) {
                    Icon(
                        imageVector = Icons.Default.ExitToApp, contentDescription = "Logout", tint = Color(0xFFF55050)
                    )
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.White,
            titleContentColor = Color(0xFFF55050)
        )

    )
}