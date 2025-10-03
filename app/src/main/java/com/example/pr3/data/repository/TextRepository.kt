package com.example.pr3.data.repository

import androidx.lifecycle.LiveData
import com.example.pr3.data.TextDataSource

class TextRepository(private val dataSource: TextDataSource) {
    fun getFragmentText(fragmentId: Int): LiveData<String> {
        return dataSource.getTextForFragment(fragmentId)
    }
}
