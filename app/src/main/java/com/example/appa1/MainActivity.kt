package com.example.appa1

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var dropMorning: LinearLayout
    private lateinit var dropMidday: LinearLayout
    private lateinit var dropAfternoon: LinearLayout
    private lateinit var dropNightime: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Buttons
        val btnMorning = findViewById<Button>(R.id.btnMorning)
        val btnMidday = findViewById<Button>(R.id.btnMidday)
        val btnAfternoon = findViewById<Button>(R.id.btnAfternoon)
        val btnNightime = findViewById<Button>(R.id.btnNightime)

        // Dropdowns
        dropMorning = findViewById(R.id.dropMorning)
        dropMidday = findViewById(R.id.dropMidday)
        dropAfternoon = findViewById(R.id.dropAfternoon)
        dropNightime = findViewById(R.id.dropNightime)

        // Click listeners for button functionality
        btnMorning.setOnClickListener { toggleExclusive(dropMorning) }
        btnMidday.setOnClickListener { toggleExclusive(dropMidday) }
        btnAfternoon.setOnClickListener { toggleExclusive(dropAfternoon) }
        btnNightime.setOnClickListener { toggleExclusive(dropNightime) }
    }

    private fun toggleExclusive(selected: LinearLayout) {
        val allDrops = listOf(dropMorning, dropMidday, dropAfternoon, dropNightime)

        // If a dropdown is already open then they will be closed
        if (selected.visibility == View.VISIBLE) {
            selected.visibility = View.GONE
            return
        }

        // Close all dropdowns
        allDrops.forEach {
            it.visibility = View.GONE
        }

        // Open selected dropdown list
        selected.visibility = View.VISIBLE
    }
}
