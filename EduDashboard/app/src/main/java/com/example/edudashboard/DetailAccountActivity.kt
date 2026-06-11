package com.example.edudashboard

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.edudashboard.databinding.ActivityDetailAccountBinding

class DetailAccountActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailAccountBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailAccountBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        val name = intent.getStringExtra("EXTRA_NAME") ?: ""
        val nim = intent.getStringExtra("EXTRA_NIM") ?: ""
        val ipk = intent.getDoubleExtra("EXTRA_IPK", 0.0)

        // Using String Formatting from Android resources
        binding.tvSummaryName.text = getString(R.string.display_name, name)
        binding.tvSummaryNIM.text = getString(R.string.display_nim, nim)
        binding.tvSummaryIPK.text = getString(R.string.display_ipk, ipk)
    }
}
