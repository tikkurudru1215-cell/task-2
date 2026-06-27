package com.example.uiuxapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.uiuxapp.databinding.ActivityProfileBinding

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Profile"

        // Set sample profile data
        binding.tvName.text = "John Doe"
        binding.tvEmail.text = "john@example.com"
        binding.tvPhone.text = "+1 234 567 8900"
        binding.tvBio.text = "Android Developer | UI/UX Enthusiast"

        binding.btnEdit.setOnClickListener {
            android.widget.Toast.makeText(this, "Edit Profile Feature", android.widget.Toast.LENGTH_SHORT).show()
        }

        binding.btnLogout.setOnClickListener {
            android.widget.Toast.makeText(this, "Logged Out Successfully", android.widget.Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}
