package com.example.miboletaapp.ui.navigation

sealed class Screen(val route: String) {
    data object Login : Screen("login")
    data object Main : Screen("main")
}

sealed class MainTab(val route: String, val title: String) {
    data object Profile : MainTab("profile", "Perfil")
    data object Grades : MainTab("grades", "Boleta")
    data object Attendance : MainTab("attendance", "Asistencia")
}
