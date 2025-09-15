package com.example.cobaintentapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.cobaintentapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding
    companion object{
        const val EXTRA_NAME = "extra_name"
        const val EXTRA_ADDRESS = "extra_address"
    }




    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        Log.d("MAINACTIVITY", "onCreate dipanggil")

        // handle button
        with(binding){
            btnSecondActivity.setOnClickListener{
                val intentToSecondActivity = Intent(this@MainActivity,
                    SecondActivity::class.java)
                intentToSecondActivity.putExtra(MainActivity.EXTRA_NAME, "larasati ayu gantari")
                intentToSecondActivity.putExtra(MainActivity.EXTRA_ADDRESS, "Jl Sadewa")
                startActivity(intentToSecondActivity)
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("MAINACTIVITY", "onStart dipanggil")
    }

    override fun onResume() {
        super.onResume()
        Log.d("MAINACTIVITY", "onResume dipanggil")
    }

    override fun onStop() {
        super.onStop()
        Log.d("MAINACTIVITY", "onStop dipanggil")

    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("MainActivity", "onDestroy dipanggil")
    }
}