package com.example.zakatgoldcalculator

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class AboutActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about)

        val tvGithub = findViewById<TextView>(R.id.tvGithub)
        val btnBack = findViewById<Button>(R.id.btnBack)

        // Open GitHub Repository
        tvGithub.setOnClickListener {
            val url = "https://github.com/abatrisyia22-dotcom/ZakatGoldCalculator"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }

        // Back to Main Page
        btnBack.setOnClickListener {
            finish()
        }
    }
}