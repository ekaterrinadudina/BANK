package com.example.bank.display5

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import com.example.bank.R
import com.example.bank.databinding.FragmentDisplay5Binding


class Display5 : Fragment() {
    private lateinit var binding: FragmentDisplay5Binding
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding= FragmentDisplay5Binding.inflate(inflater, container, false)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        //Сразу загружаем первый фрагмент после запуска
        showInnerFragment(FirstFragmentDisplay5())

        //Ищем кнопки по айди
        val btnFirst = view.findViewById<Button>(R.id.inner_btn_first)
        val btnSecond = view.findViewById<Button>(R.id.inner_btn_second)
        val btnThird = view.findViewById<Button>(R.id.inner_btn_third)

        //Назначаем обработчики
        btnFirst.setOnClickListener { showInnerFragment(FirstFragmentDisplay5()) }
        btnSecond.setOnClickListener { showInnerFragment(SecondFragmentDisplay5()) }
        btnThird.setOnClickListener { showInnerFragment(ThirdFragmentDisplay5()) }
    }

    //Функция для смены фрагмента
    private fun showInnerFragment(fragment: Fragment) {
        val fragmentManager = childFragmentManager
        val transaction = fragmentManager.beginTransaction()
        transaction.replace(R.id.inner_fragment_container, fragment)
        transaction.commit()
    }
}