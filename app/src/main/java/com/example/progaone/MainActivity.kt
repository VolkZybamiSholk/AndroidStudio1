package com.example.progaone

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import android.widget.CheckBox

class MainActivity : AppCompatActivity() {
private lateinit var textView: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        textView = findViewById(R.id.textView)
        var imageButton : ImageButton = findViewById(R.id.imageButton)
        var editText: EditText = findViewById(R.id.editTextText)
        var checkBox: CheckBox = findViewById(R.id.checkBox2)
        imageButton.setOnClickListener {
            if (editText.text.isEmpty()){
                textView.text = "Hello, friend!"

            } else {
                textView.text = "Hello, " + editText.text
            }

        }
        // Обработчик изменения состояния чекбокса
        checkBox.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                // Если чекбокс отмечен, меняем изображение
                imageButton.setImageResource(R.drawable.goodemoji) // new_image - ресурс нового изображения
            } else {
                // Если чекбокс снят, возвращаем исходное изображение
                imageButton.setImageResource(R.drawable.bademoji) // default_image - ресурс первоначального изображения
            }
        }
    }

}