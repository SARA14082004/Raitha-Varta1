package com.example.raithavarta

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AiActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ai)

        val question = findViewById<EditText>(R.id.editQuestion)
        val askBtn = findViewById<Button>(R.id.btnAsk)
        val answer = findViewById<TextView>(R.id.txtAnswer)

        askBtn.setOnClickListener {

            val query = question.text.toString().lowercase()

            val response = when {

                "yellow" in query ->
                    "Leaves turning yellow may indicate nitrogen deficiency. Apply organic fertilizer."

                "pest" in query ->
                    "Use neem-based pesticide spray and inspect leaves regularly."

                "water" in query ->
                    "Maintain balanced irrigation. Avoid overwatering."

                "growth" in query ->
                    "Ensure sunlight exposure and nutrient-rich soil."

                else ->
                    "Follow proper farming practices and monitor crop health regularly."
            }

            answer.text = response
        }
    }
}