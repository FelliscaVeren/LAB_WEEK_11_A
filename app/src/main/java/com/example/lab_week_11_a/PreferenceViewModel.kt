package com.example.lab_week_11_a

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel

class PreferenceViewModel(
    private val preferenceWrapper: PreferenceWrapper
) : ViewModel() {

    // Simpan teks ke SharedPreferences
    fun saveText(text: String) {
        preferenceWrapper.saveText(text)
    }

    // Ambil teks dari SharedPreferences
    fun getText(): LiveData<String> {
        return preferenceWrapper.getText()
    }
}
