package com.sharma.bookmyslot_jetpack

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.sharma.bookmyslot_jetpack.repository.AuthRepository
import com.sharma.bookmyslot_jetpack.screens.AdminAddJobRole
import com.sharma.bookmyslot_jetpack.screens.AdminHomePage
import com.sharma.bookmyslot_jetpack.screens.AdminInterviewSlotsPage
import com.sharma.bookmyslot_jetpack.screens.BookSlotScreen
import com.sharma.bookmyslot_jetpack.screens.HomeScreen
import com.sharma.bookmyslot_jetpack.screens.InterviewSlotsScreen
import com.sharma.bookmyslot_jetpack.screens.LoginScreen
import com.sharma.bookmyslot_jetpack.screens.MyTopAppBar
import com.sharma.bookmyslot_jetpack.screens.RegisterScreen
import com.sharma.bookmyslot_jetpack.screens.SplashScreen
import com.sharma.bookmyslot_jetpack.viewmodel.AdminViewModel
import com.sharma.bookmyslot_jetpack.viewmodel.AuthViewModel
import com.sharma.bookmyslot_jetpack.viewmodel.InterviewSlotsViewModel
//import java.security.cert.X509Certificate
//import javax.net.ssl.X509TrustManager
import java.security.SecureRandom
import java.security.cert.X509Certificate
import javax.net.ssl.*


class MainActivity : ComponentActivity() {

    private fun handleSSLHandshake() {
        try {
            // 1. Define the TrustManager that accepts everything
            val trustAllCerts = arrayOf<TrustManager>(object : X509TrustManager {
                override fun getAcceptedIssuers(): Array<X509Certificate>? = null
                override fun checkClientTrusted(certs: Array<X509Certificate>, authType: String) {}
                override fun checkServerTrusted(certs: Array<X509Certificate>, authType: String) {}
            })

            // 2. Initialize the SSL Context
            val sc = SSLContext.getInstance("SSL")
            sc.init(null, trustAllCerts, SecureRandom())

            // 3. Apply to default connections
            HttpsURLConnection.setDefaultSSLSocketFactory(sc.socketFactory)
            HttpsURLConnection.setDefaultHostnameVerifier { _, _ -> true }
        }catch (e: Exception) {
            e.printStackTrace()
        }
    }


    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        handleSSLHandshake()
        super.onCreate(savedInstanceState)
        com.google.firebase.FirebaseApp.initializeApp(this)
        val appCheck = com.google.firebase.appcheck.FirebaseAppCheck.getInstance()
        appCheck.installAppCheckProviderFactory(
            com.google.firebase.appcheck.debug.DebugAppCheckProviderFactory.getInstance()
        )
        enableEdgeToEdge()

        setContent {
            val navController = rememberNavController()
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route

            val authRoutes = listOf("splash_screen", "login", "register")

            Scaffold(
                topBar = {
                      if(currentRoute != "splash_screen"){
                          MyTopAppBar(
                              showLogout = currentRoute !in authRoutes,
                              onLogoutClick = {
                                  com.google.firebase.auth.FirebaseAuth.getInstance().signOut()
                                  navController.navigate("login"){
                                      popUpTo(0)
                                  }
                              }
                          )
                      }
                }
            ) { paddingValues ->
                Box(modifier = Modifier.padding(paddingValues)){
                    NavHostFunction(navController)
                }
            }
        }
    }

    @Composable
    fun NavHostFunction(navController: NavHostController) {
        val context = LocalContext.current
        val authRepository = remember { AuthRepository(context) }
        val adminViewModel = remember { AdminViewModel(authRepository) }
        val authViewModel = remember { AuthViewModel(application) }
        val interviewSlotsViewModel = remember { InterviewSlotsViewModel(application) }


        NavHost(navController, "splash_screen") {

            composable("login") {
                LoginScreen(navController = navController)
            }
            composable("home") {
                HomeScreen(navController = navController, authViewModel = authViewModel)
            }
            composable("book_slot") {
                BookSlotScreen(navController = navController, viewModel = authViewModel, interviewSlotsViewModel = interviewSlotsViewModel)
            }
            composable("admin_interview_slots") {
                AdminInterviewSlotsPage(adminViewModel = adminViewModel)
            }

            composable("register"){
                RegisterScreen(navController = navController)
            }
            composable("splash_screen"){
                SplashScreen(navController = navController, authRepository = authRepository)
            }

            composable("interview_slots_screen"){
                InterviewSlotsScreen(navController = navController, interviewSlotsViewModel = interviewSlotsViewModel)
            }

            composable("admin_home"){
                AdminHomePage(navController = navController, adminViewModel = adminViewModel)
            }

            composable("admin_add_job_role"){
                AdminAddJobRole(navController = navController, viewModel = adminViewModel)
            }
        }
    }
}