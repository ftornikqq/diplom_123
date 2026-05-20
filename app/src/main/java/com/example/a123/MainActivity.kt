package com.example.a123

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etName = findViewById<EditText>(R.id.etFullName)
        val etPosition = findViewById<EditText>(R.id.etPosition)
        val etNs = findViewById<EditText>(R.id.etNs)
        val etDate = findViewById<EditText>(R.id.etDate)
        val btnStart = findViewById<Button>(R.id.btnStartSurvey)

        btnStart.setOnClickListener {
            val name = etName.text.toString().trim()
            val position = etPosition.text.toString().trim()
            val ns = etNs.text.toString().trim()
            val date = etDate.text.toString().trim()

            if (name.isEmpty() || position.isEmpty() || ns.isEmpty() || date.isEmpty()) {
                Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val participant = Participant(name, position, ns, date)
            val intent = Intent(this, QuestionActivity::class.java)
            intent.putExtra("participant", participant)
            startActivity(intent)
        }
    }
}