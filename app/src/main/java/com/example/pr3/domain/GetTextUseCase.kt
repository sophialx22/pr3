package com.example.pr3.domain
import androidx.lifecycle.LiveData
import com.example.pr3.data.repository.TextRepository

class GetTextUseCase(private val repository: TextRepository) {
    fun execute(fragmentId: Int): LiveData<String> {
        return repository.getFragmentText(fragmentId)
    }
}
