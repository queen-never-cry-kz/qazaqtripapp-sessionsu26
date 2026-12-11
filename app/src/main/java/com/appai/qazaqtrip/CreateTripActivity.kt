package com.appai.qazaqtrip

import android.app.DatePickerDialog
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doAfterTextChanged
import androidx.lifecycle.lifecycleScope
import com.appai.qazaqtrip.databinding.ActivityCreateTripBinding
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.Calendar
import java.util.Locale

class CreateTripActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCreateTripBinding
    private lateinit var database: AppDatabase

    private var selectedDate = ""
    private var editingTrip: Trip? = null
    private var tripId = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        binding = ActivityCreateTripBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(
            binding.root
        ) { view, insets ->

            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            val ime = insets.getInsets(
                WindowInsetsCompat.Type.ime()
            )

            view.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                maxOf(systemBars.bottom, ime.bottom)
            )

            insets
        }

        database = AppDatabase.getDatabase(this)

        tripId = intent.getIntExtra("trip_id", -1)

        selectedDate =
            savedInstanceState?.getString("selected_date") ?: ""

        if (selectedDate.isNotEmpty()) {
            binding.btnDate.text = selectedDate
        }

        setupListeners()

        if (tripId != -1) {

            binding.screenTitle.text = "Саяхатты өзгерту"
            binding.btnSaveTrip.text = "Өзгерістерді сақтау"

            loadTrip(
                fillFields = savedInstanceState == null
            )

        } else {

            if (savedInstanceState == null) {
                fillPlaceData()
            }
        }

        calculateBudget()
    }

    // Туристік орыннан келген мәліметтерді толтыру

    private fun fillPlaceData() {

        val prefillTitle =
            intent.getStringExtra("prefill_title")

        val prefillDestination =
            intent.getStringExtra("prefill_destination")

        if (!prefillTitle.isNullOrBlank()) {
            binding.inputTitle.setText(prefillTitle)
        }

        if (!prefillDestination.isNullOrBlank()) {
            binding.inputDestination.setText(
                prefillDestination
            )
        }
    }

    // Батырмалар және бюджет өрістері

    private fun setupListeners() {

        binding.btnDate.setOnClickListener {
            showDatePicker()
        }

        binding.btnSaveTrip.setOnClickListener {
            saveTrip()
        }

        binding.btnCancel.setOnClickListener {
            finish()
        }

        binding.inputPeople.doAfterTextChanged {
            calculateBudget()
        }

        binding.inputDays.doAfterTextChanged {
            calculateBudget()
        }

        binding.inputTransport.doAfterTextChanged {
            calculateBudget()
        }

        binding.inputHotel.doAfterTextChanged {
            calculateBudget()
        }

        binding.inputFood.doAfterTextChanged {
            calculateBudget()
        }

        binding.inputExtra.doAfterTextChanged {
            calculateBudget()
        }
    }

    // Саяхат күнін таңдау

    private fun showDatePicker() {

        val calendar = Calendar.getInstance()

        if (selectedDate.isNotBlank()) {

            val parts = selectedDate.split(".")

            if (parts.size == 3) {

                val day = parts[0].toIntOrNull()
                val month = parts[1].toIntOrNull()
                val year = parts[2].toIntOrNull()

                if (
                    day != null &&
                    month != null &&
                    year != null
                ) {
                    calendar.set(
                        year,
                        month - 1,
                        day
                    )
                }
            }
        }

        val datePicker = DatePickerDialog(
            this,
            { _, year, month, day ->

                selectedDate = String.format(
                    Locale.US,
                    "%02d.%02d.%04d",
                    day,
                    month + 1,
                    year
                )

                binding.btnDate.text = selectedDate
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )

        if (tripId == -1) {

            val today = Calendar.getInstance()

            today.set(Calendar.HOUR_OF_DAY, 0)
            today.set(Calendar.MINUTE, 0)
            today.set(Calendar.SECOND, 0)
            today.set(Calendar.MILLISECOND, 0)

            datePicker.datePicker.minDate =
                today.timeInMillis
        }

        datePicker.show()
    }

    // Жалпы бюджетті есептеу

    private fun calculateBudget(): Long {

        val people = binding.inputPeople.text
            .toString()
            .toIntOrNull() ?: 1

        val days = binding.inputDays.text
            .toString()
            .toIntOrNull() ?: 1

        val transport = binding.inputTransport.text
            .toString()
            .toLongOrNull() ?: 0L

        val hotel = binding.inputHotel.text
            .toString()
            .toLongOrNull() ?: 0L

        val food = binding.inputFood.text
            .toString()
            .toLongOrNull() ?: 0L

        val extra = binding.inputExtra.text
            .toString()
            .toLongOrNull() ?: 0L

        val total = BudgetCalculator.calculate(
            people,
            days,
            transport,
            hotel,
            food,
            extra
        )

        binding.totalBudget.text =
            "${formatPrice(total)} ₸"

        return total
    }

    // Бағаны форматтау

    private fun formatPrice(price: Long): String {

        return NumberFormat.getNumberInstance(
            Locale("ru", "RU")
        ).format(price)
    }

    // Бұрын сақталған саяхатты жүктеу

    private fun loadTrip(fillFields: Boolean) {

        binding.btnSaveTrip.isEnabled = false

        lifecycleScope.launch {

            try {

                val trip = database.tripDao()
                    .getTripById(tripId)

                if (trip == null) {

                    showMessage("Саяхат табылмады")
                    return@launch
                }

                editingTrip = trip

                if (fillFields) {

                    binding.inputTitle.setText(
                        trip.title
                    )

                    binding.inputDestination.setText(
                        trip.destination
                    )

                    selectedDate = trip.date

                    binding.btnDate.text =
                        selectedDate

                    binding.inputPeople.setText(
                        trip.people.toString()
                    )

                    binding.inputDays.setText(
                        trip.days.toString()
                    )

                    binding.inputTransport.setText(
                        trip.transport.toString()
                    )

                    binding.inputHotel.setText(
                        trip.hotel.toString()
                    )

                    binding.inputFood.setText(
                        trip.food.toString()
                    )

                    binding.inputExtra.setText(
                        trip.extra.toString()
                    )
                }

                calculateBudget()

                binding.btnSaveTrip.isEnabled = true

            } catch (e: CancellationException) {

                throw e

            } catch (e: Exception) {

                showMessage(
                    "Саяхатты жүктеу кезінде қате шықты"
                )
            }
        }
    }

    // Саяхатты сақтау

    private fun saveTrip() {

        val title = binding.inputTitle.text
            .toString()
            .trim()

        val destination = binding.inputDestination.text
            .toString()
            .trim()

        val people = binding.inputPeople.text
            .toString()
            .toIntOrNull() ?: 0

        val days = binding.inputDays.text
            .toString()
            .toIntOrNull() ?: 0

        val transport = binding.inputTransport.text
            .toString()
            .toLongOrNull() ?: 0L

        val hotel = binding.inputHotel.text
            .toString()
            .toLongOrNull() ?: 0L

        val food = binding.inputFood.text
            .toString()
            .toLongOrNull() ?: 0L

        val extra = binding.inputExtra.text
            .toString()
            .toLongOrNull() ?: 0L

        // Енгізілген мәліметтерді тексеру

        if (title.isEmpty()) {

            binding.inputTitle.error =
                "Саяхат атауын енгізіңіз"

            binding.inputTitle.requestFocus()

            return
        }

        if (destination.isEmpty()) {

            binding.inputDestination.error =
                "Баратын жерді енгізіңіз"

            binding.inputDestination.requestFocus()

            return
        }

        if (selectedDate.isEmpty()) {

            showMessage("Саяхат күнін таңдаңыз")

            return
        }

        if (people < 1) {

            binding.inputPeople.error =
                "Адам саны кемінде 1 болуы керек"

            binding.inputPeople.requestFocus()

            return
        }

        if (days < 1) {

            binding.inputDays.error =
                "Күн саны кемінде 1 болуы керек"

            binding.inputDays.requestFocus()

            return
        }

        if (
            transport < 0 ||
            hotel < 0 ||
            food < 0 ||
            extra < 0
        ) {

            showMessage(
                "Шығындар теріс сан болмауы керек"
            )

            return
        }

        if (tripId != -1 && editingTrip == null) {

            showMessage("Саяхат әлі жүктелген жоқ")

            return
        }

        val totalBudget = calculateBudget()

        val trip = Trip(
            id = editingTrip?.id ?: 0,
            title = title,
            destination = destination,
            date = selectedDate,
            people = people,
            days = days,
            transport = transport,
            hotel = hotel,
            food = food,
            extra = extra,
            totalBudget = totalBudget,
            completed = editingTrip?.completed ?: false
        )

        binding.btnSaveTrip.isEnabled = false

        lifecycleScope.launch {

            try {

                if (editingTrip == null) {

                    database.tripDao()
                        .insertTrip(trip)

                } else {

                    database.tripDao()
                        .updateTrip(trip)
                }

                setResult(RESULT_OK)

                finish()

            } catch (e: CancellationException) {

                throw e

            } catch (e: Exception) {

                binding.btnSaveTrip.isEnabled = true

                showMessage(
                    "Саяхатты сақтау кезінде қате шықты"
                )
            }
        }
    }

    // Хабарлама көрсету

    private fun showMessage(message: String) {

        Snackbar.make(
            binding.root,
            message,
            Snackbar.LENGTH_SHORT
        ).show()
    }

    // Экран бұрылғанда таңдалған күнді сақтау

    override fun onSaveInstanceState(outState: Bundle) {

        outState.putString(
            "selected_date",
            selectedDate
        )

        super.onSaveInstanceState(outState)
    }
}