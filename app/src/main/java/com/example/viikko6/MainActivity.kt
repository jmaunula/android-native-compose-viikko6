package com.example.viikko6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.viikko6.navigation.ROUTE_CALENDAR
import com.example.viikko6.navigation.ROUTE_HOME
import com.example.viikko6.navigation.ROUTE_SETTINGS
import com.example.viikko6.view.CalendarScreen
import com.example.viikko6.view.HomeScreen
import com.example.viikko6.view.SettingsScreen
import com.example.viikko6.viewmodel.TaskViewModel
import com.example.viikko6.data.local.AppDatabase
import com.example.viikko6.data.repository.TaskRepository

class MainActivity : ComponentActivity() {

    private val database by lazy { AppDatabase.getDatabase(applicationContext) }

    private val repository by lazy { TaskRepository(database.taskDao()) }

    private val viewModel: TaskViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                @Suppress("UNCHECKED_CAST")
                return TaskViewModel(repository) as T
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val navController = rememberNavController()

            NavHost(navController = navController, startDestination = ROUTE_HOME) {

                composable(ROUTE_HOME) {
                    HomeScreen(
                        viewModel = viewModel,
                        onTaskClick = { id -> viewModel.openTask(id) },
                        onAddClick = { viewModel.addTaskDialogVisible.value = true },
                        onNavigateCalendar = { navController.navigate(ROUTE_CALENDAR) },
                        onNavigateSettings = { navController.navigate(ROUTE_SETTINGS) }
                    )
                }

                composable(ROUTE_CALENDAR) {
                    CalendarScreen(
                        viewModel = viewModel,
                        onTaskClick = { id -> viewModel.openTask(id) },
                        onNavigateHome = { navController.navigate(ROUTE_HOME) }
                    )
                }

                composable(ROUTE_SETTINGS) {
                    SettingsScreen(
                        onNavigateHome = { navController.navigate(ROUTE_HOME) }
                    )
                }
            }
        }
    }
}