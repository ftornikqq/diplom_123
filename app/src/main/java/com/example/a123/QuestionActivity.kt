package com.example.a123

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class QuestionActivity : AppCompatActivity() {

    private val questions = listOf(
        "Какие задачи были самыми сложными на этой неделе?",
        "Что помогло бы улучшить вашу работу?",
        "Ваши пожелания и комментарии"
    )

    private lateinit var participant: Participant
    private val answers = mutableListOf<Answer>()
    private var currentIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_question)

        participant = intent.getSerializableExtra("participant") as? Participant
            ?: throw IllegalStateException("Не передан участник")

        showCurrentQuestion()
    }

    private fun showCurrentQuestion() {
        val tvNumber = findViewById<TextView>(R.id.tvQuestionNumber)
        val tvText = findViewById<TextView>(R.id.tvQuestionText)
        val etAnswer = findViewById<EditText>(R.id.etAnswer)
        val btnNext = findViewById<Button>(R.id.btnNext)

        etAnswer.text.clear()

        tvNumber.text = "Вопрос ${currentIndex + 1} из ${questions.size}"
        tvText.text = questions[currentIndex]

        if (currentIndex == questions.size - 1) {
            btnNext.text = "Завершить опрос"
        } else {
            btnNext.text = "Далее"
        }

        btnNext.setOnClickListener {
            val answerText = etAnswer.text.toString().trim()
            if (answerText.isEmpty()) {
                Toast.makeText(this, "Введите ответ", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            answers.add(
                Answer(
                    questionNumber = currentIndex + 1,
                    questionText = questions[currentIndex],
                    answer = answerText
                )
            )

            if (currentIndex < questions.size - 1) {
                currentIndex++
                showCurrentQuestion()
            } else {
                finishSurvey()
            }
        }
    }

    private fun finishSurvey() {
        val sb = StringBuilder()
        sb.appendLine("ФИО: ${participant.fullName}")
        sb.appendLine("Должность: ${participant.position}")
        sb.appendLine("Название НС: ${participant.nsName}")
        sb.appendLine("Дата: ${participant.date}")
        sb.appendLine("--- Ответы ---")
        for (a in answers) {
            sb.appendLine("${a.questionNumber}. ${a.questionText}")
            sb.appendLine("   Ответ: ${a.answer}")
        }

        val resultText = sb.toString()
        Toast.makeText(this, "Опрос завершён!\n$resultText", Toast.LENGTH_LONG).show()
        finish()
    }
}