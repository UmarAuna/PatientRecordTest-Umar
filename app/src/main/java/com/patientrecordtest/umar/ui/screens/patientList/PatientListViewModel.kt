package com.patientrecordtest.umar.ui.screens.patientList

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.switchMap
import androidx.lifecycle.viewModelScope
import com.patientrecordtest.umar.ui.repository.local.PatientEntity
import com.patientrecordtest.umar.ui.repository.repository.PatientRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PatientListViewModel @Inject constructor(
    private val repo: PatientRepository
) : ViewModel() {

    val isDarkTheme = mutableStateOf(false)

    val patients: LiveData<List<PatientEntity>> = repo.getAllPatients()

    private val _query = MutableLiveData("")

    val searchResults: LiveData<List<PatientEntity>> = _query.switchMap{ q: String? ->
        if (q.isNullOrBlank()) repo.getAllPatients() else repo.searchPatients(q)
    }

    /*val searchResults: LiveData<List<PatientEntity>> = Transformations.switchMap(_query) { q: String? ->
        if (q.isNullOrBlank()) repo.getAllPatients() else repo.searchPatients(q)
    }*/

    private val _loading = MutableLiveData(false)
    val loading: LiveData<Boolean> = _loading

    private val _syncMessage = MutableLiveData<String?>()
    val syncMessage: LiveData<String?> = _syncMessage

    fun toggleTheme() {
        isDarkTheme.value = !isDarkTheme.value
    }

    fun setQueryPatient(q: String) { _query.value = q }

    fun deletePatient(patient: PatientEntity) {
        viewModelScope.launch { repo.deletePatient(patient) }
    }

    fun syncAll() {
        //TODO add try catch here
        viewModelScope.launch {
            _loading.value = true
            val count = repo.syncUnsyncedPatients()
            _loading.value = false
            _syncMessage.value = "Synced $count records"
        }
    }

    fun clearSyncMessage() { _syncMessage.value = null }



}