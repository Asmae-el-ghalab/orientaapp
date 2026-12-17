package com.example.orienta

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView

class ProfileActivity : AppCompatActivity() {

    private lateinit var tvInitials: TextView
    private lateinit var tvUserName: TextView
    private lateinit var tvUserSubtitle: TextView
    private lateinit var containerInterests: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        tvInitials = findViewById(R.id.tvInitials)
        tvUserName = findViewById(R.id.tvUserName)
        tvUserSubtitle = findViewById(R.id.tvUserSubtitle)
        containerInterests = findViewById(R.id.containerInterests)

        // Charger les données du profil
        loadProfileData()

        // Bouton Paramètres
        findViewById<View>(R.id.btnSettings).setOnClickListener {
            Toast.makeText(this, "Paramètres de l'application", Toast.LENGTH_SHORT).show()
        }

        // Crayon pour éditer le profil
        findViewById<View>(R.id.btnEditProfile).setOnClickListener {
            showEditProfileDialog()
        }

        // Lien "Modifier mon profil d'orientation"
        findViewById<View>(R.id.btnEditOrientation).setOnClickListener {
            showEditProfileDialog()
        }

        // Clics sur les cartes favoris
        findViewById<View>(R.id.cardFav1).setOnClickListener {
            Toast.makeText(this, "Licence Informatique", Toast.LENGTH_SHORT).show()
        }
        findViewById<View>(R.id.cardFav2).setOnClickListener {
            Toast.makeText(this, "ENSAM Casablanca", Toast.LENGTH_SHORT).show()
        }
        findViewById<View>(R.id.cardFav3).setOnClickListener {
            Toast.makeText(this, "Développeur logiciel", Toast.LENGTH_SHORT).show()
        }

        // Barre de navigation du bas
        findViewById<View>(R.id.navHome).setOnClickListener {
            startActivity(Intent(this, ResultsActivity::class.java))
            finish()
        }

        findViewById<View>(R.id.navExplore).setOnClickListener {
            startActivity(Intent(this, ExploreActivity::class.java))
            finish()
        }

        findViewById<View>(R.id.navCommunity).setOnClickListener {
            startActivity(Intent(this, CommunityActivity::class.java))
            finish()
        }

        findViewById<View>(R.id.navProfile).setOnClickListener {
            // Déjà sur la page Profil
        }
    }

    private fun loadProfileData() {
        val name = Session.getString(this, "user_name", "Yassine Amrani")
        val level = Session.getString(this, "level", "Bac")
        val city = Session.getString(this, "city", "Casablanca")
        val defaultInterests = setOf("Informatique", "Ingénierie")
        val interests = Session.getSet(this, "interests", defaultInterests).ifEmpty { defaultInterests }

        // Calculer les initiales (ex: "Yassine Amrani" -> "YA")
        val parts = name.trim().split(" ")
        val initials = when {
            parts.size >= 2 -> "${parts[0].firstOrNull()?.uppercaseChar() ?: ""}${parts[1].firstOrNull()?.uppercaseChar() ?: ""}"
            parts.isNotEmpty() && parts[0].isNotEmpty() -> parts[0].take(2).uppercase()
            else -> "YA"
        }

        tvInitials.text = initials
        tvUserName.text = name
        tvUserSubtitle.text = "$level · $city"

        // Remplir les puces d'intérêts
        containerInterests.removeAllViews()
        interests.forEach { interest ->
            val card = MaterialCardView(this).apply {
                radius = dpToPx(20).toFloat()
                cardElevation = 0f
                setCardBackgroundColor(Color.parseColor("#2563EB"))
                strokeWidth = 0
            }

            val tv = TextView(this).apply {
                text = interest
                setTextColor(Color.WHITE)
                textSize = 13f
                setTypeface(null, android.graphics.Typeface.BOLD)
                setPadding(dpToPx(16), dpToPx(8), dpToPx(16), dpToPx(8))
            }

            card.addView(tv)

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(0, 0, dpToPx(8), 0)
            }

            containerInterests.addView(card, params)
        }
    }

    private fun showEditProfileDialog() {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dpToPx(24), dpToPx(16), dpToPx(24), dpToPx(16))
        }

        val etName = EditText(this).apply {
            hint = "Nom et prénom"
            setText(Session.getString(this@ProfileActivity, "user_name", "Yassine Amrani"))
        }

        val etLevel = EditText(this).apply {
            hint = "Niveau d'études (ex: Bac)"
            setText(Session.getString(this@ProfileActivity, "level", "Bac"))
        }

        val etCity = EditText(this).apply {
            hint = "Ville (ex: Casablanca)"
            setText(Session.getString(this@ProfileActivity, "city", "Casablanca"))
        }

        val defaultInterests = setOf("Informatique", "Ingénierie")
        val currentInterests = Session.getSet(this, "interests", defaultInterests).ifEmpty { defaultInterests }
        val etInterests = EditText(this).apply {
            hint = "Centres d'intérêt (séparés par des virgules)"
            setText(currentInterests.joinToString(", "))
        }

        layout.addView(TextView(this).apply {
            text = "Nom & Prénom"
            setTypeface(null, android.graphics.Typeface.BOLD)
            setTextColor(Color.parseColor("#14284B"))
            textSize = 13f
        })
        layout.addView(etName)

        layout.addView(TextView(this).apply {
            text = "\nNiveau d'études"
            setTypeface(null, android.graphics.Typeface.BOLD)
            setTextColor(Color.parseColor("#14284B"))
            textSize = 13f
        })
        layout.addView(etLevel)

        layout.addView(TextView(this).apply {
            text = "\nVille"
            setTypeface(null, android.graphics.Typeface.BOLD)
            setTextColor(Color.parseColor("#14284B"))
            textSize = 13f
        })
        layout.addView(etCity)

        layout.addView(TextView(this).apply {
            text = "\nCentres d'intérêt"
            setTypeface(null, android.graphics.Typeface.BOLD)
            setTextColor(Color.parseColor("#14284B"))
            textSize = 13f
        })
        layout.addView(etInterests)

        AlertDialog.Builder(this)
            .setTitle("Modifier mon profil")
            .setView(layout)
            .setPositiveButton("Enregistrer") { dialog, _ ->
                val newName = etName.text.toString().trim()
                val newLevel = etLevel.text.toString().trim()
                val newCity = etCity.text.toString().trim()
                val newInterestsStr = etInterests.text.toString().trim()

                if (newName.isNotEmpty()) Session.saveString(this, "user_name", newName)
                if (newLevel.isNotEmpty()) Session.saveString(this, "level", newLevel)
                if (newCity.isNotEmpty()) Session.saveString(this, "city", newCity)

                val newInterests = newInterestsStr.split(",")
                    .map { it.trim() }
                    .filter { it.isNotEmpty() }
                    .toSet()

                if (newInterests.isNotEmpty()) {
                    Session.saveSet(this, "interests", newInterests)
                }

                loadProfileData()
                Toast.makeText(this, "Profil mis à jour !", Toast.LENGTH_SHORT).show()
                dialog.dismiss()
            }
            .setNegativeButton("Annuler") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    private fun dpToPx(dp: Int): Int {
        return (dp * resources.displayMetrics.density).toInt()
    }
}
