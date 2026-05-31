package com.example.zakatgoldcalculator

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.*

class MainActivity : Activity() {

    private lateinit var etWeight: EditText
    private lateinit var etPrice: EditText
    private lateinit var spinnerType: Spinner
    private lateinit var btnCalculate: Button
    private lateinit var btnReset: Button
    private lateinit var btnMenu: TextView
    private lateinit var tvTotalValue: TextView
    private lateinit var tvPayableValue: TextView
    private lateinit var tvZakat: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etWeight = findViewById(R.id.etWeight)
        etPrice = findViewById(R.id.etPrice)
        spinnerType = findViewById(R.id.spinnerType)
        btnCalculate = findViewById(R.id.btnCalculate)
        btnReset = findViewById(R.id.btnReset)
        btnMenu = findViewById(R.id.btnMenu)
        tvTotalValue = findViewById(R.id.tvTotalValue)
        tvPayableValue = findViewById(R.id.tvPayableValue)
        tvZakat = findViewById(R.id.tvZakat)

        spinnerType.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            arrayOf(
                "Keep (85 gram)",
                "Wear (200 gram)"
            )
        )

        btnCalculate.setOnClickListener {
            calculateZakat()
        }

        btnReset.setOnClickListener {
            resetForm()
        }

        btnMenu.setOnClickListener {
            val popup = PopupMenu(this, btnMenu)
            popup.menuInflater.inflate(R.menu.button_nav_menu, popup.menu)

            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.menu_about -> {
                        startActivity(Intent(this, AboutActivity::class.java))
                        true
                    }

                    R.id.menu_share -> {
                        val shareIntent = Intent(Intent.ACTION_SEND)
                        shareIntent.type = "text/plain"
                        shareIntent.putExtra(
                            Intent.EXTRA_TEXT,
                            "Check out my Zakat Gold Calculator App:\nhttps://github.com/abatrisyia22-dotcom/ZakatGoldCalculator"
                        )
                        startActivity(Intent.createChooser(shareIntent, "Share App"))
                        true
                    }

                    else -> false
                }
            }

            popup.show()
        }
    }

    private fun calculateZakat() {
        val weightText = etWeight.text.toString()
        val priceText = etPrice.text.toString()
        val type = spinnerType.selectedItem.toString()

        if (weightText.isEmpty() || priceText.isEmpty()) {
            Toast.makeText(this, "Please fill in all required fields.", Toast.LENGTH_SHORT).show()
            return
        }

        val weight = weightText.toDouble()
        val price = priceText.toDouble()

        if (weight <= 0 || price <= 0) {
            Toast.makeText(this, "Please enter valid values.", Toast.LENGTH_SHORT).show()
            return
        }

        val totalGoldValue = weight * price

        val uruf = if (type.contains("Keep")) {
            85.0
        } else {
            200.0
        }

        var payableWeight = weight - uruf
        if (payableWeight < 0) {
            payableWeight = 0.0
        }

        val zakatPayableValue = payableWeight * price
        val totalZakat = zakatPayableValue * 0.025

        tvTotalValue.text = "RM %.2f".format(totalGoldValue)
        tvPayableValue.text = "RM %.2f".format(zakatPayableValue)
        tvZakat.text = "RM %.2f".format(totalZakat)

        Toast.makeText(this, "Zakat calculated successfully!", Toast.LENGTH_SHORT).show()
    }

    private fun resetForm() {
        etWeight.text.clear()
        etPrice.text.clear()
        spinnerType.setSelection(0)

        tvTotalValue.text = "RM 0.00"
        tvPayableValue.text = "RM 0.00"
        tvZakat.text = "RM 0.00"

        Toast.makeText(this, "Form reset successfully!", Toast.LENGTH_SHORT).show()
    }
}