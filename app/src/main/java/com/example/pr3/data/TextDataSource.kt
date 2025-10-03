package com.example.pr3.data

import androidx.lifecycle.LiveData

interface TextDataSource {
    fun getTextForFragment(fragmentId: Int): LiveData<String>
}
