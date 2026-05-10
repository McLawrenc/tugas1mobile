package com.tes001.tes

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.tes001.tes.databinding.ActivityLoginAcitivityBinding
import com.tes001.tes.databinding.ActivityMainBinding

class LoginAcitivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginAcitivityBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLoginAcitivityBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val intent = this.intent
        val username = intent.getStringExtra("username")
        val password = intent.getStringExtra("password")
        val fullname = intent.getStringExtra("fullname")

        binding.buttonlogin.setOnClickListener {
            val loguser = binding.lEditUsername.text.toString()
            val logpass = binding.lEditPassword.text.toString()

            if (loguser.isEmpty()) {
                binding.lEditUsername.error = "wajib diisi"
            } else if (logpass.isEmpty()) {
                binding.lEditPassword.error = "wajib diisi"
            } else if (username == loguser && password == logpass) {
                Toast.makeText(this, "Login berhasil", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, HomeActivity::class.java)
                intent.putExtra("fullname", fullname)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Username atau password salah", Toast.LENGTH_SHORT).show()
            }
        }
    }
}