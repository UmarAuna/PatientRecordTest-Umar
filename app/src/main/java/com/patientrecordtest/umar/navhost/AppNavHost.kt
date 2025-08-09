package com.patientrecordtest.umar.navhost

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.patientrecordtest.umar.ui.screens.addEditPatient.AddEditScreen
import com.patientrecordtest.umar.ui.screens.addEditPatient.AddEditViewModel
import com.patientrecordtest.umar.ui.screens.patientList.PatientListScreen
import com.patientrecordtest.umar.ui.screens.patientList.PatientListViewModel


@Composable
fun AppNavHost(viewModel: PatientListViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "listPatients") {
        composable("listPatients") {
            val vm: PatientListViewModel = hiltViewModel()
            PatientListScreen(
                //viewModel = vm,
                viewModel = viewModel,
                onAdd = { navController.navigate("addPatient") },
                onOpen = { id -> navController.navigate("editPatient/$id") }
            )
        }

        composable("addPatient") {
            val vm: AddEditViewModel = hiltViewModel()
            AddEditScreen(viewModel = vm, patientId = null) { navController.popBackStack() }
        }

        composable(
            route = "editPatient/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            val vm: AddEditViewModel = hiltViewModel()
            AddEditScreen(viewModel = vm, patientId = id) { navController.popBackStack() }
        }
    }
}