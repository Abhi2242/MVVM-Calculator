package com.example.mvvmcalculator

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CalculatorViewModel : ViewModel() {

    private val _result = MutableLiveData<String>()
    val result: LiveData<String> get() = _result

    fun calculate(expression: String) {
        val operatorRegex = Regex("([+\\-x÷])")
        val match = operatorRegex.find(expression)

        if (match != null) {
            val operator = match.value
            val parts = expression.split(operator)
            Log.v("Test1", "$operator")

            if (parts.size == 2) {
                val num1 = parts[0].toDoubleOrNull()
                val num2 = parts[1].toDoubleOrNull()

                if (num1 == null || num2 == null) {
                    _result.value = "Invalid input"
                    return
                }

                _result.value = when (operator) {
                    "+" -> (num1 + num2).toString()
                    "-" -> (num1 - num2).toString()
                    "x" -> (num1 * num2).toString()
                    "÷" -> if (num2 != 0.0) (num1 / num2).toString() else "Cannot divide by zero"
                    else -> "Unknown operation"
                }

                Log.v("Test1", _result.value.toString())
            } else {
                _result.value = "Invalid format"
            }
        } else {
            _result.value = "Operator not found"
        }
    }

    fun clearResult() {
        _result.value = ""
    }
}