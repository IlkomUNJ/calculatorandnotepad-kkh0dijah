package com.example.tesuts_mocom.Calculator

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tesuts_mocom.HomeScreen
import com.example.tesuts_mocom.ui.theme.TesutsmocomTheme


@Composable
fun CalculatorApp(
    modifier: Modifier = Modifier,
    viewModel: CalculatorViewModel = remember { CalculatorViewModel() }
) {
    CalculatorScreen(
        isScientific = viewModel.isScientific,
        input = viewModel.input,
        onButtonClick = viewModel::onButtonClick,
//        modifier = modifier
    )
}


@Composable
fun CalculatorScreen(
    input: String = "",
    isScientific: Boolean = false,
    onButtonClick: (String) -> Unit = {},
    onBack: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(8.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(if (isScientific) 0.5f else 1f)
                .padding(bottom = 8.dp),
            contentAlignment = Alignment.BottomEnd
        ) {
            Text(
                text = input,
                fontSize = if (isScientific) 32.sp else 48.sp,
                color = Color.White,
                maxLines = 3,
                textAlign = TextAlign.End
            )
        }

        val basicButtons = listOf(
            listOf("C", "DEL", "%", "/"),
            listOf("7", "8", "9", "x"),
            listOf("4", "5", "6", "-"),
            listOf("1", "2", "3", "+"),
            listOf("SW", "0", ".", "=")
        )

        val scientificButtons = listOf(
            listOf("C", "DEL", "x!", "x^y"),
            listOf("√", "sin", "cos", "tan"),
            listOf("asin", "acos", "atan", "log"),
            listOf("ln", "π", "e", "/"),
            listOf("7", "8", "9", "x"),
            listOf("4", "5", "6", "-"),
            listOf("1", "2", "3", "+"),
            listOf("SW", "0", ".", "=")
        )

        val buttons = if (isScientific) scientificButtons else basicButtons

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            buttons.forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    row.forEach { label ->
                        CalculatorButton(
                            label = label,
                            onClick = { onButtonClick(label) },
                            modifier = Modifier.weight(1f),
                            isScientific = isScientific
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CalculatorScreenPreview() {
    TesutsmocomTheme {
        CalculatorApp()
    }
}
//@Composable
//fun CalculatorScreen(
//    isScientific: Boolean,
//    onSwitchMode: () -> Unit,
//    modifier: Modifier = Modifier
//) {
//    var input by remember { mutableStateOf("") }
//
//    Column(
//        modifier = modifier
//            .fillMaxSize()
//            .background(Color.Black)
//            .padding(8.dp),
//        verticalArrangement = Arrangement.SpaceBetween
//    ) {
//        Box(
//            modifier = Modifier
//                .fillMaxWidth()
//                .weight(if (isScientific) 0.5f else 1f)
//                .padding(bottom = 8.dp),
//            contentAlignment = Alignment.BottomEnd
//        ) {
//            Text(
//                text = input,
//                fontSize = if (isScientific) 32.sp else 48.sp,
//                color = Color.White,
//                maxLines = 3,
//                textAlign = TextAlign.End
//            )
//        }
//
//        val basicButtons = listOf(
//            listOf("C", "DEL", "%", "/"),
//            listOf("7", "8", "9", "x"),
//            listOf("4", "5", "6", "-"),
//            listOf("1", "2", "3", "+"),
//            listOf("SW", "0", ".", "=")
//        )
//
//        val scientificButtons = listOf(
//            listOf("C", "DEL", "x!", "x^y"),
//            listOf("√", "sin", "cos", "tan"),
//            listOf("asin", "acos", "atan", "log"),
//            listOf("ln", "π", "e", "/"),
//            listOf("7", "8", "9", "x"),
//            listOf("4", "5", "6", "-"),
//            listOf("1", "2", "3", "+"),
//            listOf("SW", "0", ".", "=")
//        )
//
//        val buttons = if (isScientific) scientificButtons else basicButtons
//
//        Column(
//            modifier = Modifier.fillMaxWidth(),
//            verticalArrangement = Arrangement.spacedBy(6.dp)
//        ) {
//            buttons.forEach { row ->
//                Row(
//                    modifier = Modifier.fillMaxWidth(),
//                    horizontalArrangement = Arrangement.spacedBy(6.dp)
//                ) {
//                    row.forEach { label ->
//                        CalculatorButton(
//                            label = label,
//                            onClick = {
//                                when (label) {
//                                    "C" -> input = ""
//                                    "DEL" -> if (input.isNotEmpty()) input = input.dropLast(1)
//                                    "SW" -> onSwitchMode()
//                                    "=" -> {
//                                        try {
//                                            val result = evaluateExpression(input)
//                                            input = result.toString()
//                                        } catch (e: Exception) {
//                                            input = "Error"
//                                        }
//                                    }
//                                    "x!" -> {
//                                        try {
//                                            val value = input.toInt()
//                                            input = factorial(value).toString()
//                                        } catch (e: Exception) {
//                                            input = "Error"
//                                        }
//                                    }
//                                    "x^y" -> input += "^"
//                                    else -> input += label
//                                }
//                            },
//                            modifier = Modifier.weight(1f),
//                            isScientific = isScientific
//                        )
//                    }
//                }
//            }
//        }
//    }
//}
