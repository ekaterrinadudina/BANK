package com.example.bank.display3

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.bank.databinding.FragmentFirstDisplay3Binding
class FirstFragmentDisplay3 : Fragment() {
    private lateinit var binding: FragmentFirstDisplay3Binding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentFirstDisplay3Binding.inflate(inflater, container, false)
        return binding.root
    }
}
