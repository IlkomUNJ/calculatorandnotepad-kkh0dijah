package com.example.tesuts_mocom

import com.example.tesuts_mocom.Calculator.CalculatorScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tesuts_mocom.Calculator.CalculatorApp
import com.example.tesuts_mocom.ui.theme.TesutsmocomTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TesutsmocomTheme {
                MyApp()
            }
        }
    }
}

@Composable
fun MyApp() {
    var currentPage by remember { mutableStateOf("home") }

    when (currentPage) {
        "home" -> HomeScreen(onNavigate = { target -> currentPage = target })
        "calculator" -> CalculatorAppScreen(onNavigate = { target -> currentPage = target })
        "text_editor" -> TextEditorScreen(onBack = { currentPage = "home" })
    }
}

@Composable
fun CalculatorAppScreen(onNavigate: (String) -> Unit) {
    Box(modifier = Modifier.fillMaxSize()) {
        CalculatorApp()

        Button(
            onClick = { onNavigate("home") },
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(8.dp)
        ) {
            Text("Kembali")
        }
    }
}



//@Composable
//fun CalculatorScreen(onBack: () -> Unit) {
//    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(innerPadding)
//                .padding(16.dp),
//            verticalArrangement = Arrangement.Center,
//            horizontalAlignment = Alignment.CenterHorizontally
//        ) {
//            Text("Ini halaman Calculator Scientific")
//            Button(onClick = onBack) {
//                Text("Kembali")
//            }
//        }
//    }
//}

@Composable
fun HomeScreen(onNavigate: (String) -> Unit) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(32.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Selamat Datang!")

            Button(onClick = { onNavigate("calculator") }) {
                Text("Calculator Scientific")
            }

            Button(onClick = { onNavigate("text_editor") }) {
                Text("Text Editor")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewHome() {
    TesutsmocomTheme {
        HomeScreen(onNavigate = {})
    }
}

//@Composable
//fun TextEditorScreen(onBack: () -> Unit) {
//    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(innerPadding)
//                .padding(16.dp),
//            verticalArrangement = Arrangement.Center,
//            horizontalAlignment = Alignment.CenterHorizontally
//        ) {
//            Text("Ini halaman Text Editor")
//            Button(onClick = onBack) {
//                Text("Kembali")
//            }
//        }
//    }
//}
