package com.example.orienta

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ResultsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_results)

        // Liens "Explorer cette filière" des deux cartes
        val btnFormation1 = findViewById<View>(R.id.btnFormation1)
        val btnFormation2 = findViewById<View>(R.id.btnFormation2)

        // "Affiner mes réponses" (remplace l'ancien btnExplore)
        val btnAffiner = findViewById<View>(R.id.btnAffiner)

        // Bouton filtre en haut à droite
        val btnFilter = findViewById<View>(R.id.btnFilter)

        // Barre de navigation du bas
        val navHome = findViewById<View>(R.id.navHome)
        val navExplore = findViewById<View>(R.id.navExplore)
        val navCommunity = findViewById<View>(R.id.navCommunity)
        val navProfile = findViewById<View>(R.id.navProfile)

        btnFormation1.setOnClickListener {
            Toast.makeText(
                this,
                "Formation : Licence Informatique",
                Toast.LENGTH_SHORT
            ).show()
        }

        btnFormation2.setOnClickListener {
            Toast.makeText(
                this,
                "Formation : Génie informatique",
                Toast.LENGTH_SHORT
            ).show()
        }

        btnAffiner.setOnClickListener {
            startActivity(Intent(this, ExploreActivity::class.java))
        }

        btnFilter.setOnClickListener {
            Toast.makeText(this, "Filtres", Toast.LENGTH_SHORT).show()
        }

        navHome.setOnClickListener {
            // Déjà sur l'accueil
        }

        navExplore.setOnClickListener {
            startActivity(Intent(this, ExploreActivity::class.java))
        }

        navCommunity.setOnClickListener {
            startActivity(Intent(this, CommunityActivity::class.java))
        }

        navProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }
}