package com.example.miboletaapp.utils.pdf

import android.content.ContentValues
import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import android.widget.Toast
import com.example.miboletaapp.data.dto.GradesResponse
import java.io.File
import java.io.FileOutputStream
import java.util.*

object PdfGenerator {
/*
    fun generateGradesPdf(
        context: Context,
        studentName: String,
        studentId: String,
        gradesData: GradesResponse
    ) {
        val pdfDocument = PdfDocument()
        val titlePaint = Paint().apply {
            textSize = 20f
            isFakeBoldText = true
        }
        val headerPaint = Paint().apply {
            textSize = 14f
            isFakeBoldText = true
        }
        val textPaint = Paint().apply {
            textSize = 12f
        }

        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
        val page = pdfDocument.startPage(pageInfo)
        val canvas: Canvas = page.canvas

        var y = 50f
        canvas.drawText("Reporte de Calificaciones - Mi Boleta", 50f, y, titlePaint)
        y += 40f

        canvas.drawText("Estudiante: $studentName", 50f, y, textPaint)
        y += 20f
        canvas.drawText("Matrícula: $studentId", 50f, y, textPaint)
        y += 40f

        val submissions = gradesData.submissions ?: emptyList()
        val examResults = gradesData.examResults ?: emptyList()
        val customGrades = gradesData.customGrades ?: emptyList()
        val assignments = gradesData.assignments ?: emptyList()
        val exams = gradesData.exams ?: emptyList()

        val allScores = mutableListOf<Double>()
        submissions.forEach { it.scoreValue?.let { s -> allScores.add(s) } }
        examResults.forEach { it.scoreValue?.let { s -> allScores.add(s) } }
        customGrades.forEach { it.scoreValue?.let { s -> allScores.add(s) } }
        val average = if (allScores.isNotEmpty()) allScores.average() else 0.0

        canvas.drawText("Promedio General: ${String.format(Locale.getDefault(), "%.2f", average)}", 50f, y, headerPaint)
        y += 40f

        canvas.drawText("Desglose de Calificaciones:", 50f, y, headerPaint)
        y += 25f

        submissions.forEach { sub ->
            val assignment = assignments.find { it.id == sub.assignmentId }
            val title = assignment?.title ?: "Tarea"
            val max = assignment?.maxPointsValue ?: 100.0
            val score = sub.scoreValue?.let { s -> if (s % 1.0 == 0.0) s.toInt().toString() else s.toString() } ?: "N/A"
            canvas.drawText("🐾 $title: $score / ${max.toInt()}", 60f, y, textPaint)
            y += 20f
            if (y > 780) return@forEach 
        }

        examResults.forEach { res ->
            val exam = exams.find { it.id == res.examId }
            val title = exam?.title ?: "Examen"
            val max = exam?.maxPointsValue ?: 100.0
            val score = res.scoreValue?.let { s -> if (s % 1.0 == 0.0) s.toInt().toString() else s.toString() } ?: "N/A"
            canvas.drawText("🐱 $title: $score / ${max.toInt()}", 60f, y, textPaint)
            y += 20f
            if (y > 780) return@forEach
        }

        pdfDocument.finishPage(page)
        savePdf(context, pdfDocument, "Boleta_Calificaciones.pdf")
    }

    fun generateAttendancePdf(
        context: Context,
        studentName: String,
        studentId: String,
        gradesData: GradesResponse
    ) {
        val pdfDocument = PdfDocument()
        val titlePaint = Paint().apply { textSize = 20f; isFakeBoldText = true }
        val textPaint = Paint().apply { textSize = 12f }

        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
        val page = pdfDocument.startPage(pageInfo)
        val canvas: Canvas = page.canvas

        var y = 50f
        canvas.drawText("Reporte de Asistencia - Mi Boleta", 50f, y, titlePaint)
        y += 40f
        canvas.drawText("Estudiante: $studentName", 50f, y, textPaint)
        y += 20f
        canvas.drawText("Matrícula: $studentId", 50f, y, textPaint)
        y += 40f

        val attendances = gradesData.attendances ?: emptyList()

        canvas.drawText("Registro de Clases:", 50f, y, Paint().apply { textSize = 14f; isFakeBoldText = true })
        y += 25f

        attendances.forEach { att ->
            val lessonTitle = att.lesson?.title ?: "Clase"
            val status = att.status?.name ?: "N/A"
            val subtitle = att.displaySubtitle
            canvas.drawText("📅 $subtitle: $lessonTitle - [$status]", 60f, y, textPaint)
            y += 20f
            if (y > 780) return@forEach
        }

        pdfDocument.finishPage(page)
        savePdf(context, pdfDocument, "Reporte_Asistencia.pdf")
    }

    private fun savePdf(context: Context, pdfDocument: PdfDocument, fileName: String) {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                val contentValues = ContentValues().apply {
                    put(MediaStore.MediaColumns.DISPLAY_NAME, fileName)
                    put(MediaStore.MediaColumns.MIME_TYPE, "application/pdf")
                    put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS)
                }
                val resolver = context.contentResolver
                val uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues)
                uri?.let {
                    resolver.openOutputStream(it)?.use { outputStream ->
                        pdfDocument.writeTo(outputStream)
                    }
                    Toast.makeText(context, "PDF guardado en Descargas ✨", Toast.LENGTH_LONG).show()
                }
            } else {
                val downloadsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                val file = File(downloadsDir, fileName)
                pdfDocument.writeTo(FileOutputStream(file))
                Toast.makeText(context, "PDF guardado en Descargas ✨", Toast.LENGTH_LONG).show()
            }
        } catch (e: Exception) {
            Toast.makeText(context, "Error al guardar PDF: ${e.message}", Toast.LENGTH_SHORT).show()
        } finally {
            pdfDocument.close()
        }
    }
*/
}
