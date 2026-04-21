package com.example.bank.display3

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import com.example.bank.R
import com.example.bank.databinding.FragmentDisplay3Binding


class Display3 : Fragment() {
    private lateinit var binding: FragmentDisplay3Binding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding= FragmentDisplay3Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        //Сразу загружаем первый фрагмент после запуска
        showInnerFragment(FirstFragmentDisplay3())

        //Ищем кнопки по айди
        val btnFirst = view.findViewById<Button>(R.id.inner_btn_first)
        val btnSecond = view.findViewById<Button>(R.id.inner_btn_second)
        val btnThird = view.findViewById<Button>(R.id.inner_btn_third)

        //Назначаем обработчики
        btnFirst.setOnClickListener { showInnerFragment(FirstFragmentDisplay3()) }
        btnSecond.setOnClickListener { showInnerFragment(SecondFragmentDisplay3()) }
        btnThird.setOnClickListener { showInnerFragment(ThirdFragmentDisplay3()) }
    }

    //Функция для смены фрагмента
    private fun showInnerFragment(fragment: Fragment) {
        val fragmentManager = childFragmentManager
        val transaction = fragmentManager.beginTransaction()
        transaction.replace(R.id.inner_fragment_container, fragment)
        transaction.commit()
    }
}