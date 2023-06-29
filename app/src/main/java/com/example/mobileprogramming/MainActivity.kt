package com.example.mobileprogramming

import android.annotation.SuppressLint
import android.content.Intent
import android.content.res.Resources
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.mobileprogramming.databinding.ActivityMainBinding
import kotlin.system.exitProcess

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val width = Resources.getSystem().displayMetrics.widthPixels
        val height = Resources.getSystem().displayMetrics.heightPixels
        if (((height  >= 1920) and (width >= 1080) || height >= 1080) and (width >= 1920)) {
            android.os.Process.killProcess(android.os.Process.myPid())
            exitProcess(-1)
        }
        binding = ActivityMainBinding.inflate(layoutInflater)
            .apply {
                exitButton.setOnClickListener {
                    startMenuActivity()
                }
                divideButton.setOnClickListener {
                    result.text = (numberA.text.toString().toDouble() / numberB.text.toString().toDouble()).toString()
                }
                multiplyButton.setOnClickListener {
                    result.text = (numberA.text.toString().toDouble() * numberB.text.toString().toDouble()).toString()
                }
                minusButton.setOnClickListener {
                    result.text = (numberA.text.toString().toDouble() - numberB.text.toString().toDouble()).toString()
                }
                plusButton.setOnClickListener {
                    result.text = (numberA.text.toString().toDouble() + numberB.text.toString().toDouble()).toString()
                }
            }
        setContentView(binding.root)
    }

    private fun startMenuActivity(){
        Intent(this, MenuActivity::class.java).also {
            startActivity(it)
        }
    }
}
