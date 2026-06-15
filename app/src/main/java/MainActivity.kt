package com.example.convertvalut

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var etAmount: EditText
    private lateinit var spinnerFrom: Spinner
    private lateinit var spinnerTo: Spinner
    private lateinit var etUsdRate: EditText
    private lateinit var etEurRate: EditText
    private lateinit var btnConvert: Button
    private lateinit var tvResult: TextView

    private val currencies = arrayOf("RUB", "USD", "EUR")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etAmount = findViewById(R.id.etAmount)
        spinnerFrom = findViewById(R.id.spinnerFrom)
        spinnerTo = findViewById(R.id.spinnerTo)
        etUsdRate = findViewById(R.id.etUsdRate)
        etEurRate = findViewById(R.id.etEurRate)
        btnConvert = findViewById(R.id.btnConvert)
        tvResult = findViewById(R.id.tvResult)

        setupSpinners()
        setDefaultRates()

        btnConvert.setOnClickListener {
            convertCurrency()
        }
    }

    private fun setupSpinners() {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, currencies)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerFrom.adapter = adapter
        spinnerTo.adapter = adapter
        spinnerFrom.setSelection(1)
        spinnerTo.setSelection(0)
    }

    private fun setDefaultRates() {
        etUsdRate.setText("90.0")
        etEurRate.setText("100.0")
    }

    private fun convertCurrency() {
        val amountStr = etAmount.text.toString()
        val usdRateStr = etUsdRate.text.toString()
        val eurRateStr = etEurRate.text.toString()

        val amount = amountStr.toDoubleOrNull()
        val usdRate = usdRateStr.toDoubleOrNull() ?: 1.0
        val eurRate = eurRateStr.toDoubleOrNull() ?: 1.0

        if (amountStr.isEmpty() || amount == null || amount < 0) {
            tvResult.text = "Ошибка: введите корректное положительное число"
            tvResult.setTextColor(getColor(android.R.color.holo_red_dark))
            return // Прерываем выполнение метода
        }

        val fromCurrency = spinnerFrom.selectedItem.toString()
        val toCurrency = spinnerTo.selectedItem.toString()

        if (fromCurrency == toCurrency) {
            showResult(amount, toCurrency)
            return
        }

        val amountInRub = when (fromCurrency) {
            "USD" -> amount * usdRate
            "EUR" -> amount * eurRate
            else -> amount
        }

        val finalAmount = when (toCurrency) {
            "USD" -> amountInRub / usdRate
            "EUR" -> amountInRub / eurRate
            else -> amountInRub
        }

        showResult(finalAmount, toCurrency)
    }

    private fun showResult(value: Double, currency: String) {
        tvResult.setTextColor(getColor(android.R.color.holo_green_dark))
        // Форматируем до 2 знаков после запятой
        tvResult.text = "Результат: %.2f $currency".format(value)
    }
}