package com.example.raithavarta

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnAI).setOnClickListener {
            startActivity(Intent(this, AiActivity::class.java))
        }

        findViewById<Button>(R.id.btnRice).setOnClickListener {
            openTips("Rice")
        }

        findViewById<Button>(R.id.btnTomato).setOnClickListener {
            openTips("Tomato")
        }

        findViewById<Button>(R.id.btnCoconut).setOnClickListener {
            openTips("Coconut")
        }

        findViewById<Button>(R.id.btnAreca).setOnClickListener {
            openTips("Areca")
        }
        findViewById<Button>(R.id.btnAI)
    }

    private fun openTips(crop: String) {
        val intent = Intent(this, TipsActivity::class.java)
        intent.putExtra("crop", crop)
        startActivity(intent)
    }
}