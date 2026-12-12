package com.example.survey

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doAfterTextChanged
import com.example.survey.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etName = binding.etName
        val rgAge = binding.rgAge
        val cbSport = binding.cbSport
        val cbMusic = binding.cbMusic
        val cbGames = binding.cbGames
        val cbBooks = binding.cbBooks
        val spCity = binding.spCity
        val swSubscribe = binding.swSubscribe
        val tvSummary = binding.tvSummary

        etName.doAfterTextChanged { text ->
            if (text.toString().isNotEmpty()) {
                tvSummary.text = ""
            }
        }

        swSubscribe.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                Toast.makeText(this, R.string.thanks_subscribe, Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnSend.setOnClickListener {
            val name = etName.text.toString()

            if (name.isEmpty()) {
                tvSummary.text = getString(R.string.error_empty_name)
                return@setOnClickListener
            }

            val age = when (rgAge.checkedRadioButtonId) {
                R.id.rbUnder18 -> "до 18"
                R.id.rb18to25 -> "18–25"
                else -> "старше 25"
            }

            var interests = ""
            if (cbSport.isChecked) interests += "спорт "
            if (cbMusic.isChecked) interests += "музыка "
            if (cbGames.isChecked) interests += "игры "
            if (cbBooks.isChecked) interests += "книги "
            if (interests.isEmpty()) interests = "не выбраны"

            val city = spCity.selectedItem.toString()
            val subscribe = if (swSubscribe.isChecked) "да" else "нет"

            tvSummary.text = "Имя: $name\n" +
                    "Возраст: $age\n" +
                    "Интересы: $interests\n" +
                    "Город: $city\n" +
                    "Подписка: $subscribe"
        }
    }
}