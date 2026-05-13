package com.example.laba1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.laba1.ui.theme.Laba1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            Laba1Theme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    Lab1Screen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Lab1Screen(modifier: Modifier = Modifier) {
    var isAreaChecked by remember { mutableStateOf(false) }
    var isPerimeterChecked by remember { mutableStateOf(false) }

    var selectedFigure by remember { mutableStateOf("") }
    var resultText by remember { mutableStateOf("Результат ще не сформовано") }

    var showErrorDialog by remember { mutableStateOf(false) }

    val figures = listOf("Квадрат", "Прямокутник", "Коло", "Трикутник")

    val formulas = mapOf(
        "Квадрат" to mapOf(
            "Площа" to "S = a²",
            "Периметр" to "P = 4a"
        ),
        "Прямокутник" to mapOf(
            "Площа" to "S = a · b",
            "Периметр" to "P = 2(a + b)"
        ),
        "Коло" to mapOf(
            "Площа" to "S = πr²",
            "Периметр" to "P = 2πr"
        ),
        "Трикутник" to mapOf(
            "Площа" to "S = 1/2 · a · h",
            "Периметр" to "P = a + b + c"
        )
    )

    if (showErrorDialog) {
        AlertDialog(
            onDismissRequest = {
                showErrorDialog = false
            },
            title = {
                Text(text = "Помилка")
            },
            text = {
                Text(text = "Завершіть введення всіх даних.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showErrorDialog = false
                    }
                ) {
                    Text(text = "OK")
                }
            }
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Лабораторна робота №1",
            style = MaterialTheme.typography.headlineSmall
        )

        Text(
            text = "Варіант 12",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Оберіть параметри:",
            style = MaterialTheme.typography.titleMedium
        )

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = isAreaChecked,
                onCheckedChange = {
                    isAreaChecked = it
                }
            )

            Text(text = "Площа")
        }

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = isPerimeterChecked,
                onCheckedChange = {
                    isPerimeterChecked = it
                }
            )

            Text(text = "Периметр")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Оберіть фігуру:",
            style = MaterialTheme.typography.titleMedium
        )

        figures.forEach { figure ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .selectable(
                        selected = selectedFigure == figure,
                        onClick = {
                            selectedFigure = figure
                        },
                        role = Role.RadioButton
                    )
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selectedFigure == figure,
                    onClick = {
                        selectedFigure = figure
                    }
                )

                Text(text = figure)
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row {
            Button(
                onClick = {
                    if (selectedFigure.isBlank() || (!isAreaChecked && !isPerimeterChecked)) {
                        showErrorDialog = true
                    } else {
                        val selectedOptions = mutableListOf<String>()
                        val selectedFormulas = mutableListOf<String>()

                        if (isAreaChecked) {
                            selectedOptions.add("площа")
                            selectedFormulas.add(
                                "Площа: ${formulas[selectedFigure]?.get("Площа")}"
                            )
                        }

                        if (isPerimeterChecked) {
                            selectedOptions.add("периметр")
                            selectedFormulas.add(
                                "Периметр: ${formulas[selectedFigure]?.get("Периметр")}"
                            )
                        }

                        resultText =
                            "Обрана фігура: $selectedFigure\n" +
                                    "Обрані параметри: ${selectedOptions.joinToString(", ")}\n\n" +
                                    selectedFormulas.joinToString("\n")
                    }
                }
            ) {
                Text(text = "OK")
            }

            Spacer(modifier = Modifier.padding(horizontal = 6.dp))

            OutlinedButton(
                onClick = {
                    isAreaChecked = false
                    isPerimeterChecked = false
                    selectedFigure = ""
                    resultText = "Результат ще не сформовано"
                }
            ) {
                Text(text = "Cancel")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Результат:",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = resultText,
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outline,
                    shape = RectangleShape
                )
                .padding(12.dp)
        )
    }
}