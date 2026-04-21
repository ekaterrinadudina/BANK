package com.example.bank.display4

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.bank.databinding.FragmentSecondDisplay4Binding

class SecondFragmentDisplay4 : Fragment() {
    private lateinit var binding: FragmentSecondDisplay4Binding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSecondDisplay4Binding.inflate(inflater, container, false)
        return binding.root    }
}