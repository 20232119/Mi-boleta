package com.example.miboletaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.miboletaapp.data.api.RetrofitClient
import com.example.miboletaapp.data.local.SessionManager
import com.example.miboletaapp.data.repository.AuthRepositoryImpl
import com.example.miboletaapp.data.repository.GradesRepositoryImpl
import com.example.miboletaapp.ui.navigation.Screen
import com.example.miboletaapp.ui.screens.auth.LoginScreen
import com.example.miboletaapp.ui.screens.auth.LoginViewModel
import com.example.miboletaapp.ui.screens.main.MainScreen
import com.example.miboletaapp.ui.screens.grades.GradesViewModel
import com.example.miboletaapp.ui.screens.attendance.AttendanceViewModel
import com.example.miboletaapp.ui.screens.profile.ProfileViewModel
import com.example.miboletaapp.ui.theme.MiBoletaAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MiBoletaAppTheme {
                AppNavigation(this)
            }
        }
    }
}

@Composable
fun AppNavigation(activity: ComponentActivity) {
    val navController = rememberNavController()
    
    // Manual Dependency Injection following refactored structure
    val sessionManager = remember { SessionManager(activity) }
    val apiService = RetrofitClient.getApiService(activity)
    val authRepository = AuthRepositoryImpl(apiService, sessionManager)
    val gradesRepository = GradesRepositoryImpl(apiService)
    
    val loginViewModel: LoginViewModel = viewModel(factory = object : androidx.lifecycle.ViewModelProvider.Factory {
        override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
            return LoginViewModel(authRepository) as T
        }
    })
    
    val gradesViewModel: GradesViewModel = viewModel(factory = object : androidx.lifecycle.ViewModelProvider.Factory {
        override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
            return GradesViewModel(gradesRepository, sessionManager) as T
        }
    })

    val attendanceViewModel: AttendanceViewModel = viewModel(factory = object : androidx.lifecycle.ViewModelProvider.Factory {
        override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
            return AttendanceViewModel(gradesRepository, sessionManager) as T
        }
    })

    val profileViewModel: ProfileViewModel = viewModel(factory = object : androidx.lifecycle.ViewModelProvider.Factory {
        override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
            return ProfileViewModel(sessionManager) as T
        }
    })

    val token by sessionManager.authToken.collectAsState(initial = null)
    val startDestination = if (token != null) Screen.Main.route else Screen.Login.route

    NavHost(navController = navController, startDestination = startDestination) {
        composable(Screen.Login.route) {
            LoginScreen(
                viewModel = loginViewModel,
                onLoginSuccess = {
                    navController.navigate(Screen.Main.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Main.route) {
            MainScreen(
                gradesViewModel = gradesViewModel,
                attendanceViewModel = attendanceViewModel,
                profileViewModel = profileViewModel,
                onLogout = {
                    loginViewModel.logout {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(Screen.Main.route) { inclusive = true }
                        }
                    }
                }
            )
        }
    }
}
