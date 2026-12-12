package com.example.tabs

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.tabs.databinding.FragmentDiceBinding
import kotlin.random.Random

class DiceFragment : Fragment(R.layout.fragment_dice) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val binding = FragmentDiceBinding.bind(view)
        binding.btnRoll.setOnClickListener {
            val value = Random.nextInt(1, 7)
            binding.tvResult.text = "Выпало: $value"
        }
    }
}