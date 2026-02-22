package com.example.mycontador

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private var counter = 0
    private lateinit var tvCounter: TextView
    private lateinit var btnIncrease: Button
    private lateinit var btnDecrease: Button
    private lateinit var btnReset: Button
    private lateinit var etIncrementValue: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvCounter = findViewById(R.id.tvCounter)
        btnIncrease = findViewById(R.id.btnIncrease)
        btnDecrease = findViewById(R.id.btnDecrease)
        btnReset = findViewById(R.id.btnReset)
        etIncrementValue = findViewById(R.id.etIncrementValue)

        btnIncrease.setOnClickListener {
            val incrementValue = getIncrementValue()
            counter += incrementValue
            updateCounter()
        }

        btnDecrease.setOnClickListener {
            val incrementValue = getIncrementValue()
            counter -= incrementValue
            updateCounter()
        }

        btnReset.setOnClickListener {
            showResetConfirmationDialog()
        }

        updateCounter()
    }

    private fun updateCounter() {
        tvCounter.text = counter.toString()
    }

    private fun getIncrementValue(): Int {
        val value = etIncrementValue.text.toString().trim()
        return if (value.isNotEmpty()) {
            value.toIntOrNull() ?: 1
        } else {
            1
        }
    }

    private fun showResetConfirmationDialog() {
        AlertDialog.Builder(this)
            .setTitle(getString(R.string.reset_confirmation_title))
            .setMessage(getString(R.string.reset_confirmation_message))
            .setPositiveButton(getString(R.string.reset_confirmation_yes)) { _, _ ->
                counter = 0
                updateCounter()
            }
            .setNegativeButton(getString(R.string.reset_confirmation_no), null)
            .show()
    }
}