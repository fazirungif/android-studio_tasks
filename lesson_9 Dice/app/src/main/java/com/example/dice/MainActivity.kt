package com.example.dice

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.random.Random

class MainActivity : AppCompatActivity() {


    private var rollsCount = 0
    private var doublesCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val ivDice1 = findViewById<ImageView>(R.id.ivDice1)
        val ivDice2 = findViewById<ImageView>(R.id.ivDice2)
        val tvResult = findViewById<TextView>(R.id.tvResult)
        val btnRoll = findViewById<Button>(R.id.btnRoll)


        val tvRollsCount = findViewById<TextView>(R.id.tvRollsCount)
        val tvDoublesCount = findViewById<TextView>(R.id.tvDoublesCount)

        btnRoll.setOnClickListener {
            val dice1 = Random.nextInt(1, 7)
            val dice2 = Random.nextInt(1, 7)

            ivDice1.setImageResource(diceImage(dice1))
            ivDice2.setImageResource(diceImage(dice2))

            val sum = dice1 + dice2


            rollsCount++

            if (dice1 == dice2) {
                tvResult.text = "Сумма: $sum\nДубль!"

                doublesCount++
            } else {
                tvResult.text = "Сумма: $sum"
            }

            tvRollsCount.text = "Бросков: $rollsCount"
            tvDoublesCount.text = "Дублей: $doublesCount"
        }


        val tvCoinResult = findViewById<TextView>(R.id.tvCoinResult)
        val btnCoin = findViewById<Button>(R.id.btnCoin)

        btnCoin.setOnClickListener {
            if (Random.nextBoolean()) {
                tvCoinResult.text = getString(R.string.heads)
            } else {
                tvCoinResult.text = getString(R.string.tails)
            }
        }
    }

    private fun diceImage(value: Int): Int {
        return when (value) {
            1 -> R.drawable.dice_1
            2 -> R.drawable.dice_2
            3 -> R.drawable.dice_3
            4 -> R.drawable.dice_4
            5 -> R.drawable.dice_5
            else -> R.drawable.dice_6
        }
    }
}