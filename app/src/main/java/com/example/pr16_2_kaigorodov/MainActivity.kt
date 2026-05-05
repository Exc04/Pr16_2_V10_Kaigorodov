package com.example.pr16_2_kaigorodov

import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var sharedPref: SharedPreferences
    private lateinit var rootLayout: LinearLayout
    private lateinit var tvInfo: TextView
    private lateinit var btnNext: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        sharedPref = getSharedPreferences("my_prefs", Context.MODE_PRIVATE)
        rootLayout = findViewById(R.id.rootLayout)
        tvInfo = findViewById(R.id.tvInfo)
        btnNext = findViewById(R.id.btnNext)

        val launchCount = sharedPref.getInt("launch_count", 0)

        when {
            launchCount == 0 -> {
                // Первый запуск - выбор фона
                showColorDialog()
            }
            launchCount % 2 == 0 -> {
                // Чётный запуск
                rootLayout.setBackgroundColor(Color.GREEN)
                tvInfo.text = "Чётный запуск #$launchCount - Зелёный фон"
            }
            else -> {
                // Нечётный запуск
                rootLayout.setBackgroundColor(Color.RED)
                tvInfo.text = "Нечётный запуск #$launchCount - Красный фон"
            }
        }

        // Увеличиваем счётчик запусков
        sharedPref.edit().putInt("launch_count", launchCount + 1).apply()

        btnNext.setOnClickListener {
            startActivity(Intent(this, Second_V10_Activity::class.java))
        }
    }

    private fun showColorDialog() {
        val colors = arrayOf("Синий", "Оранжевый", "Фиолетовый", "Бирюзовый")

        AlertDialog.Builder(this)
            .setTitle("Выберите цвет фона")
            .setItems(colors) { _, which ->
                when (which) {
                    0 -> rootLayout.setBackgroundColor(Color.BLUE)
                    1 -> rootLayout.setBackgroundColor(Color.rgb(255, 165, 0)) // Оранжевый
                    2 -> rootLayout.setBackgroundColor(Color.rgb(128, 0, 128)) // Фиолетовый
                    3 -> rootLayout.setBackgroundColor(Color.rgb(0, 255, 255)) // Бирюзовый
                }
                tvInfo.text = "Вы выбрали: ${colors[which]}"
            }
            .setCancelable(false)
            .show()





    }
}