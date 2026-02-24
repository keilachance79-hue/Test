package com.example.carcontroller

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.carcontroller.ui.LoginScreen
import com.example.carcontroller.ui.MainControlScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CarControllerApp()
        }
    }
}

@Composable
fun CarControllerApp() {
    val navController = rememberNavController()
    var token by remember { mutableStateOf("") }

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(onLogin = { user, pass ->
                if (user == "admin" && pass == "123456") {
                    token = "local-demo-token"
                    navController.navigate("main")
                }
            })
        }
        composable("main") {
            MainControlScreen(sessionToken = token)
        }
    }
}
