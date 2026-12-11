package com.appai.qazaqtrip

data class ChecklistItem(
    val id: String,
    val title: String,
    val checked: Boolean = false
)