package com.sundar.watchdog
import android.os.Handler
import android.os.Looper
import android.util.Log

class Watchdog(private val timeoutMillis: Long, private val onTimeout: () -> Unit) {

    companion object {
        private const val TAG = "Watchdog"
    }

    private val handler = Handler(Looper.getMainLooper())
    private var resetRunnable: Runnable? = null

    // Start or reset the watchdog timer
    fun feed() {
        resetRunnable?.let {
            handler.removeCallbacks(it)
        }

        resetRunnable = Runnable {
            Log.e(TAG, "Watchdog timeout triggered!")
            onTimeout()
        }

        handler.postDelayed(resetRunnable!!, timeoutMillis)
    }

    // Stop the watchdog
    fun stop() {
        resetRunnable?.let {
            handler.removeCallbacks(it)
        }
    }
}