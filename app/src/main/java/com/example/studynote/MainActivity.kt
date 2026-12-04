
package com.example.studynote

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StudyNoteApp()
        }
    }
}

@Composable
fun StudyNoteApp() {
    var selected by remember { mutableStateOf("홈") }

    MaterialTheme {
        Scaffold(
            bottomBar = {
                NavigationBar {
                    listOf("홈", "필기", "PDF", "음악").forEach {
                        NavigationBarItem(
                            selected = selected == it,
                            onClick = { selected = it },
                            icon = { Text(it.take(1)) },
                            label = { Text(it) }
                        )
                    }
                }
            }
        ) { padding ->
            Column(
                Modifier.fillMaxSize()
                    .background(Color(0xFFF4F6FA))
                    .padding(padding)
                    .padding(16.dp)
            ) {
                Text(
                    "StudyNote",
                    style = MaterialTheme.typography.headlineMedium
                )

                Spacer(Modifier.height(20.dp))

                when (selected) {
                    "홈" -> {
                        Text("나의 학습 공간")
                        Text("필기, PDF, 음악을 한곳에서 관리하세요.")
                    }
                    "필기" -> DrawingScreen()
                    "PDF" -> Text("PDF 자료실")
                    "음악" -> Text("음악 플레이어")
                }
            }
        }
    }
}

@Composable
fun DrawingScreen() {
    val strokes = remember { mutableStateListOf<List<Offset>>() }
    var current by remember { mutableStateOf(listOf<Offset>()) }
    var eraser by remember { mutableStateOf(false) }

    Column(Modifier.fillMaxSize()) {
        Text("필기 노트", style = MaterialTheme.typography.titleLarge)

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                selected = !eraser,
                onClick = { eraser = false },
                label = { Text("펜") }
            )

            FilterChip(
                selected = eraser,
                onClick = { eraser = true },
                label = { Text("지우개") }
            )

            OutlinedButton(onClick = {
                if (strokes.isNotEmpty()) {
                    strokes.removeAt(strokes.lastIndex)
                }
            }) {
                Text("실행 취소")
            }
        }

        Canvas(
            Modifier.fillMaxWidth()
                .weight(1f)
                .background(Color.White, RoundedCornerShape(12.dp))
                .pointerInput(eraser) {
                    detectDragGestures(
                        onDragStart = {
                            current = listOf(it)
                        },
                        onDrag = { change, _ ->
                            current = current + change.position
                            change.consume()
                        },
                        onDragEnd = {
                            if (current.size > 1) {
                                strokes.add(current)
                            }
                            current = emptyList()
                        }
                    )
                }
        ) {
            (strokes.toList() + listOf(current)).forEach { points ->
                if (points.size > 1) {
                    val path = Path().apply {
                        moveTo(points.first().x, points.first().y)
                        points.drop(1).forEach {
                            lineTo(it.x, it.y)
                        }
                    }

                    drawPath(
                        path = path,
                        color = if (eraser) Color.White
                                else Color(0xFF17243B),
                        style = Stroke(
                            width = if (eraser) 35f else 4f
                        )
                    )
                }
            }
        }
    }
}
