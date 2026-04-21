package com.example.bank.display4

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.bank.databinding.FragmentFirstDisplay4Binding
class FirstFragmentDisplay4 : Fragment() {
    private lateinit var binding: FragmentFirstDisplay4Binding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentFirstDisplay4Binding.inflate(inflater, container, false)
        return binding.root
    }
}
