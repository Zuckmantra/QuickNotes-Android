package com.example.miprimeraappsena

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.miprimeraappsena.ui.NoteListScreen
import com.example.miprimeraappsena.ui.NoteViewModel
import com.example.miprimeraappsena.ui.theme.MiPrimeraAppSENATheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MiPrimeraAppSENATheme {
                val navController = rememberNavController()
                val viewModel: NoteViewModel = hiltViewModel()

                NavHost(navController = navController, startDestination = "list") {
                    composable("list") {
                        NoteListScreen(
                            viewModel = viewModel,
                            onAddNote = { viewModel.saveNote("Nueva Nota", "Contenido...") },
                            onNoteClick = { /* Ver detalle */ }
                        )
                    }
                }
            }
        }
    }
}
