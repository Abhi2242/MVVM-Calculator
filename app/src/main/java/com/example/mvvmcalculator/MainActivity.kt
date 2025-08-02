package com.example.mvvmcalculator

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.mvvmcalculator.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: CalculatorViewModel by viewModels()
    private var myInputString = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel.result.observe(this) { result ->

            val resultDouble = result.toString().toDoubleOrNull()

            val newResult = if (resultDouble != null && resultDouble % 1.0 == 0.0) {
                resultDouble.toInt().toString()
            } else {
                result
            }

            myInputString = newResult
            binding.txtInput.text = myInputString
            binding.txtResult.text = "Result: $newResult"
        }

        // Digit buttons
        val digitButtons = listOf(
            binding.btn0, binding.btn1, binding.btn2, binding.btn3, binding.btn4,
            binding.btn5, binding.btn6, binding.btn7, binding.btn8, binding.btn9
        )

        digitButtons.forEachIndexed { index, button ->
            button.setOnClickListener {
                myInputString += index.toString()
                binding.txtInput.text = myInputString
            }
        }

        binding.btnBackspace.setOnClickListener {
            if (!myInputString.isNullOrBlank()){
                myInputString = myInputString.dropLast(1)
                binding.txtInput.text = myInputString
            }
        }

        binding.btnClearAll.setOnClickListener {
            myInputString = ""
            binding.txtInput.text = ""
            viewModel.clearResult()
        }

        binding.btnCE.setOnClickListener {
            val operatorRegex = Regex("([+\\-x÷])")
            val match = operatorRegex.find(myInputString)

            if (match != null) {
                val operator = match.value
                val parts = myInputString.split(operator)

                if (parts.size == 2) {
                    val num1 = parts[0]
                    val num2 = parts[1]
                    myInputString = "$num1" + "$operator"
                    binding.txtInput.text = myInputString

                } else {
                    Toast.makeText(this,"Invalid format",Toast.LENGTH_LONG).show()
                }
            } else {
                Toast.makeText(this,"Operator not found",Toast.LENGTH_LONG).show()
            }
        }

        binding.btnDot.setOnClickListener {
            myInputString = "$myInputString."
            binding.txtInput.text = myInputString
        }

        binding.btnAdd.setOnClickListener {
            addOperator("+")
            binding.txtInput.text = myInputString
        }

        binding.btnSubtract.setOnClickListener {
            addOperator("-")
            binding.txtInput.text = myInputString
        }

        binding.btnMultiply.setOnClickListener {
            addOperator("x")
            binding.txtInput.text = myInputString
        }

        binding.btnDivide.setOnClickListener {
            addOperator("÷")
            binding.txtInput.text = myInputString
        }

        binding.btnEqual.setOnClickListener {
            Log.v("Test", "Test1")
            val operatorRegex = Regex("([+\\-x÷])")
            val match = operatorRegex.find(myInputString)

            if (match != null) {
                val operator = match.value
                val parts = myInputString.split(operator)
                Log.v("Test", operator)

                if (parts.size == 2) {
                    val num1 = parts[0].toDoubleOrNull()
                    val num2 = parts[1].toDoubleOrNull()
                    Log.v("Test", "$num1\n$num2")

                    if (num1 != null || num2 != null) {
                        viewModel.calculate(myInputString)
                    }
                } else {
                    Toast.makeText(this,"Invalid format",Toast.LENGTH_LONG).show()
                }
            } else {
                Toast.makeText(this,"Operator not found",Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun addOperator(operator: String) {
        if (myInputString.isNotEmpty()) {
            // Only add if last character isn't already an operator
            if (!myInputString.last().toString().matches(Regex("[+\\-x÷]"))) {
                myInputString += operator
                binding.txtInput.text = myInputString
            }
            else {
                myInputString = myInputString.dropLast(1) + operator
                binding.txtInput.text = myInputString

            }
        }
    }
}