package com.example.quoteapp

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.quoteapp.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.nextBtn.setOnClickListener {
            getAPI()
        }

        getAPI()

    }

    private fun getAPI() {
        setInProgress(true)
        lifecycleScope.launch {
            try {
                val response = Retrofitinstance.api.getRandomJoke()
                if (response.isSuccessful && response.body() != null) {
                    val quote = response.body()!![0]
                    setUI(quote)
                    setInProgress(false)
                } else {
                    // Handle error
                    setInProgress(false)
                }
            } catch (e: Exception) {
                // Handle exception
                setInProgress(false)
            }
        }
    }

    private fun setUI(quote: Model) {
        binding.quoteTv.text = quote.q
        binding.authorTv.text = quote.a
    }

    private fun setInProgress(inProgress: Boolean) {
        if (inProgress) {
            binding.progressBar.visibility = View.VISIBLE
            binding.nextBtn.visibility = View.GONE
            binding.quoteTv.visibility = View.GONE
            binding.authorTv.visibility = View.GONE
        } else {
            binding.progressBar.visibility = View.GONE
            binding.nextBtn.visibility = View.VISIBLE
            binding.quoteTv.visibility = View.VISIBLE
            binding.authorTv.visibility = View.VISIBLE
        }
    }
}
