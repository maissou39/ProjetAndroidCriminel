package com.example.criminalintent

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.criminalintent.databinding.ListItemCrimeBinding
class CrimeListAdapter(private val incidents: List<Crime>) : RecyclerView.Adapter<CrimeHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CrimeHolder {
        // Correction : On récupère l'inflater à partir du contexte du parent
        val inflater = LayoutInflater.from(parent.context)
        val binding = ListItemCrimeBinding.inflate(inflater, parent, false)
        return CrimeHolder(binding)
    }

    override fun onBindViewHolder(holder: CrimeHolder, position: Int) {
        // Correction : On récupère l'élément à la position donnée
        val incident = incidents[position]

        holder.apply {
            // Utilisation de l'objet 'incident' récupéré juste au dessus
            binding.crimeTitre.text = incident.titre
            binding.crimeDate.text = incident.date.toString()
        }
    }

    override fun getItemCount() = incidents.size
}