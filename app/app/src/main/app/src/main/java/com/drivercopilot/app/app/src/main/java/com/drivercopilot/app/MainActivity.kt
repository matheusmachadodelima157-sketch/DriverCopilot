package com.drivercopilot.app

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 64, 48, 48)
            setBackgroundColor(Color.parseColor("#121212"))
        }

        val fareInput = EditText(this).apply {
            hint = "Valor da corrida (R$, ex: 18.50)"
            setTextColor(Color.WHITE)
            setHintTextColor(Color.LTGRAY)
            inputType = android.text.InputType.TYPE_CLASS_NUMBER or android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL
        }

        val kmInput = EditText(this).apply {
            hint = "KM total da corrida (ex: 8.2)"
            setTextColor(Color.WHITE)
            setHintTextColor(Color.LTGRAY)
            inputType = android.text.InputType.TYPE_CLASS_NUMBER or android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL
        }

        val costKmInput = EditText(this).apply {
            hint = "Seu custo por KM (R$, ex: 0.95)"
            setText("0.95")
            setTextColor(Color.WHITE)
            setHintTextColor(Color.LTGRAY)
            inputType = android.text.InputType.TYPE_CLASS_NUMBER or android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL
        }

        val resultView = TextView(this).apply {
            text = "Driver Copilot — Digite valor e KM e toque em Avaliar"
            textSize = 18f
            setTextColor(Color.WHITE)
            setPadding(0, 32, 0, 32)
        }

        val evaluateBtn = Button(this).apply {
            text = "Avaliar Corrida"
            setOnClickListener {
                val fare = fareInput.text.toString().replace(",", ".").toDoubleOrNull() ?: 0.0
                val km = kmInput.text.toString().replace(",", ".").toDoubleOrNull() ?: 0.0
                val costPerKm = costKmInput.text.toString().replace(",", ".").toDoubleOrNull() ?: 0.95

                val res = RideCalculator.evaluateRide(fare, km, costPerKm)
                val split = RideCalculator.splitDailyNet(res.netProfit)

                val bgColor = when (res.status) {
                    "ACEITA" -> "#1B5E20"
                    "ANALISAR" -> "#827717"
                    else -> "#7F0000"
                }
                root.setBackgroundColor(Color.parseColor(bgColor))

                resultView.text = String.format(
                    Locale("pt", "BR"),
                    "%s | Lucro est.: R$ %.2f\nParcela: R$ %.2f | Seg/Manut: R$ %.2f\nCombustível: R$ %.2f | Livre: R$ %.2f",
                    res.status,
                    res.netProfit,
                    split.installment,
                    split.insuranceAndMaint,
                    split.fuelReserve,
                    split.freeProfit
                )
            }
        }

        root.addView(fareInput)
        root.addView(kmInput)
        root.addView(costKmInput)
        root.addView(evaluateBtn)
        root.addView(resultView)

        setContentView(root)
    }
}
