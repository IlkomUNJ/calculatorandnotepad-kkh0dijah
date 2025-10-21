package com.example.tesuts_mocom

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tesuts_mocom.Calculator.CalculatorApp
import com.example.tesuts_mocom.ui.theme.TesutsmocomTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TextEditorScreen(onBack: () -> Unit) {
    var text by remember { mutableStateOf(TextFieldValue("")) }

    var savedTexts by remember {
        mutableStateOf(listOf<Triple<String, Float, Pair<FontWeight, FontStyle>>>())
    }

    var fontSize by remember { mutableStateOf(16.sp) }
    var fontWeight by remember { mutableStateOf(FontWeight.Normal) }
    var fontStyle by remember { mutableStateOf(FontStyle.Normal) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Text Editor") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                label = { Text("Tulis sesuatu di sini...") },
                textStyle = TextStyle(
                    fontSize = fontSize,
                    fontWeight = fontWeight,
                    fontStyle = fontStyle
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = {
                    fontWeight =
                        if (fontWeight == FontWeight.Bold) FontWeight.Normal else FontWeight.Bold
                }) {
                    Text("Bold")
                }
                Button(onClick = {
                    fontStyle =
                        if (fontStyle == FontStyle.Italic) FontStyle.Normal else FontStyle.Italic
                }) {
                    Text("Italic")
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = {
                    if (fontSize.value > 10f) fontSize = (fontSize.value - 2f).sp
                }) {
                    Text("-")
                }
                Text("Ukuran: ${fontSize.value.toInt()}sp")
                Button(onClick = {
                    if (fontSize.value < 40f) fontSize = (fontSize.value + 2f).sp
                }) {
                    Text("+")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = {
                if (text.text.isNotEmpty()) {
                    savedTexts = savedTexts + Triple(
                        text.text,
                        fontSize.value,
                        fontWeight to fontStyle
                    )
                    text = TextFieldValue("")
                }
            }) {
                Text("Simpan")
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text("Hasil Tersimpan:", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(savedTexts.size) { index ->
                    val (note, size, stylePair) = savedTexts[index]
                    val (weight, style) = stylePair

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp),
                        shape = RoundedCornerShape(12.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = note,
                                style = TextStyle(
                                    fontSize = size.sp,
                                    fontWeight = weight,
                                    fontStyle = style
                                )
                            )

                            Button(
                                onClick = {
                                    savedTexts = savedTexts.toMutableList().also { it.removeAt(index) }
                                },
                                shape = RoundedCornerShape(50)
                            ) {
                                Text("Delete")
                            }
                        }
                    }
                }
            }
        }
    }
}

//@Preview(showBackground = true)
//@Composable
//fun TextEditorScreenPreview() {
//    TesutsmocomTheme {
//        TextEditorScreen(
//            onBack = TODO()
//        )
//    }
//}

@Preview(showBackground = true)
@Composable
fun TextEditorScreenPreview() {
    TesutsmocomTheme {
        TextEditorScreen(
            onBack = {}
        )
    }
}
