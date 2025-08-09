package com.patientrecordtest.umar.ui.screens.patientList


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.patientrecordtest.umar.ui.repository.local.PatientEntity




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PatientListScreen(
    viewModel: PatientListViewModel, onAdd: () -> Unit, onOpen: (Int) -> Unit
) {
    val patients by viewModel.searchResults.observeAsState(listOf())
    val loading by viewModel.loading.observeAsState(false)
    val syncMsg by viewModel.syncMessage.observeAsState()

    var query by remember { mutableStateOf("") }

    val isDarkTheme by viewModel.isDarkTheme

    LaunchedEffect(syncMsg) {
        syncMsg?.let {
            viewModel.clearSyncMessage()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("MyPatients") }, actions = {
                IconButton(onClick = { viewModel.toggleTheme() }) {
                    Icon(
                        painter = if (isDarkTheme) {
                            painterResource(id = com.patientrecordtest.umar.R.drawable.sun)
                        } else {
                            painterResource(id = com.patientrecordtest.umar.R.drawable.moon)
                        },
                        contentDescription = if (isDarkTheme) "Switch to Light Mode" else "Switch to Dark Mode"
                    )
                }
                TextButton(onClick = { viewModel.syncAll() }) { Text("Sync Records") }
                TextButton(onClick = onAdd) { Text("Add Patient") }
            })
        }
    ) { padding ->
        Column(modifier = Modifier
            .padding(padding)
            .padding(12.dp)) {
            OutlinedTextField(
                value = query,
                onValueChange = {
                    query = it
                    viewModel.setQueryPatient(it)
                },
                label = { Text("Search by name") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            if (loading) LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            if (patients.isEmpty() && !loading) {
                Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "No patients",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }

            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(patients) { p ->
                    PatientListItem(
                        p,
                        onOpen = { onOpen(p.id) },
                        onDelete = { viewModel.deletePatient(p) })
                }
            }
        }
    }

}

@Composable
fun PatientListItem(patient: PatientEntity, onOpen: () -> Unit, onDelete: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(6.dp)
            .clickable { onOpen() }) {
        Row(modifier = Modifier.padding(13.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = patient.name, style = MaterialTheme.typography.titleLarge)
                Text(text = "${patient.age} • ${patient.gender}")
                Text(text = patient.condition, style = MaterialTheme.typography.bodyMedium)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = if (patient.isSynced) "Synced" else "Unsynced",
                    style = MaterialTheme.typography.labelSmall
                )
                Spacer(modifier = Modifier.height(8.dp))
                //Text(modifier = Modifier.clickable { onDelete() }, text = "Delete")
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete",
                    tint = MaterialTheme.colorScheme.error,
                    modifier = Modifier
                        .clickable { onDelete() }
                        .size(25.dp)
                )
            }
        }
    }
}