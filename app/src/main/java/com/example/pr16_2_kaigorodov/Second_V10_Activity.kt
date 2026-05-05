package com.example.pr16_2_kaigorodov

import android.app.AlertDialog
import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

private lateinit var tvSavedText: TextView
private lateinit var etInput: EditText
private lateinit var btnSave: Button
private lateinit var btnBack: Button
private lateinit var sharedPref: SharedPreferences

class Second_V10_Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second_v10)


        tvSavedText = findViewById(R.id.tvSavedText)
        etInput = findViewById(R.id.etInput)
        btnSave = findViewById(R.id.btnSave)
        btnBack = findViewById(R.id.btnBack)

        sharedPref = getSharedPreferences("my_prefs", Context.MODE_PRIVATE)

        // Загружаем сохранённый текст
        val savedText = sharedPref.getString("saved_text", "")
        tvSavedText.text = if (savedText.isNullOrEmpty()) "Нет сохранённых данных" else savedText

        btnSave.setOnClickListener {
            val text = etInput.text.toString().trim()
            if (text.isNotEmpty()) {
                // Показываем диалог подтверждения
                AlertDialog.Builder(this)
                    .setTitle("Подтверждение")
                    .setMessage("Сохранить текст: \"$text\"?")
                    .setPositiveButton("Да") { _, _ ->
                        // Сохраняем
                        sharedPref.edit().putString("saved_text", text).apply()
                        tvSavedText.text = text
                        etInput.text.clear()

                        // Показываем сообщение об успехе
                        AlertDialog.Builder(this)
                            .setTitle("Успех")
                            .setMessage("Текст сохранён!")
                            .setPositiveButton("ОК", null)
                            .show()
                    }
                    .setNegativeButton("Нет", null)
                    .show()
            } else {
                // Если текст пустой
                AlertDialog.Builder(this)
                    .setTitle("Ошибка")
                    .setMessage("Введите текст!")
                    .setPositiveButton("ОК", null)
                    .show()
            }
        }

        btnBack.setOnClickListener {
            finish()
        }

    }
}