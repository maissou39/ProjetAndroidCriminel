package com.example.criminalintent

import androidx.lifecycle.ViewModel
import com.example.criminalintent.Crime
import java.util.Date
import java.util.UUID

class CrimeListViewModel : ViewModel() {

    val listeIncident = mutableListOf<Crime>()
init {
    for (i in 0 until 100) {
        val incident = Crime(
            id = UUID.randomUUID(),
            titre = "Incident numéro $i",
            date = Date(),
            estResolu = i % 2 == 0
        )
        listeIncident += incident
    }
}
}

