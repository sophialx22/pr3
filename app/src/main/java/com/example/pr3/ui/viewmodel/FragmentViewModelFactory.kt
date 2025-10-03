package com.example.pr3.ui.viewmodel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.pr3.data.FakeTextDataSource
import com.example.pr3.data.repository.TextRepository
import com.example.pr3.domain.GetTextUseCase

class FragmentViewModelFactory : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val dataSource = FakeTextDataSource()
        val repository = TextRepository(dataSource)
        val useCase = GetTextUseCase(repository)
        return FragmentViewModel(useCase) as T
    }
}
