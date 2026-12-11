package com.appai.qazaqtrip

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

object ChecklistRepository {

    private const val PREFS_NAME = "trip_checklists"

    fun getItems(
        context: Context,
        tripId: Int
    ): List<ChecklistItem> {

        val preferences = context.getSharedPreferences(
            PREFS_NAME,
            Context.MODE_PRIVATE
        )

        val json = preferences.getString(
            "trip_$tripId",
            "[]"
        ) ?: "[]"

        val items = mutableListOf<ChecklistItem>()

        val array = JSONArray(json)

        for (i in 0 until array.length()) {

            val item = array.getJSONObject(i)

            items.add(
                ChecklistItem(
                    id = item.getString("id"),
                    title = item.getString("title"),
                    checked = item.getBoolean("checked")
                )
            )
        }

        return items
    }

    fun saveItems(
        context: Context,
        tripId: Int,
        items: List<ChecklistItem>
    ) {

        val array = JSONArray()

        items.forEach { item ->

            val json = JSONObject()

            json.put("id", item.id)
            json.put("title", item.title)
            json.put("checked", item.checked)

            array.put(json)
        }

        context.getSharedPreferences(
            PREFS_NAME,
            Context.MODE_PRIVATE
        ).edit()
            .putString("trip_$tripId", array.toString())
            .apply()
    }

    fun deleteChecklist(
        context: Context,
        tripId: Int
    ) {

        context.getSharedPreferences(
            PREFS_NAME,
            Context.MODE_PRIVATE
        ).edit()
            .remove("trip_$tripId")
            .apply()
    }
}