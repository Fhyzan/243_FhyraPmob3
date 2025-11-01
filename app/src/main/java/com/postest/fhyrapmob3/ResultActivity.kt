package com.postest.fhyrapmob3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.postest.fhyrapmob3.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val fullName = intent.getStringExtra("EXTRA_FULL_NAME")
        val username = intent.getStringExtra("EXTRA_USERNAME")
        val age = intent.getStringExtra("EXTRA_AGE")
        val email = intent.getStringExtra("EXTRA_EMAIL")
        val gender = intent.getStringExtra("EXTRA_GENDER")

        binding.tvFullNameResult.text = fullName
        binding.tvUsernameResult.text = username
        binding.tvAgeResult.text = age
        binding.tvEmailResult.text = email
        binding.tvGenderResult.text = gender
    }
}
