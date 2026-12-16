package com.example.orienta

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ExploreActivity : AppCompatActivity() {

    private val blue = Color.parseColor("#2563EB")
    private val gray = Color.parseColor("#5F6B7A")

    private lateinit var tabIds: List<Int>
    private lateinit var cards: List<Triple<View, Int, String>>
    private lateinit var etSearch: EditText
    private lateinit var tvResultats: TextView
    private var selectedTab = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_explore)

        etSearch = findViewById(R.id.etSearch)
        tvResultats = findViewById(R.id.tvResultats)

        // Onglets : 0 = Tout, 1 = Universités, 2 = Écoles, 3 = Formations, 4 = Métiers
        tabIds = listOf(
            R.id.tabAll, R.id.tabUniv, R.id.tabEcoles, R.id.tabFormations, R.id.tabMetiers
        )

        // Cartes : (vue, catégorie, mots-clés lus depuis android:tag)
        cards = listOf(
            R.id.cardUniversite to 1,
            R.id.cardEcole to 2,
            R.id.cardFormation to 3,
            R.id.cardMetier to 4
        ).map { (id, cat) ->
            val v = findViewById<View>(id)
            Triple(v, cat, (v.tag as? String).orEmpty())
        }

        tabIds.forEachIndexed { index, id ->
            findViewById<View>(id).setOnClickListener {
                selectedTab = index
                updateTabs()
                applyFilters()
            }
        }

        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, st: Int, c: Int, a: Int) {}
            override fun onTextChanged(s: CharSequence?, st: Int, b: Int, c: Int) {
                applyFilters()
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // Clics sur les cartes
        findViewById<View>(R.id.cardUniversite).setOnClickListener { toast("Université Hassan II") }
        findViewById<View>(R.id.cardEcole).setOnClickListener { toast("ENSAM Casablanca") }
        findViewById<View>(R.id.cardFormation).setOnClickListener { toast("Licence Informatique") }
        findViewById<View>(R.id.cardMetier).setOnClickListener { toast("Développeur logiciel") }

        // Puces et filtre
        findViewById<View>(R.id.chipVille).setOnClickListener { toast("Choisir une ville") }
        findViewById<View>(R.id.chipDomaine).setOnClickListener { toast("Choisir un domaine") }
        findViewById<View>(R.id.btnFilter).setOnClickListener { toast("Filtres") }

        // Barre de navigation
        findViewById<View>(R.id.navHome).setOnClickListener {
            startActivity(Intent(this, ResultsActivity::class.java))
        }
        findViewById<View>(R.id.navExplore).setOnClickListener { /* déjà ici */ }
        findViewById<View>(R.id.navCommunity).setOnClickListener {
            startActivity(Intent(this, CommunityActivity::class.java))
        }
        findViewById<View>(R.id.navProfile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }

    private fun updateTabs() {
        tabIds.forEachIndexed { index, id ->
            val tab = findViewById<LinearLayout>(id)
            val label = tab.getChildAt(0) as TextView
            val line = tab.getChildAt(1)
            val active = index == selectedTab
            label.setTextColor(if (active) blue else gray)
            label.setTypeface(null, if (active) Typeface.BOLD else Typeface.NORMAL)
            line.setBackgroundColor(if (active) blue else Color.TRANSPARENT)
        }
    }

    private fun applyFilters() {
        val query = etSearch.text.toString().trim().lowercase()
        var visibles = 0
        cards.forEach { (view, category, keywords) ->
            val okTab = selectedTab == 0 || selectedTab == category
            val okQuery = query.isEmpty() || keywords.contains(query)
            val show = okTab && okQuery
            view.visibility = if (show) View.VISIBLE else View.GONE
            if (show) visibles++
        }
        tvResultats.text = when {
            selectedTab == 0 && query.isEmpty() -> "12 résultats"
            visibles <= 1 -> "$visibles résultat"
            else -> "$visibles résultats"
        }
    }

    private fun toast(message: String) =
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
}