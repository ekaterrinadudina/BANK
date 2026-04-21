package com.example.bank.display2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.bank.databinding.FragmentSecondDisplay1Binding
import com.example.bank.databinding.FragmentSecondDisplay2Binding

class SecondFragmentDisplay2 : Fragment() {
    private lateinit var binding: FragmentSecondDisplay2Binding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSecondDisplay2Binding.inflate(inflater, container, false)
        return binding.root    }
}