package com.example.kurdukaa_02_02

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment

class LoginFragment : Fragment(R.layout.fragment_login) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etLogin = view.findViewById<EditText>(R.id.etLogin)
        val etPassword = view.findViewById<EditText>(R.id.etPassword)
        val btnStart = view.findViewById<Button>(R.id.btnStart)

        val prefs = requireContext().getSharedPreferences("user_data", Context.MODE_PRIVATE)

        btnStart.setOnClickListener {
            val login = etLogin.text.toString()
            val password = etPassword.text.toString()

            if (login.isEmpty() || password.isEmpty()) {
                showDialog("Введите логин и пароль")
                return@setOnClickListener
            }

            val savedLogin = prefs.getString("login", null)
            val savedPassword = prefs.getString("password", null)

            if (savedLogin == null || savedPassword == null) {
                // первый вход - сохраняем
                val editor = prefs.edit()
                editor.putString("login", login)
                editor.putString("password", password)
                editor.apply()
                openConvertScreen()
            } else if (login == savedLogin && password == savedPassword) {
                // повторный вход - проверяем
                openConvertScreen()
            } else {
                showDialog("Неверный логин или пароль")
            }
        }
    }

    private fun showDialog(message: String) {
        AlertDialog.Builder(requireContext())
            .setMessage(message)
            .setPositiveButton("OK", null)
            .show()
    }

    private fun openConvertScreen() {
        parentFragmentManager.beginTransaction()
            .replace(R.id.container, ConvertFragment())
            .addToBackStack(null)
            .commit()
    }
}
