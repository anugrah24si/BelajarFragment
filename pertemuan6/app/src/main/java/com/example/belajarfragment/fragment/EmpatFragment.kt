package com.example.belajarfragment.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.bumptech.glide.Glide
import com.example.belajarfragment.R
import com.example.belajarfragment.databinding.FragmentEmpatBinding

class EmpatFragment : Fragment() {
    private var _binding: FragmentEmpatBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEmpatBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Menggunakan Glide untuk memuat gambar secara aman (hemat memori)
        Glide.with(this).load(R.drawable.flower).into(binding.imgFlower1)
        Glide.with(this).load(R.drawable.bridge).into(binding.imgBridge)
        Glide.with(this).load(R.drawable.gunung1).into(binding.imgGunung)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}