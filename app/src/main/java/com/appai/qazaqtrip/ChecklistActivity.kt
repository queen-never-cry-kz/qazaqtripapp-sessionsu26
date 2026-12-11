package com.appai.qazaqtrip

import android.content.Context
import android.os.Bundle
import android.view.inputmethod.InputMethodManager
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.recyclerview.widget.LinearLayoutManager
import com.appai.qazaqtrip.databinding.ActivityChecklistBinding
import com.google.android.material.snackbar.Snackbar
import java.util.UUID

class ChecklistActivity : AppCompatActivity() {

    private lateinit var binding: ActivityChecklistBinding

    private lateinit var checklistAdapter: ChecklistAdapter

    private val items = mutableListOf<ChecklistItem>()

    private var tripId = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        binding = ActivityChecklistBinding.inflate(
            layoutInflater
        )

        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(
            binding.root
        ) { v, insets ->

            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            val ime = insets.getInsets(
                WindowInsetsCompat.Type.ime()
            )

            v.setPadding(
                bars.left,
                bars.top,
                bars.right,
                maxOf(bars.bottom, ime.bottom)
            )

            insets
        }

        tripId = intent.getIntExtra("trip_id", -1)

        if (tripId == -1) {

            finish()
            return
        }

        binding.checklistTripTitle.text =
            intent.getStringExtra("trip_title") ?: "Саяхат"

        items.addAll(
            ChecklistRepository.getItems(this, tripId)
        )

        setupRecyclerView()
        setupButtons()
        updateScreen()
    }

    private fun setupRecyclerView() {

        checklistAdapter = ChecklistAdapter(

            onChecked = { item, checked ->

                val index = items.indexOfFirst {
                    it.id == item.id
                }

                if (index != -1) {

                    items[index] = items[index].copy(
                        checked = checked
                    )

                    saveAndUpdate()
                }
            },

            onDelete = { item ->

                items.removeAll {
                    it.id == item.id
                }

                saveAndUpdate()
            }
        )

        binding.checklistRecyclerView.layoutManager =
            LinearLayoutManager(this)

        binding.checklistRecyclerView.adapter =
            checklistAdapter
    }

    private fun setupButtons() {

        binding.btnAddItem.setOnClickListener {

            addItem()
        }

        binding.btnBack.setOnClickListener {

            finish()
        }
    }

    private fun addItem() {

        val title = binding.inputChecklistItem.text
            .toString().trim()

        if (title.isEmpty()) {

            binding.inputChecklistItem.error =
                "Заттың атауын енгіз"

            return
        }

        if (items.any {
                it.title.equals(title, ignoreCase = true)
            }) {

            Snackbar.make(
                binding.root,
                "Бұл зат тізімде бар",
                Snackbar.LENGTH_SHORT
            ).show()

            return
        }

        items.add(
            ChecklistItem(
                id = UUID.randomUUID().toString(),
                title = title,
                checked = false
            )
        )

        binding.inputChecklistItem.text?.clear()

        hideKeyboard()

        binding.inputChecklistItem.clearFocus()

        saveAndUpdate()
    }

    private fun saveAndUpdate() {

        ChecklistRepository.saveItems(
            this,
            tripId,
            items
        )

        updateScreen()
    }

    private fun updateScreen() {

        checklistAdapter.submitList(items.toList())

        val total = items.size

        val completed = items.count {
            it.checked
        }

        val percent = if (total > 0) {

            (completed.toDouble() / total * 100).toInt()

        } else {

            0
        }

        binding.checklistPercent.text =
            "$percent%"

        binding.checklistCount.text =
            "$completed / $total зат дайын"

        binding.checklistProgress.setProgressCompat(
            percent,
            true
        )

        binding.checklistEmptyState.isVisible =
            items.isEmpty()

        binding.checklistRecyclerView.isVisible =
            items.isNotEmpty()
    }

    private fun hideKeyboard() {

        val manager = getSystemService(
            Context.INPUT_METHOD_SERVICE
        ) as InputMethodManager

        manager.hideSoftInputFromWindow(
            binding.inputChecklistItem.windowToken,
            0
        )
    }
}