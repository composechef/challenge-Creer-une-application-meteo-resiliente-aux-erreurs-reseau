package com.composechef.alize

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.CompositionLocalProvider
import com.composechef.alize.di.LocalAppContainer
import com.composechef.alize.navigation.AppNavigation
import com.composechef.alize.ui.theme.AlizeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val container = (application as AlizeApplication).container
        setContent {
            AlizeTheme {
                CompositionLocalProvider(LocalAppContainer provides container) {
                    AppNavigation()
                }
            }
        }
    }
}
