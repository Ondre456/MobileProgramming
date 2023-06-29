package com.example.mobileprogramming

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.mobileprogramming.databinding.ActivityMenuBinding
import kotlin.system.exitProcess

class MenuActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMenuBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMenuBinding.inflate(layoutInflater)
            .apply {
                exitButton.setOnClickListener {
                    exitProcess(-1)
                }
                calculatorButton.setOnClickListener {
                    startMainActivity()
                }
                graphButton.setOnClickListener {
                    startCanvasActivity()
                }
            }
        setContentView(binding.root)
    }

    private fun startMainActivity(){
        Intent(this, MainActivity::class.java).also {
            startActivity(it)
        }
    }

    private fun startCanvasActivity(){
        Intent(this, GraphActivity::class.java).also {
            startActivity(it)
        }
    }
}
