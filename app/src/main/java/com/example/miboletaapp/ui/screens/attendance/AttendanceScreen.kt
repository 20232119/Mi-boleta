package com.example.miboletaapp.ui.screens.attendance

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.miboletaapp.data.dto.AttendanceDto
import com.example.miboletaapp.domain.model.AttendanceStatus
import com.example.miboletaapp.ui.state.UiState
import com.example.miboletaapp.ui.theme.*
import com.example.miboletaapp.utils.LessonDateProvider
import java.util.*

@Composable
fun AttendanceScreen(viewModel: AttendanceViewModel) {
    val attendanceState by viewModel.attendanceState.collectAsState()
    val context = LocalContext.current
    val studentName by viewModel.sessionManager.userName.collectAsState(initial = "Estudiante")
    val studentId by viewModel.sessionManager.username.collectAsState(initial = "")
    
    var showDownloadDialog by remember { mutableStateOf(false) }

    Scaffold(
        floatingActionButton = {
            if (attendanceState is UiState.Success) {
                FloatingActionButton(
                    onClick = { showDownloadDialog = true },
                    containerColor = MaterialTheme.colorScheme.primary,
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(Icons.Default.Download, contentDescription = "Descargar Reporte", tint = Color.White)
                }
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        when (val state = attendanceState) {
            is UiState.Loading -> {
                Box(modifier = Modifier.fillMaxSize().padding(paddingValues), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                }
            }
            is UiState.Success -> {
                val data = state.data
                val attendances = data.attendances ?: emptyList()

                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(paddingValues),
                    contentPadding = PaddingValues(16.dp, 16.dp, 16.dp, 100.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item { 
                        Text(
                            text = "Mi Asistencia 🐾", 
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 8.dp)
                        ) 
                    }
                    
                    items(attendances) { attendance ->
                        AttendanceItem(attendance = attendance)
                    }
                }
            }
            is UiState.Error -> {
                Box(modifier = Modifier.fillMaxSize().padding(paddingValues), contentAlignment = Alignment.Center) {
                    Text(
                        text = "Error: ${state.message}", 
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
            else -> {}
        }
    }
}

@Composable
fun AttendanceItem(attendance: AttendanceDto) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    val lesson = attendance.lesson
                    val title = lesson?.title ?: "Clase sin título"
                    
                    val lessonDate = LessonDateProvider.getFormattedDate(
                        attendance.lessonId
                    )
                    
                    val lessonUnit = attendance.lesson?.unit.orEmpty()
                    
                    val subtitle = when {
                        lessonUnit.isNotBlank() && lessonDate != null ->
                            "$lessonUnit • $lessonDate"
                        
                        lessonUnit.isNotBlank() ->
                            lessonUnit
                        
                        lessonDate != null ->
                            lessonDate
                        
                        else ->
                            ""
                    }
                    
                    Text(
                        text = title, 
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold
                    )
                    
                    if (subtitle.isNotBlank()) {
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                StatusChipKawaii(attendance.status)
            }
            
            if (!attendance.excuseReason.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "📝 Excusa: ${attendance.excuseReason}",
                        modifier = Modifier.padding(8.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
        }
    }
}

@Composable
fun StatusChipKawaii(status: AttendanceStatus?) {
    val chipColor = when (status) {
        AttendanceStatus.PRESENT -> GreenPastel
        AttendanceStatus.ABSENT -> RedPastel
        AttendanceStatus.LATE -> OrangePastel
        AttendanceStatus.EXCUSED -> BluePastel
        null -> Color.LightGray.copy(alpha = 0.5f)
    }
    
    val statusText = when (status) {
        AttendanceStatus.PRESENT -> "PRESENTE 🌸"
        AttendanceStatus.ABSENT -> "AUSENTE 😿"
        AttendanceStatus.LATE -> "TARDE ⏰"
        AttendanceStatus.EXCUSED -> "EXCUSA 📝"
        null -> "N/A"
    }
    
    Surface(
        color = chipColor,
        shape = RoundedCornerShape(16.dp)
    ) {
        Text(
            text = statusText,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = DarkSoft
        )
    }
}
