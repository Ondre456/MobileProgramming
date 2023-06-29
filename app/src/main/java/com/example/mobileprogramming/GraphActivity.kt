package com.example.mobileprogramming

import android.app.Activity
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.mobileprogramming.databinding.ActivityGraphBinding

class GraphActivity : AppCompatActivity() {
    private lateinit var binding: ActivityGraphBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val db = DataBase(this)
        binding = ActivityGraphBinding.inflate(layoutInflater).apply {
            exitButton.setOnClickListener {
                startMenuActivity()
            }
            canvasView.setdbhelper(
                db
            )
        }

        setContentView(binding.root)
    }

    private fun startMenuActivity(){
        Intent(this, MenuActivity::class.java).also {
            startActivity(it)
        }
    }
}
