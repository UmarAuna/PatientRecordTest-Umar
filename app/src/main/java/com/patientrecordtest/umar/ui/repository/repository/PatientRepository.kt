package com.patientrecordtest.umar.ui.repository.repository

import androidx.lifecycle.LiveData
import com.patientrecordtest.umar.commonModel.PatientPost
import com.patientrecordtest.umar.ui.repository.local.PatientDao
import com.patientrecordtest.umar.ui.repository.local.PatientEntity
import com.patientrecordtest.umar.ui.repository.remote.ApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PatientRepository @Inject constructor(
    private val dao: PatientDao,
    private val api: ApiService
) {
    fun getAllPatients(): LiveData<List<PatientEntity>> {
        try {
            return dao.getAllPatients()
        } catch (e: Exception) {
            throw Exception(e.message)
        }
    }

    fun searchPatients(query: String): LiveData<List<PatientEntity>> {
        try {
            return dao.searchPatients(query)
        } catch (e: Exception) {
            throw Exception(e.message)
        }
    }

    suspend fun addPatient(patient: PatientEntity) {
        try {
            withContext(Dispatchers.IO) {
                dao.insert(patient)
            }
        } catch (e: Exception) {
            throw Exception(e.message)
        }
    }

    suspend fun updatePatient(patient: PatientEntity) {
        try {
            withContext(Dispatchers.IO) {
                dao.update(patient)
            }

        } catch (e: Exception) {
            throw Exception(e.message)
        }
    }

    suspend fun deletePatient(patient: PatientEntity) {
        try {
            withContext(Dispatchers.IO) {
                dao.delete(patient)
            }

        } catch (e: Exception) {
            throw Exception(e.message)
        }

    }

    suspend fun getPatientById(id: Int): PatientEntity? = withContext(Dispatchers.IO) {
        try {
            dao.getPatientById(id)
        } catch (e: Exception) {
            throw Exception(e.message)
        }
    }

    suspend fun syncUnsyncedPatients(): Int = withContext(Dispatchers.IO) {
        val unsynced = dao.getUnsyncedPatients()
        var success = 0
        unsynced.forEach { p ->
            try {
                val data = PatientPost(
                    title = p.name,
                    body = "Age:${p.age},Gender:${p.gender},Phone:${p.phone},Cond:${p.condition}"
                )
                val resp = api.postPatient(data)
                if (resp.isSuccessful) {
                    // mark as synced
                    dao.update(p.copy(isSynced = true))
                    success++
                }
            } catch (e: Exception) {
                // ignore and continue
                //TODO Review this error handling, maybe log it
                throw Exception(e.message)
            }
        }
        success
    }


}