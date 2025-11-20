package com.example.lab_week_11_a

import android.content.SharedPreferences
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData

class PreferenceWrapper(private val sharedPreferences: SharedPreferences) {

    // LiveData untuk memberi tahu ViewModel jika data berubah
    private val textLiveData = MutableLiveData<String>()

    init {
        // Listener SharedPreferences
        sharedPreferences.registerOnSharedPreferenceChangeListener { _, key ->
            when (key) {
                KEY_TEXT -> {
                    textLiveData.postValue(
                        sharedPreferences.getString(KEY_TEXT, "")
                    )
                }
            }
        }
    }

    // Simpan teks ke SharedPreferences
    fun saveText(text: String) {
        sharedPreferences.edit()
            .putString(KEY_TEXT, text)
            .apply()
    }

    // Ambil teks dari SharedPreferences
    fun getText(): LiveData<String> {
        textLiveData.postValue(
            sharedPreferences.getString(KEY_TEXT, "")
        )
        return textLiveData
    }

    companion object {
        const val KEY_TEXT = "keyText"
    }
}
