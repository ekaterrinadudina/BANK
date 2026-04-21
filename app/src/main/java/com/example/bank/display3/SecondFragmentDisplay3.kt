package com.example.bank.display3

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.bank.databinding.FragmentSecondDisplay3Binding

class SecondFragmentDisplay3 : Fragment() {
    private lateinit var binding: FragmentSecondDisplay3Binding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSecondDisplay3Binding.inflate(inflater, container, false)
        return binding.root    }
}