package com.example.criminalintent

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import com.example.criminalintent.databinding.FragmentCrimeDetailBinding
import com.example.criminalintent.Crime
import java.util.UUID
import java.util.Date

class CrimeDetailFragment : Fragment() {
    private  var _binding: FragmentCrimeDetailBinding?= null
    private val binding
        get() = checkNotNull(_binding){
            "binding est null, est ce que la vue est visible ?"
        }

    private lateinit var incident: Crime

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Utilisation de "=" pour les paramètres nommés
        incident = Crime(
            id = UUID.randomUUID(),
            titre = "",
            date = Date(),
            estResolu = false
        )
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentCrimeDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.apply {
            //lien avec l'edit text
            etTitreCrime.doOnTextChanged { text, _, _, _ ->
                incident = incident.copy(titre = text.toString())
            }
            // lien avec le bouton
            btnDateCrime.apply {
                text = incident.date.toString()
                isEnabled = false
            }
            //lien avec le checkbox
            cbCrimeResolu.setOnCheckedChangeListener { _, isChecked ->
                incident = incident.copy(estResolu = isChecked)
            }
        }


    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}