package com.appai.qazaqtrip

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2
import com.appai.qazaqtrip.databinding.ActivityOnboardingBinding

class OnboardingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOnboardingBinding

    private val onboardingItems = listOf(

        OnboardingItem(
            image = R.drawable.kolsai,
            title = "Қазақстанды таны",
            description = "Қазақстанның ерекше табиғатын, әдемі көлдерін, тауларын және танымал туристік бағыттарын зертте."
        ),

        OnboardingItem(
            image = R.drawable.charyn,
            title = "Саяхатыңды жоспарла",
            description = "Баратын жеріңді таңда, саяхат күнін белгіле және барлық шығындарыңды алдын ала есепте."
        ),

        OnboardingItem(
            image = R.drawable.bozzhyra,
            title = "Саяхатқа дайындал",
            description = "Қажетті заттардың тізімін жаса, таңдаулы орындарыңды сақта және саяхаттарыңды бақыла."
        )
    )

    private val pageCallback =
        object : ViewPager2.OnPageChangeCallback() {

            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)

                updateIndicators(position)
                updateButtons(position)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        binding = ActivityOnboardingBinding.inflate(layoutInflater)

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

        setupViewPager()
        setupIndicators()
        setupButtons()

        binding.onboardingViewPager.registerOnPageChangeCallback(
            pageCallback
        )

        updateIndicators(binding.onboardingViewPager.currentItem)
        updateButtons(binding.onboardingViewPager.currentItem)
    }

    private fun setupViewPager() {

        binding.onboardingViewPager.adapter =
            OnboardingAdapter(onboardingItems)
    }

    private fun setupIndicators() {

        binding.indicatorContainer.removeAllViews()

        repeat(onboardingItems.size) {

            val indicator = View(this)

            val params = LinearLayout.LayoutParams(
                dpToPx(8),
                dpToPx(8)
            )

            params.setMargins(
                dpToPx(4),
                0,
                dpToPx(4),
                0
            )

            indicator.layoutParams = params

            indicator.setBackgroundResource(
                R.drawable.bg_indicator_inactive
            )

            binding.indicatorContainer.addView(indicator)
        }
    }

    private fun updateIndicators(position: Int) {

        for (i in 0 until binding.indicatorContainer.childCount) {

            val indicator =
                binding.indicatorContainer.getChildAt(i)

            val params =
                indicator.layoutParams as LinearLayout.LayoutParams

            if (i == position) {

                indicator.setBackgroundResource(
                    R.drawable.bg_indicator_active
                )

                params.width = dpToPx(28)

            } else {

                indicator.setBackgroundResource(
                    R.drawable.bg_indicator_inactive
                )

                params.width = dpToPx(8)
            }

            indicator.layoutParams = params
        }
    }

    private fun updateButtons(position: Int) {

        binding.btnPrevious.visibility =
            if (position == 0) {
                View.GONE
            } else {
                View.VISIBLE
            }

        binding.btnNext.text =
            if (position == onboardingItems.lastIndex) {
                "Бастау"
            } else {
                "Келесі"
            }
    }

    private fun setupButtons() {

        binding.btnNext.setOnClickListener {

            val currentPage =
                binding.onboardingViewPager.currentItem

            if (currentPage < onboardingItems.lastIndex) {

                binding.onboardingViewPager.setCurrentItem(
                    currentPage + 1,
                    true
                )

            } else {

                finishOnboarding()
            }
        }

        binding.btnPrevious.setOnClickListener {

            val currentPage =
                binding.onboardingViewPager.currentItem

            if (currentPage > 0) {

                binding.onboardingViewPager.setCurrentItem(
                    currentPage - 1,
                    true
                )
            }
        }

        binding.btnSkip.setOnClickListener {

            finishOnboarding()
        }
    }

    private fun finishOnboarding() {

        getSharedPreferences(
            "app_settings",
            MODE_PRIVATE
        ).edit()
            .putBoolean("onboarding_completed", true)
            .apply()

        val intent = Intent(
            this,
            MainActivity::class.java
        )

        intent.flags =
            Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TASK

        startActivity(intent)

        finish()
    }

    private fun dpToPx(dp: Int): Int {

        return (
                dp * resources.displayMetrics.density + 0.5f
                ).toInt()
    }

    override fun onDestroy() {

        binding.onboardingViewPager.unregisterOnPageChangeCallback(
            pageCallback
        )

        super.onDestroy()
    }
}