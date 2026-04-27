package com.example.myapplicationproyecto1

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {

    private val TAG = "LIFECYCLE_DEBUG"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate: La Activity se está creando")

        setContent {
            val viewModel: CounterViewModel = viewModel()
            val count by viewModel.count.collectAsState()

            Column(
                modifier = Modifier.fillMaxSize().padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Contador Seguro: $count",
                    style = MaterialTheme.typography.headlineLarge
                )
                Button(onClick = { viewModel.increment() }) {
                    Text("Incrementar")
                }
            }
        }
    }

    override fun onStart() { super.onStart(); Log.d(TAG, "onStart: La Activity es visible") }
    override fun onResume() { super.onResume(); Log.d(TAG, "onResume: La Activity tiene el foco") }
    override fun onPause() { super.onPause(); Log.d(TAG, "onPause: La Activity pierde el foco") }
    override fun onStop() { super.onStop(); Log.d(TAG, "onStop: La Activity ya no es visible") }
    override fun onDestroy() { super.onDestroy(); Log.d(TAG, "onDestroy: La Activity va a ser destruida") }
}