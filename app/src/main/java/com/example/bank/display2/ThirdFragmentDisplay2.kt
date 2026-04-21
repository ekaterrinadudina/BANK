package com.example.bank.display2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.bank.databinding.FragmentThirdDisplay2Binding

class ThirdFragmentDisplay2 : Fragment() {
    private lateinit var binding: FragmentThirdDisplay2Binding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentThirdDisplay2Binding.inflate(inflater, container, false)
        return binding.root    }
}