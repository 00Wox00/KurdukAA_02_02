package com.example.kurdukaa_02_02

import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import java.math.BigDecimal
import java.math.RoundingMode

class ConvertFragment : Fragment(R.layout.fragment_convert) {

    private val units = arrayOf(
        "Байт",
        "Килобайт",
        "Мегабайт",
        "Гигабайт"
    )

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etValue = view.findViewById<EditText>(R.id.etValue)
        val etResult = view.findViewById<EditText>(R.id.etResult)
        val spFrom = view.findViewById<Spinner>(R.id.spFrom)
        val spTo = view.findViewById<Spinner>(R.id.spTo)
        val btnCalc = view.findViewById<Button>(R.id.btnCalc)

        // Адаптер с чёрным текстом на белом фоне
        val adapter = object : ArrayAdapter<String>(
            requireContext(),
            0,
            units
        ) {

            private fun createText(position: Int): TextView {
                val height = (48 * resources.displayMetrics.density).toInt()

                return TextView(requireContext()).apply {
                    text = units[position]
                    setTextColor(Color.BLACK)
                    textSize = 16f
                    gravity = Gravity.CENTER_VERTICAL
                    setPadding(12, 0, 12, 0)
                    setBackgroundColor(Color.WHITE)
                    layoutParams = ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        height
                    )
                }
            }

            override fun getView(
                position: Int,
                convertView: View?,
                parent: ViewGroup
            ): View {
                return createText(position)
            }

            override fun getDropDownView(
                position: Int,
                convertView: View?,
                parent: ViewGroup
            ): View {
                return createText(position)
            }
        }

        spFrom.adapter = adapter
        spTo.adapter = adapter
        spTo.setSelection(1)

        btnCalc.setOnClickListener {
            val text = etValue.text.toString()

            if (text.isEmpty()) {
                Toast.makeText(
                    requireContext(),
                    "Введите число",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val value = text.toDouble()
            val from = spFrom.selectedItemPosition
            val to = spTo.selectedItemPosition

            // Переводим значение в байты
            val bytes = value * getFactor(from)
            val result = bytes / getFactor(to)

            val resultText = BigDecimal(result)
                .setScale(6, RoundingMode.HALF_UP)
                .stripTrailingZeros()
                .toPlainString()

            etResult.setText(resultText + " " + units[to])

            // Передаём данные на страницу результата
            val bundle = Bundle()
            bundle.putString("input", text + " " + units[from])
            bundle.putString("result", resultText + " " + units[to])

            val fragment = ResultFragment()
            fragment.arguments = bundle

            parentFragmentManager.beginTransaction()
                .replace(R.id.container, fragment)
                .addToBackStack(null)
                .commit()
        }
    }

    private fun getFactor(position: Int): Double {
        if (position == 0) return 1.0
        if (position == 1) return 1024.0
        if (position == 2) return 1024.0 * 1024.0

        return 1024.0 * 1024.0 * 1024.0
    }
}