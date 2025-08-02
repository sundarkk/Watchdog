package com.sundar.watchdog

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
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.sundar.watchdog.ui.theme.WatchDogTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        lateinit var watchdog: Watchdog
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Initialize the watchdog with a 5-second timeout
        watchdog = Watchdog(5000) {
            Log.e("MainActivity", "App is unresponsive! Taking action...")
            // You can restart app, show alert, send logs, etc.
        }

        // Simulate app or process activity
        simulateAppActivity()
    }

    private fun simulateAppActivity() {
        // "Feeding" the watchdog every 3 seconds = healthy
        Thread {
            try {
                while (true) {
                    Thread.sleep(3000) // Simulate work
                    watchdog.feed()   // Reset watchdog
                    Log.i("MainActivity", "Watchdog fed.")
                }
            } catch (e: InterruptedException) {
                e.printStackTrace()
            }
        }.start()
    }

    override fun onDestroy() {
        super.onDestroy()
        watchdog.stop(); // Stop watchdog when app closes
    }
}


