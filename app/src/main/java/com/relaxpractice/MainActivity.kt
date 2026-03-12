package com.relaxpractice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import com.relaxpractice.data.database.AppDatabase
import com.relaxpractice.data.repository.AnxietyRepository
import com.relaxpractice.navigation.BottomNavigationBar
import com.relaxpractice.navigation.SetupNavGraph
import com.relaxpractice.ui.theme.RelaxPracticeTheme
import com.relaxpractice.viewmodel.AnxietyViewModel
import com.relaxpractice.viewmodel.AnxietyViewModelFactory

class MainActivity : ComponentActivity() {
    private val database by lazy { AppDatabase.getDatabase(this) }
    private val repository by lazy { AnxietyRepository(database.anxietyDao()) }
    private val anxietyViewModel: AnxietyViewModel by viewModels {
        AnxietyViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RelaxPracticeTheme {
                val systemUiController = rememberSystemUiController()
                
                val navController = rememberNavController()
                
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Scaffold(
                        bottomBar = { BottomNavigationBar(navController = navController) }
                    ) { paddingValues ->
                        SetupNavGraph(
                            navController = navController,
                            repository = repository,
                            anxietyViewModel = anxietyViewModel
                        )
                    }
                }
            }
        }
    }
}
