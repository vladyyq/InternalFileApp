package com.example.internalfile

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.io.FileNotFoundException

class MainActivity : AppCompatActivity() {
    private lateinit var textInput: EditText
    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        textInput = findViewById(R.id.editFileText)
        statusText = findViewById(R.id.textStatus)

        findViewById<Button>(R.id.buttonWrite).setOnClickListener {
            writeFile()
        }

        findViewById<Button>(R.id.buttonRead).setOnClickListener {
            readFile()
        }

        statusText.text = "Внутренняя папка приложения: ${filesDir.absolutePath}"
    }

    private fun writeFile() {
        val text = textInput.text.toString()
        try {
            openFileOutput(FILE_NAME, MODE_PRIVATE).use { output ->
                output.write(text.toByteArray(Charsets.UTF_8))
            }
            statusText.text = "Файл $FILE_NAME успешно записан во внутреннее хранилище."
            Toast.makeText(this, "Файл сохранён", Toast.LENGTH_SHORT).show()
        } catch (exception: Exception) {
            statusText.text = "Ошибка записи: ${exception.localizedMessage}"
        }
    }

    private fun readFile() {
        try {
            val text = openFileInput(FILE_NAME).bufferedReader(Charsets.UTF_8).use { reader ->
                reader.readText()
            }
            textInput.setText(text)
            statusText.text = "Файл $FILE_NAME успешно прочитан."
            Toast.makeText(this, "Файл прочитан", Toast.LENGTH_SHORT).show()
        } catch (exception: FileNotFoundException) {
            statusText.text = "Файл ещё не существует. Сначала запишите данные."
        } catch (exception: Exception) {
            statusText.text = "Ошибка чтения: ${exception.localizedMessage}"
        }
    }

    companion object {
        private const val FILE_NAME = "my_internal_file.txt"
    }
}
