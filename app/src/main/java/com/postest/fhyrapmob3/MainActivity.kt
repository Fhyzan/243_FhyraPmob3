package com.postest.fhyrapmob3

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.postest.fhyrapmob3.databinding.ActivityMainBinding;

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // TextWatcher untuk memantau perubahan pada input password
        val passwordWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                validatePasswordsAndToggleSubmit()
            }
            override fun afterTextChanged(s: Editable) {}
        }

        binding.etPassword.addTextChangedListener(passwordWatcher)
        binding.etConfirmPassword.addTextChangedListener(passwordWatcher)

        // Tombol Submit
        binding.btnSubmit.setOnClickListener {
            if (validateAllFields()) {
                navigateToResult()
            }
        }
    }

    private fun validatePasswordsAndToggleSubmit() {
        val password = binding.etPassword.text.toString()
        val confirmPassword = binding.etConfirmPassword.text.toString()
        val isPasswordMatch = password == confirmPassword

        // Logika Tampilan Error
        if (confirmPassword.isNotEmpty() && !isPasswordMatch) {
            // Memunculkan peringatan kalau confirm passwordnya salah.
            binding.tilConfirmPassword.error = "Confirm Password harus sama dengan Password!"
        } else {
            binding.tilConfirmPassword.error = null // Hapus error jika sama atau kosong
        }

        // Logika Menonaktifkan Tombol Submit
        // Tombol non-aktif jika password dan confirm password tidak sama, atau jika ada yang kosong.
        binding.btnSubmit.isEnabled = isPasswordMatch && password.isNotEmpty()
    }

    private fun validateAllFields(): Boolean {
        // Validasi dasar, pastikan tidak ada field yang kosong
        val fields = listOf(
            binding.etFullName to binding.tilFullName,
            binding.etUsername to binding.tilUsername,
            binding.etAge to binding.tilAge,
            binding.etEmail to binding.tilEmail
        )

        var isValid = true

        for ((editText, layout) in fields) {
            if (editText.text.isNullOrEmpty()) {
                layout.error = "Field ini harus diisi"
                isValid = false
            } else {
                layout.error = null
            }
        }

        // Cek ulang validasi password
        if (binding.etPassword.text.isNullOrEmpty() || binding.etConfirmPassword.text.isNullOrEmpty()) {
            Toast.makeText(this, "Password harus diisi.", Toast.LENGTH_SHORT).show()
            isValid = false
        } else if (binding.etPassword.text.toString() != binding.etConfirmPassword.text.toString()) {
            Toast.makeText(this, "Password dan Confirm Password tidak sama!", Toast.LENGTH_SHORT).show()
            isValid = false
        }

        return isValid
    }

    private fun navigateToResult() {
        val fullName = binding.etFullName.text.toString()
        val username = binding.etUsername.text.toString()
        val age = binding.etAge.text.toString()
        val email = binding.etEmail.text.toString()

        val selectedGenderId = binding.rgGender.checkedRadioButtonId
        val gender = findViewById<RadioButton>(selectedGenderId).text.toString()

        // Pindah ke layar berikutnya (ResultActivity) dengan mengirim data (Binding data)
        val intent = Intent(this, ResultActivity::class.java).apply {
            putExtra("EXTRA_FULL_NAME", fullName)
            putExtra("EXTRA_USERNAME", username)
            putExtra("EXTRA_AGE", age)
            putExtra("EXTRA_EMAIL", email)
            putExtra("EXTRA_GENDER", gender)
        }
        startActivity(intent)
    }
}