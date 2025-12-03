package com.example.project.vm

import androidx.lifecycle.ViewModel
import com.example.project.data.model.HelpRequest

class RequestViewModel : ViewModel() {
    val requests = listOf(
        HelpRequest("1", "Beli Obat", "Tolong belikan obat flu", "Health", "Rumah A3")
    )
}
