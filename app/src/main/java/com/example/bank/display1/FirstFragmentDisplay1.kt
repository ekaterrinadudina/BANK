package com.example.bank.display1

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.bank.databinding.FragmentFirstDisplay1Binding
class FirstFragmentDisplay1 : Fragment() {
    private lateinit var binding: FragmentFirstDisplay1Binding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentFirstDisplay1Binding.inflate(inflater, container, false)
        return binding.root
    }
}
