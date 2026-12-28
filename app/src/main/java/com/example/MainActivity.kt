package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.di.AppContainer
import com.example.ui.navigation.BetweenUsApp
import com.example.ui.state.BetweenUsViewModel
import com.example.ui.theme.BetweenUsTheme

class MainActivity : ComponentActivity() {
    private val appContainer by lazy { AppContainer(applicationContext) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: BetweenUsViewModel = viewModel(
                factory = BetweenUsViewModel.Factory(appContainer.conversationRepository)
            )
            val state by viewModel.uiState.collectAsStateWithLifecycle()

            BetweenUsTheme(themeMode = state.prefs.themeMode) {
                BetweenUsApp(viewModel = viewModel)
            }
        }
    }
}
