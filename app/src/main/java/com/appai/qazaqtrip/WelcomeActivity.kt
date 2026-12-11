package com.appai.qazaqtrip

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import com.appai.qazaqtrip.databinding.ActivityWelcomeBinding

class WelcomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWelcomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {

        installSplashScreen()

        super.onCreate(savedInstanceState)

        val preferences = getSharedPreferences(
            "app_settings",
            MODE_PRIVATE
        )

        val onboardingCompleted = preferences.getBoolean(
            "onboarding_completed",
            false
        )

        // Егер пайдаланушы Onboarding кезеңінен өткен болса
        if (onboardingCompleted) {

            startActivity(
                Intent(this, MainActivity::class.java)
            )

            finish()

            return
        }

        enableEdgeToEdge()

        binding = ActivityWelcomeBinding.inflate(layoutInflater)

        setContentView(binding.root)

        // Жүйелік панельдердің иконкалары
        val insetsController = WindowCompat.getInsetsController(
            window,
            binding.root
        )

        insetsController.isAppearanceLightStatusBars = false

        insetsController.isAppearanceLightNavigationBars = false

        // Экран шекараларын реттеу
        ViewCompat.setOnApplyWindowInsetsListener(
            binding.welcomeContent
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

        // Бастау батырмасы
        binding.btnStart.setOnClickListener {

            val intent = Intent(
                this,
                OnboardingActivity::class.java
            )

            startActivity(intent)
        }
    }
}