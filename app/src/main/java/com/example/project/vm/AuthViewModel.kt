package com.example.project.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.MutableLiveData

class AuthViewModel : ViewModel() {

    val loginStatus = MutableLiveData<Boolean>()
    val signUpStatus = MutableLiveData<Boolean>()

    fun login(email: String, pass: String) {
        // sementara: login berhasil jika field tidak kosong
        loginStatus.value = email.isNotEmpty() && pass.isNotEmpty()
    }

    fun signUp(email: String, pass: String, name: String) {
        // sementara: signup selalu berhasil
        signUpStatus.value = email.isNotEmpty() && pass.isNotEmpty() && name.isNotEmpty()
    }
}
