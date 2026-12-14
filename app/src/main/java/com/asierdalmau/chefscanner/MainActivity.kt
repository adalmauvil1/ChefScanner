package com.asierdalmau.chefscanner

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.asierdalmau.chefscanner.data.remote.SupabaseClient
import com.asierdalmau.chefscanner.ui.theme.ChefScannerTheme
import io.github.jan.supabase.auth.auth

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LaunchedEffect(Unit) {
                try {
                    // Hacemos una petición real al servidor de Auth de Supabase
                    val settings = SupabaseClient.client.auth.currentSessionOrNull()
                    Log.d("SUPABASE_TEST", "✅ CONEXIÓN EXITOSA: $settings")
                } catch (e: Exception) {
                    Log.e("SUPABASE_TEST", "❌ ERROR DE CONEXIÓN: ${e.message}", e)
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ChefScannerTheme {
        Greeting("Android")
    }
}