package com.example.miboletaapp.ui.screens.grades

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.miboletaapp.data.dto.GradesResponse
import com.example.miboletaapp.ui.state.UiState
import com.example.miboletaapp.utils.pdf.PdfGenerator
import java.util.*

@Composable
fun GradesScreen(viewModel: GradesViewModel) {
    val gradesState by viewModel.gradesState.collectAsState()
    val context = LocalContext.current
    val studentName by viewModel.sessionManager.userName.collectAsState(initial = "Estudiante")
    val studentId by viewModel.sessionManager.username.collectAsState(initial = "")
    
    var showDownloadDialog by remember { mutableStateOf(false) }

    if (showDownloadDialog && gradesState is UiState.Success) {
        AlertDialog(
            onDismissRequest = { showDownloadDialog = false },
            title = { Text("¿Descargar reporte?") },
            text = { Text("¿Estás seguro de que deseas exportar este reporte de calificaciones en formato PDF?") },
            confirmButton = {
                TextButton(onClick = {
                    showDownloadDialog = false
                    /*PdfGenerator.generateGradesPdf(
                        context, studentName ?: "Estudiante", 
                        studentId ?: "", (gradesState as UiState.Success).data
                    )*/
                }) {
                    Text("Descargar")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDownloadDialog = false }) {
                    Text("Cancelar")
                }
            }
        )
    }

    Scaffold(
        floatingActionButton = {
            Column(horizontalAlignment = Alignment.End) {
                if (gradesState is UiState.Success) {
                    FloatingActionButton(
                        onClick = { showDownloadDialog = true },
                        containerColor = MaterialTheme.colorScheme.secondary,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.padding(bottom = 8.dp)
                    ) {
                        Icon(Icons.Default.Download, contentDescription = "Descargar PDF")
                    }
                }
                FloatingActionButton(
                    onClick = { viewModel.fetchGrades() },
                    containerColor = MaterialTheme.colorScheme.primary,
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = "Actualizar", tint = Color.White)
                }
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        when (val state = gradesState) {
            is UiState.Loading -> {
                Box(modifier = Modifier.fillMaxSize().padding(paddingValues), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                }
            }
            is UiState.Success -> {
                GradesList(state.data, paddingValues)
            }
            is UiState.Error -> {
                Box(modifier = Modifier.fillMaxSize().padding(paddingValues), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "Error: ${state.message}", color = MaterialTheme.colorScheme.error)
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = { viewModel.fetchGrades() }, shape = RoundedCornerShape(24.dp)) {
                            Text("Reintentar")
                        }
                    }
                }
            }
            else -> {}
        }
    }
}

@Composable
fun GradesList(data: GradesResponse, scaffoldPadding: PaddingValues) {
    val submissions = data.submissions ?: emptyList()
    val examResults = data.examResults ?: emptyList()
    val customGrades = data.customGrades ?: emptyList()
    val assignments = data.assignments ?: emptyList()
    val exams = data.exams ?: emptyList()

    // Professional Average Calculation: Filter items > 0
    val validScores = mutableListOf<Double>()
    submissions.forEach { it.scoreValue?.let { s -> if (s > 0) validScores.add(s) } }
    examResults.forEach { it.scoreValue?.let { s -> if (s > 0) validScores.add(s) } }
    customGrades.forEach { it.scoreValue?.let { s -> if (s > 0) validScores.add(s) } }

    val average = if (validScores.isNotEmpty()) validScores.average() else 0.0
    val formattedAverage = String.format(Locale.US, "%.1f", average)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(scaffoldPadding),
        contentPadding = PaddingValues(16.dp, 16.dp, 16.dp, 100.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)
                )
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Pets, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "RESUMEN ACADÉMICO", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                    }
                    Text(
                        text = formattedAverage,
                        style = MaterialTheme.typography.displayMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Black
                    )
                }
            }
        }

        if (submissions.isNotEmpty()) {
            item { 
                Text(
                    text = "Tareas 🐾", 
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 8.dp)
                ) 
            }
            items(submissions) { submission ->
                val assignment = assignments.find { it.id == submission.assignmentId }
                GradeItem(
                    title = assignment?.title ?: "Tarea",
                    score = submission.scoreValue,
                    max = assignment?.maxPointsValue ?: 100.0,
                    feedback = submission.feedback ?: "N/A"
                )
            }
        }

        if (examResults.isNotEmpty()) {
            item { 
                Text(
                    text = "Exámenes 🐱", 
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 8.dp, top = 8.dp)
                ) 
            }
            items(examResults) { result ->
                val exam = exams.find { it.id == result.examId }
                GradeItem(
                    title = exam?.title ?: "Examen",
                    score = result.scoreValue,
                    max = exam?.maxPointsValue ?: 100.0
                )
            }
        }
        
        if (customGrades.isNotEmpty()) {
            item { 
                Text(
                    text = "Otros 🐾", 
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 8.dp, top = 8.dp)
                ) 
            }
            items(customGrades) { custom ->
                GradeItem(
                    title = custom.title ?: "Nota",
                    score = custom.scoreValue,
                    max = 100.0
                )
            }
        }
    }
}

@Composable
fun GradeItem(title: String, score: Double?, max: Double, feedback: String? = null) {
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
                Text(
                    text = title, 
                    modifier = Modifier.weight(1f), 
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium
                )
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    val finalScoreText = score?.let { s ->
                        if (s % 1.0 == 0.0) s.toInt().toString() else s.toString()
                    } ?: "0"

                    Text(
                        text = "$finalScoreText / ${max.toInt()}",
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
            if (!feedback.isNullOrBlank() && feedback != "N/A") {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "💬 $feedback",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }
        }
    }
}
