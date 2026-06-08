package com.example.imc

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editTextAmount = findViewById<EditText>(R.id.editTextAmount)
        val btnCompute = findViewById<Button>(R.id.btnCompute)
        val textViewResult = findViewById<TextView>(R.id.textViewResult)
        val listViewResults = findViewById<ListView>(R.id.listViewResults)

        val data = mutableListOf<String>()

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            data
        )

        listViewResults.adapter = adapter

        btnCompute.setOnClickListener {

            val amountText = editTextAmount.text.toString()

            if (amountText.isNotEmpty()) {

                val amount = amountText.toDouble()
                val result = amount * 11

                textViewResult.text = result.toString()

                data.add("$amount => $result")
                adapter.notifyDataSetChanged()

                editTextAmount.setText("")
            }
        }
    }
}