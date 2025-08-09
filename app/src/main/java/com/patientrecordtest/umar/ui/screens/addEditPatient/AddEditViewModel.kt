package com.patientrecordtest.umar.ui.screens.addEditPatient

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.patientrecordtest.umar.ui.repository.local.PatientEntity
import com.patientrecordtest.umar.ui.repository.repository.PatientRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddEditViewModel @Inject constructor(private val repo: PatientRepository) : ViewModel() {

    private val _done = MutableLiveData<Boolean>(false)
    val done: LiveData<Boolean> = _done

    private val _patient = MutableLiveData<PatientEntity?>()
    val patient: LiveData<PatientEntity?> = _patient

    fun loadPatient(id: Int) {
        //TODO add try catch here
        viewModelScope.launch {
            val p = repo.getPatientById(id)
            _patient.postValue(p)
        }
    }

    fun addPatient(name: String, age: Int, gender: String, phone: String, condition: String) {
        viewModelScope.launch {
            repo.addPatient(
                PatientEntity(
                    name = name,
                    age = age,
                    gender = gender,
                    phone = phone,
                    condition = condition,
                    isSynced = false
                )
            )
            _done.postValue(true)
        }
    }

    fun updatePatient(patient: PatientEntity) {
        //TODO add try catch here
        viewModelScope.launch {
            repo.updatePatient(patient.copy(isSynced = false))
            _done.postValue(true)
        }
    }

    fun clearDone() {
        _done.value = false
    }

    fun getPatientLiveData(id: Int): LiveData<PatientEntity?> {
        // helper to expose a LiveData for Compose LaunchedEffect usage
        loadPatient(id)
        return patient
    }


}