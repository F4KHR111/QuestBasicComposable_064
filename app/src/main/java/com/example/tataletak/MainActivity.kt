package com.example.tataletak

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
// Import untuk WindowCompat dan enableEdgeToEdge
import androidx.core.view.WindowCompat
// Import theme
import com.example.tataletak.ui.theme.TataLetakTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Enable edge to edge
        WindowCompat.setDecorFitsSystemWindows(window, false)

        setContent {
            TataLetakTheme {
                Scaffold(modifier = Modifier.padding()) { innerPadding ->
                    // Panggil composable layout utama dengan padding dari Scaffold
                    TataLetakBoxColumnRow(
                        modifier = Modifier.padding(paddingValues = innerPadding)
                    )
                }
            }
        }
    }
}

// Fungsi composable Anda (pastikan ada di file yang sama atau diimport)
@Composable
fun TataLetakBoxColumnRow(modifier: Modifier = Modifier) {
    // Isi composable Anda di sini
    Text(text = "Hello Layout", modifier = modifier)
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    TataLetakTheme {
        TataLetakBoxColumnRow()
    }
}