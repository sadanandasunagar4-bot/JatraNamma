package com.example.finalapplication

import android.net.Uri
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

data class LostItem(
    val id: Int = 0,
    val title: String = "",
    val description: String = "",
    val contact: String = "",
    val isResolved: Boolean = false,
    val photoUri: Uri? = null
)

class LostFoundViewModel : ViewModel() {
    val items = mutableStateListOf(
        LostItem(1, "👦 Lost Boy - Raju", "8 years old, blue shirt and red cap. Last seen near food stalls.", "9845012345", false),
        LostItem(2, "👛 Lost Purse", "Black purse with Aadhar card. Lost near main stage.", "9741023456", false),
        LostItem(3, "🐄 Lost Cattle", "Brown cow with yellow tag #45. Missing since morning.", "8970123456", false),
        LostItem(4, "📱 Lost Mobile", "Samsung Galaxy, cracked screen. Lost near temple.", "7896541230", true)
    )

    fun addItem(title: String, desc: String, contact: String, photoUri: Uri?) {
        items.add(
            LostItem(
                id = items.size + 1,
                title = title,
                description = desc,
                contact = contact,
                isResolved = false,
                photoUri = photoUri
            )
        )
    }

    fun resolveItem(id: Int) {
        val index = items.indexOfFirst { it.id == id }
        if (index != -1) {
            items[index] = items[index].copy(isResolved = true)
        }
    }
}