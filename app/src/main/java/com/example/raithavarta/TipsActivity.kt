package com.example.raithavarta

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import androidx.viewpager2.widget.ViewPager2
import kotlinx.coroutines.launch

class TipsActivity : AppCompatActivity() {

    private var isKannada = false
    private lateinit var cropName: String
    private lateinit var viewPager: ViewPager2
    private lateinit var repository: TipRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tips)

        cropName = intent.getStringExtra("crop") ?: ""

        val txtCropTitle = findViewById<TextView>(R.id.txtCropTitle)
        val btnLanguage = findViewById<Button>(R.id.btnLanguage)
        viewPager = findViewById(R.id.viewPagerTips)

        txtCropTitle.text = "$cropName Tips"

        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "tips_db"
        ).build()

        repository = TipRepository(db.tipDao())

        lifecycleScope.launch {
            repository.insertDefaultTips()
            loadTips()
        }

        btnLanguage.setOnClickListener {
            isKannada = !isKannada
            lifecycleScope.launch { loadTips() }
        }
    }

    private suspend fun loadTips() {

        val dbTips = repository.getTips(cropName)

        val tips = dbTips.map {
            Tip(
                it.emoji,
                if (isKannada) it.kannada else it.english
            )
        }

        runOnUiThread {
            viewPager.adapter = TipAdapter(tips)
        }
    }
}