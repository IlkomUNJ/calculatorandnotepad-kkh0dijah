package com.example.tesuts_mocom.Calculator

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CalculatorButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    isScientific: Boolean = false
) {
    val bgColor = when (label) {
        "/", "x", "-", "+", "=", "x^y", "%","x!","√", "sin", "cos", "tan","√", "sin", "cos", "tan","asin", "acos", "atan", "log","ln", "π", "e", "/" -> Color.Magenta
        "C", "DEL" -> Color.Red
        "SW" -> Color.DarkGray
        else -> Color.Gray
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .aspectRatio(if (isScientific) 1.2f else 1f)
            .background(bgColor, shape = RoundedCornerShape(10.dp))
            .clickable { onClick() }
            .padding(4.dp)
    ) {
        Text(
            text = label,
            fontSize = if (isScientific) 16.sp else 22.sp,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
    }
}