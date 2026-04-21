package com.example.bank.display4

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.bank.databinding.FragmentThirdDisplay4Binding

class ThirdFragmentDisplay4 : Fragment() {
    private lateinit var binding: FragmentThirdDisplay4Binding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentThirdDisplay4Binding.inflate(inflater, container, false)
        return binding.root    }
}