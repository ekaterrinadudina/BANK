package com.example.bank.display5

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.bank.databinding.FragmentThirdDisplay5Binding
import android.widget.Switch
import com.example.bank.R
import androidx.appcompat.app.AppCompatDelegate


class ThirdFragmentDisplay5 : Fragment() {
    private lateinit var binding: FragmentThirdDisplay5Binding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentThirdDisplay5Binding.inflate(inflater, container, false)
        return binding.root    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val switchTheme = view.findViewById<Switch>(R.id.switch_dark_theme)
        val switchText = view.findViewById<TextView>(R.id.label_dark_theme)

        // Устанавливаем начальный текст
        if (AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES) {
            switchText.text = "☀️ Включить светлую тему"
            switchTheme.isChecked = true
        } else {
            switchText.text = "🌙 Включить тёмную тему"
            switchTheme.isChecked = false
        }

        switchTheme.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                switchText.text = "☀️ Включить светлую тему"
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                switchText.text = "🌙 Включить тёмную тему"
            }
        }
    }
    }
