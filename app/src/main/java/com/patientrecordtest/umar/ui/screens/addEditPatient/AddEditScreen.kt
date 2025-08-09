package com.patientrecordtest.umar.ui.screens.addEditPatient

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.patientrecordtest.umar.ui.repository.local.PatientEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditScreen(viewModel: AddEditViewModel, patientId: Int?, onDone: () -> Unit) {
    val done by viewModel.done.observeAsState(false)
    val ctx = LocalContext.current

    var name by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var condition by remember { mutableStateOf("") }

    val genderOptions = listOf("Male", "Female")
    var expanded by remember { mutableStateOf(false) }


    // If editing, load data
    LaunchedEffect(patientId) {
        patientId?.let { id ->
            viewModel.loadPatient(id)
            viewModel.patient.observeForever { p ->
                p?.let {
                    name = it.name
                    age = it.age.toString()
                    gender = it.gender
                    phone = it.phone
                    condition = it.condition
                }
            }
        }
    }

    if (done) {
        LaunchedEffect(done) {
            viewModel.clearDone(); onDone()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (patientId == null) "Add Patient" else "Edit Patient") })
        }) { padding ->
        Column(
            Modifier
                .padding(padding)
                .padding(12.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Name") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = age,
                onValueChange = { age = it },
                label = { Text("Age") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            /*OutlinedTextField(
                value = gender,
                onValueChange = { gender = it },
                label = { Text("Gender") },
                modifier = Modifier.fillMaxWidth()
            )*/
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = it }
            ) {
                OutlinedTextField(
                    value = gender,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Gender") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(),
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) }
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    genderOptions.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                gender = option
                                expanded = false
                            }
                        )
                    }
                }
            }
            OutlinedTextField(
                value = phone,
                onValueChange = { phone = it },
                label = { Text("Phone") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
            )
            Spacer(Modifier)
            OutlinedTextField(
                value = condition,
                onValueChange = { condition = it },
                label = { Text("Medical Condition") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(30.dp))
            Button(onClick = {
                if (name.isBlank() || age.isBlank() || gender.isBlank() || phone.isBlank() || condition.isBlank()) {
                    Toast.makeText(ctx, "Please fill all fields", Toast.LENGTH_SHORT).show()
                    return@Button
                }
                val ageInt = age.toIntOrNull() ?: 0
                if (patientId == null) {
                    viewModel.addPatient(name, ageInt, gender, phone, condition)
                    Toast.makeText(ctx, "Patient added", Toast.LENGTH_SHORT).show()
                } else {
                    val updated = PatientEntity(
                        id = patientId,
                        name = name,
                        age = ageInt,
                        gender = gender,
                        phone = phone,
                        condition = condition,
                        isSynced = false
                    )
                    viewModel.updatePatient(updated)
                    Toast.makeText(ctx, "Patient updated", Toast.LENGTH_SHORT).show()
                }
            }, modifier = Modifier.fillMaxWidth()) {
                Text(if (patientId == null) "Save" else "Save Changes")
            }
        }
    }

}