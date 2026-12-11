package com.appai.qazaqtrip

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.appai.qazaqtrip.databinding.ActivityAboutBinding

class AboutActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAboutBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        binding = ActivityAboutBinding.inflate(layoutInflater)

        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(
            binding.root
        ) { view, insets ->

            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            view.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }

        showAppVersion()

        binding.btnBack.setOnClickListener {
            finish()
        }
    }

    @Suppress("DEPRECATION")
    private fun showAppVersion() {

        val packageInfo = packageManager.getPackageInfo(
            packageName,
            0
        )

        val versionName = packageInfo.versionName ?: "1.0"

        binding.appVersion.text = "Нұсқа $versionName"
    }
}