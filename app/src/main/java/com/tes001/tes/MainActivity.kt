package com.tes001.tes

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.tes001.tes.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {
    private lateinit var editTextUsername: EditText
    private lateinit var editTextPassword: EditText

    private lateinit var confirmpass: EditText
    private lateinit var fullname: EditText
    private lateinit var buttonLogin: Button
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        editTextUsername = findViewById<EditText>(R.id.EditUsername)
        editTextPassword = findViewById<EditText>(R.id.EditPassword)
        confirmpass = findViewById<EditText>(R.id.confirmPassword)
        fullname = findViewById<EditText>(R.id.fullname)
        buttonLogin = findViewById<Button>(R.id.buttonlogin)

        binding.buttonlogin.setOnClickListener {

            val username = binding.EditUsername.text.toString()
            val password = binding.EditPassword.text.toString()
            val conpassword = binding.confirmPassword.text.toString()
            val fullname = binding.fullname.text.toString()

            // CEK KOSONG
            if(username.isEmpty()){
                binding.EditUsername.error = "Username wajib diisi"
            }

            else if(password.isEmpty()){
                binding.EditPassword.error = "Password wajib diisi"
            }
            else if(conpassword.isEmpty()){
                binding.confirmPassword.error = "wajib Konfirmasi"
            }
            else if(fullname.isEmpty()){
                binding.fullname.error = "wajib diisi"
            }
            else if(password != conpassword){
                binding.confirmPassword.error = "Password tidak sama"

//                this.finish()
            }

            else{
                Toast.makeText(this,
                    "Login berhasil",
                    Toast.LENGTH_SHORT).show()
                val intent = Intent(this, LoginAcitivity::class.java)
                intent.putExtra("username", username)
                intent.putExtra("password", password)
                intent.putExtra("fullname", fullname)
                startActivity(intent).apply {

                }
            }

        }
    }
}