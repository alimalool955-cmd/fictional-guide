package com.zero.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.zero.app.ui.ZeroApp
import com.zero.app.ui.theme.ZeroTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ZeroTheme {
                ZeroApp()
            }
        }
    }
}
