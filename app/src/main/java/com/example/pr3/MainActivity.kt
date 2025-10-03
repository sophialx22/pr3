package com.example.pr3
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.pr3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
    fun showManualFragment(fragment: androidx.fragment.app.Fragment) {
        binding.navHostFragment.visibility = android.view.View.GONE
        binding.manualContainer.visibility = android.view.View.VISIBLE
        supportFragmentManager.beginTransaction()
            .replace(R.id.manual_container, fragment)
            .addToBackStack(null)
            .commit()
    }
    fun hideManualFragment() {
        binding.manualContainer.visibility = android.view.View.GONE
        binding.navHostFragment.visibility = android.view.View.VISIBLE
    }
}