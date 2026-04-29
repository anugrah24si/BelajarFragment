package com.example.belajarfragment

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.belajarfragment.databinding.ActivityBaseBinding
import com.example.belajarfragment.fragment.DuaFragment
import com.example.belajarfragment.fragment.EmpatFragment
import com.example.belajarfragment.fragment.SatuFragment
import com.example.belajarfragment.fragment.TigaFragment

class BaseActivity : AppCompatActivity() {
    private lateinit var binding: ActivityBaseBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityBaseBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Memasang ketiga fragment secara bersamaan di masing-masing container
        replaceFragment(binding.containerSatu.id, SatuFragment())
        replaceFragment(binding.containerDua.id, DuaFragment())
        replaceFragment(binding.containerTiga.id, TigaFragment())
        replaceFragment(binding.containerEmpat.id, EmpatFragment())
        
        // Logic button jika masih diperlukan (saat ini disembunyikan di XML)
        binding.btnFragment.setOnClickListener {
            // Contoh aksi pindah fragment jika dibutuhkan
        }
    }

    private fun replaceFragment(containerId: Int, fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(containerId, fragment)
            .commit()
    }
}