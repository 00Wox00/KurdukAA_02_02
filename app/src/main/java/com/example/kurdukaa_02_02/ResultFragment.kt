package com.example.kurdukaa_02_02

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager

class ResultFragment : Fragment(R.layout.fragment_result) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvInput = view.findViewById<TextView>(R.id.tvInput)
        val etResultFinal = view.findViewById<EditText>(R.id.etResultFinal)
        val btnRegister = view.findViewById<Button>(R.id.btnRegister)

        tvInput.text = arguments?.getString("input")
        etResultFinal.setText(arguments?.getString("result"))

        btnRegister.setOnClickListener {
            // возврат на первый экран
            parentFragmentManager.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE)
        }
    }
}
