package com.patientrecordtest.umar.ui.repository.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "patients")
data class PatientEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val age: Int,
    val gender: String,
    val phone: String,
    val condition: String,
    val isSynced: Boolean = false
)