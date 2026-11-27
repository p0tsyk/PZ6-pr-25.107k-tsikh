package com.example.pz6_pr_25107k_tsikh

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import com.example.pz6_pr_25107k_tsikh.ui.HomeScreen
import com.example.pz6_pr_25107k_tsikh.ui.theme.PZ6pr25107ktsikhTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // State хранится снаружи Composable-функций (state hoisting, уроки 6 и 7)
        val clickCount = mutableIntStateOf(0)
        val checked = mutableStateOf(false)
        val inputText = mutableStateOf("Привет, Compose!")

        setContent {
            PZ6pr25107ktsikhTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    HomeScreen(
                        counter = clickCount,
                        onCounterClick = { clickCount.intValue++ },
                        checked = checked,
                        onCheckedChange = { checked.value = it },
                        text = inputText,
                        onValueChange = { inputText.value = it },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
