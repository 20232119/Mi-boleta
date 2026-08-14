package com.example.miboletaapp.ui.screens.main

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.miboletaapp.ui.navigation.MainTab
import com.example.miboletaapp.ui.screens.attendance.AttendanceScreen
import com.example.miboletaapp.ui.screens.attendance.AttendanceViewModel
import com.example.miboletaapp.ui.screens.grades.GradesScreen
import com.example.miboletaapp.ui.screens.grades.GradesViewModel
import com.example.miboletaapp.ui.screens.profile.ProfileScreen
import com.example.miboletaapp.ui.screens.profile.ProfileViewModel

@Composable
fun MainScreen(
    gradesViewModel: GradesViewModel,
    attendanceViewModel: AttendanceViewModel,
    profileViewModel: ProfileViewModel,
    onLogout: () -> Unit
) {
    val navController = rememberNavController()
    val tabs = listOf(MainTab.Profile, MainTab.Grades, MainTab.Attendance)

    Scaffold(
        topBar = {
            MainHeader()
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 8.dp
            ) {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route
                
                tabs.forEach { tab ->
                    NavigationBarItem(
                        icon = {
                            Icon(
                                imageVector = when (tab) {
                                    MainTab.Profile -> Icons.Default.Person
                                    MainTab.Grades -> Icons.AutoMirrored.Filled.List
                                    MainTab.Attendance -> Icons.Default.DateRange
                                },
                                contentDescription = tab.title
                            )
                        },
                        label = { Text(tab.title) },
                        selected = currentRoute == tab.route,
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer
                        ),
                        onClick = {
                            if (currentRoute != tab.route) {
                                navController.navigate(tab.route) {
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = MainTab.Profile.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(MainTab.Profile.route) {
                ProfileScreen(profileViewModel, onLogout)
            }
            composable(MainTab.Grades.route) {
                GradesScreen(gradesViewModel)
            }
            composable(MainTab.Attendance.route) {
                AttendanceScreen(attendanceViewModel)
            }
        }
    }
}

@Composable
fun MainHeader() {
    Surface(
        modifier = Modifier.fillMaxWidth().statusBarsPadding(),
        color = MaterialTheme.colorScheme.background,
        shadowElevation = 2.dp
    ) {
        Column(
            modifier = Modifier.padding(vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Mi Boleta",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            )
        }
    }
}
