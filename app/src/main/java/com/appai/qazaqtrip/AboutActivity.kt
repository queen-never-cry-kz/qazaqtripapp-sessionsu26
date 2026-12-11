package com.appai.qazaqtrip

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import com.google.android.material.dialog.MaterialAlertDialogBuilder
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
        setupFeatures()

        binding.btnBack.setOnClickListener {
            finish()
        }
    }

    private fun setupFeatures() {
        val features = listOf(
            "Туристік орындар каталогы" to "Қазақстанның алты туристік бағыты туралы ақпарат пен суреттерді қарау.",
            "Іздеу және таңдаулылар" to "Орындарды атауы, аймағы және санаты бойынша іздеу және сақтау.",
            "Саяхаттарды жоспарлау" to "Саяхат құру, өңдеу, жою және аяқталғанын белгілеу.",
            "Саяхат бюджетін есептеу" to "Көлік, қонақүй, тамақ және қосымша шығындарды есептеу.",
            "Дайындық тізімі (Checklist)" to "Сапарға қажетті тапсырмаларды қосу және орындалуын белгілеу.",
            "Саяхат статистикасы" to "Профильде саяхаттар саны мен жалпы бюджетті қарау.",
            "Қараңғы режим (Dark Mode)" to "Жарық және қараңғы тақырыптар арасында ауысу.",
            "Планшеттерді қолдау" to "Туристік орындар тізімі мен толық ақпаратты бір экранда қарау.",
            "Карта және ақпаратпен бөлісу" to "Карта қызметін ашу және орын туралы ақпарат жіберу."
        )
        val adapter = object : ArrayAdapter<Pair<String, String>>(
            this, R.layout.item_about_feature, features
        ) {
            override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
                val row = convertView ?: layoutInflater.inflate(
                    R.layout.item_about_feature, parent, false
                )
                row.findViewById<TextView>(R.id.featureTitle).text =
                    "${position + 1}. ${features[position].first}"
                return row
            }
        }
        val list = binding.featuresList
        list.adapter = adapter
        list.setOnItemClickListener { _, _, position, _ ->
            val feature = features[position]
            MaterialAlertDialogBuilder(this)
                .setTitle(feature.first)
                .setMessage(feature.second)
                .setPositiveButton("Жабу", null)
                .show()
        }
        // ScrollView ішінде барлық жолды толық көрсету.
        list.addOnLayoutChangeListener { _, left, _, right, _, oldLeft, _, oldRight, _ ->
            val width = right - left
            if (width > 0 && width != oldRight - oldLeft) {
                val widthSpec = View.MeasureSpec.makeMeasureSpec(
                    width - list.paddingLeft - list.paddingRight, View.MeasureSpec.EXACTLY
                )
                var height = list.paddingTop + list.paddingBottom
                for (i in 0 until adapter.count) {
                    val row = adapter.getView(i, null, list)
                    row.measure(widthSpec, View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED))
                    height += row.measuredHeight
                }
                height += list.dividerHeight * (adapter.count - 1).coerceAtLeast(0)
                list.layoutParams = list.layoutParams.apply { this.height = height }
            }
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