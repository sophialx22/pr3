package com.example.pr3.ui.viewmodel
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.pr3.domain.GetTextUseCase

class FragmentViewModel(private val getTextUseCase: GetTextUseCase) : ViewModel() {
    fun getText(fragmentId: Int): LiveData<String> {
        return getTextUseCase.execute(fragmentId)
    }
}
