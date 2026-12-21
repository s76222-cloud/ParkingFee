package com.example.parkingfee

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.parkingfee.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("LC_Main", "onCreate")
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        showCount()

        binding.btnCalculate.setOnClickListener {
            onCalculate()
        }
    }

    private fun onCalculate() {
        val plateInput = binding.editPlate.text.toString().trim()
        if (plateInput.isEmpty()) {
            binding.textError.text = "Please enter plate number."
            return
        }

        val hoursStr = binding.editHours.text.toString().trim()
        val hours = hoursStr.toIntOrNull()
        if (hours == null || hours !in 1..24) {
            binding.textError.text = "Hours must be 1 to 24."
            return
        }

        binding.textError.text = ""
        val plate = plateInput.uppercase()
        val isCar = binding.radioCar.isChecked
        val vehicle = if (isCar) "Car" else "Motorcycle"
        val fee = calculateFee(hours, isCar)

        viewModel.count++
        showCount()

        val intent = Intent(this, ResultActivity::class.java).apply {
            putExtra("plate", plate)
            putExtra("vehicle", vehicle)
            putExtra("hours", hours)
            putExtra("fee", fee)
        }
        startActivity(intent)
    }

    private fun showCount() {
        binding.textCount.text = "Calculations today: ${viewModel.count}"
    }

    private fun calculateFee(hours: Int, isCar: Boolean): Double {
        return if (isCar) {
            minOf(hours * 2.0, 10.0)
        } else {
            minOf(hours * 1.0, 5.0)
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("LC_Main", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LC_Main", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LC_Main", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LC_Main", "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LC_Main", "onDestroy")
    }
}
