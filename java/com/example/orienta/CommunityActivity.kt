package com.example.orienta

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CommunityActivity : AppCompatActivity() {

    private var isLiked = false
    private var likesCount = 24

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_community)

        // Bouton Retour
        findViewById<View>(R.id.btnBack).setOnClickListener {
            finish()
        }

        // Option plus / Menu
        findViewById<View>(R.id.btnMore).setOnClickListener {
            Toast.makeText(this, "Options de la discussion", Toast.LENGTH_SHORT).show()
        }

        // Like question
        val btnLikeQuestion = findViewById<ImageView>(R.id.btnLikeQuestion)
        val tvLikesQuestion = findViewById<TextView>(R.id.tvLikesQuestion)

        btnLikeQuestion.setOnClickListener {
            isLiked = !isLiked
            if (isLiked) likesCount++ else likesCount--
            tvLikesQuestion.text = likesCount.toString()
            Toast.makeText(
                this,
                if (isLiked) "Vous aimez cette question" else "J'aime retiré",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Partager
        findViewById<View>(R.id.btnShare).setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, "Discussion OrientaMaroc")
                putExtra(
                    Intent.EXTRA_TEXT,
                    "Licence info ou école d’ingénieurs ? Découvrez la discussion sur OrientaMaroc."
                )
            }
            startActivity(Intent.createChooser(shareIntent, "Partager la discussion"))
        }

        // Trier par
        findViewById<View>(R.id.btnSort).setOnClickListener {
            Toast.makeText(this, "Tri des réponses", Toast.LENGTH_SHORT).show()
        }

        // Répondre aux commentaires
        val etReply = findViewById<EditText>(R.id.etReply)
        val btnSendReply = findViewById<View>(R.id.btnSendReply)

        btnSendReply.setOnClickListener {
            val text = etReply.text.toString().trim()
            if (text.isNotEmpty()) {
                Toast.makeText(this, "Réponse envoyée : $text", Toast.LENGTH_SHORT).show()
                etReply.text.clear()
            } else {
                Toast.makeText(this, "Veuillez saisir une réponse", Toast.LENGTH_SHORT).show()
            }
        }

        findViewById<View>(R.id.btnReply1).setOnClickListener {
            etReply.requestFocus()
            Toast.makeText(this, "Répondre à Salma B.", Toast.LENGTH_SHORT).show()
        }

        findViewById<View>(R.id.btnReply2).setOnClickListener {
            etReply.requestFocus()
            Toast.makeText(this, "Répondre à Mehdi E.", Toast.LENGTH_SHORT).show()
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
            // Déjà ici
        }

        findViewById<View>(R.id.navProfile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
            finish()
        }
    }
}
