package com.example.coroutines

import android.os.Bundle
import android.view.View
import android.view.animation.AlphaAnimation
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity

import com.example.coroutines.databinding.ActivityMainBinding
import com.example.coroutines.ui.theme.CoroutinesTheme

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    private val viewModel: FlamesViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCalculate.setOnClickListener() {
            val name1 = binding.etName1.text.toString()
            val name2 = binding.etName2.text.toString()
            viewModel.calculate(name1, name2)
        }
        binding.btnReset.setOnClickListener {
            viewModel.reset()
            binding.resultCard.visibility = View.GONE
            binding.btnReset.visibility = View.GONE
        }

        viewModel.result.observe(this) { result ->
            if (result != null) {
                binding.resultCard.visibility = View.VISIBLE
                binding.btnReset.visibility = View.VISIBLE
                binding.tvResult.text = result.result
                binding.tvExplanation.text = result.explanation

                fadeIn(binding.resultCard)
            } else {
                binding.resultCard.visibility = View.GONE
                binding.btnReset.visibility = View.GONE

            }

        }
    }

    private fun fadeIn(view: View) {
        val animation = AlphaAnimation(0f, 1f)
        animation.duration = 400
        view.startAnimation(animation)
    }
}