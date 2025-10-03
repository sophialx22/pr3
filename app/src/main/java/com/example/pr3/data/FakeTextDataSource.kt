package com.example.pr3.data
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData

class FakeTextDataSource : TextDataSource {
    private val texts = mapOf(
        1 to "Это Фрагмент 1",
        2 to "Это Фрагмент 2",
        3 to "Это Фрагмент 3"
    )
    override fun getTextForFragment(fragmentId: Int): LiveData<String> {
        val data = MutableLiveData<String>()
        data.value = texts[fragmentId] ?: "Нет данных"
        return data
    }
}
