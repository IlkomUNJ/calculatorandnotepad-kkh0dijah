package com.example.tesuts_mocom.Calculator

import kotlin.toString


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class CalculatorViewModel : ViewModel() {

    var input by mutableStateOf("")
        private set

    var isScientific by mutableStateOf(false)
        private set

    fun onButtonClick(label: String) {
        when (label) {
            "C" -> input = ""  
            "DEL" -> if (input.isNotEmpty()) input = input.dropLast(1)
            "SW" -> isScientific = !isScientific
            "=" -> {
                try {
                    val result = evaluateExpression(input)
                    input = result.toString()
                } catch (e: Exception) {
                    input = "Error"
                }
            }
            "x!" -> {
                try {
                    val value = input.toInt()
                    input = factorial(value).toString()
                } catch (e: Exception) {
                    input = "Error"
                }
            }
            "x^y" -> input += "^"
            else -> input += label
        }
    }
}
