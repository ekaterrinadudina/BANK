package com.example.bank.display5

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.bank.databinding.FragmentFirstDisplay5Binding
class FirstFragmentDisplay5 : Fragment() {
    private lateinit var binding: FragmentFirstDisplay5Binding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentFirstDisplay5Binding.inflate(inflater, container, false)
        return binding.root
    }
}
