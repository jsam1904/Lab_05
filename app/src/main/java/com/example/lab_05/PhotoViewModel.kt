package com.example.lab_05

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import android.net.Uri

class PhotoViewModel : ViewModel() {
    private val _photos = MutableStateFlow<List<Pair<Uri, String>>>(emptyList())
    val photos: StateFlow<List<Pair<Uri, String>>> = _photos

    fun addPhoto(uri: Uri, name: String) {
        _photos.value = _photos.value + Pair(uri, name)
    }
}