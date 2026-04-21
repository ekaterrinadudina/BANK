package com.example.bank
import androidx.appcompat.app.AppCompatDelegate

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.bank.display1.Display1
import com.example.bank.display2.Display2
import com.example.bank.display3.Display3
import com.example.bank.display4.Display4
import com.example.bank.display5.Display5

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        //Показываем Display1 по умолчанию
        showFragment(Display1())
        //Находим кнопки по айди
        val btn1 = findViewById<Button>(R.id.btn_display1)
        val btn2 = findViewById<Button>(R.id.btn_display2)
        val btn3 = findViewById<Button>(R.id.btn_display3)
        val btn4 = findViewById<Button>(R.id.btn_display4)
        val btn5 = findViewById<Button>(R.id.btn_display5)
        //Назначаем обработчики
        btn1.setOnClickListener { showFragment(Display1()) }
        btn2.setOnClickListener { showFragment(Display2()) }
        btn3.setOnClickListener { showFragment(Display3()) }
        btn4.setOnClickListener { showFragment(Display4()) }
        btn5.setOnClickListener { showFragment(Display5()) }
    }

    private fun showFragment(fragment: Fragment) {
        val fragmentManager = supportFragmentManager
        val transaction = fragmentManager.beginTransaction()
        transaction.replace(R.id.fragment_container, fragment)
        transaction.commit()
    }
}