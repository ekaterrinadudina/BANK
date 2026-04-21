package com.example.bank.display5

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.bank.databinding.FragmentSecondDisplay5Binding

class SecondFragmentDisplay5 : Fragment() {
    private lateinit var binding: FragmentSecondDisplay5Binding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSecondDisplay5Binding.inflate(inflater, container, false)
        return binding.root    }
}