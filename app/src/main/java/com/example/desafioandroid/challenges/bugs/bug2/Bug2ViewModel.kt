package com.example.desafioandroid.challenges.bugs.bug2

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

class Bug2ViewModel : ViewModel() {
    private val _listState = MutableStateFlow(listOf(1))
    val state: StateFlow<List<Int>> = _listState.asStateFlow()

    fun startCounting() {
        _listState.value = listOf(1)

        repeat(99) {
            viewModelScope.launch {
                val oldList = _listState.value
                val newValue = getNextNumber(oldList.last())
                _listState.value = oldList + listOf(newValue)

            }
        }
    }

    private suspend fun getNextNumber(lastValue: Int): Int {
        delay(Random.nextLong(10))
        return lastValue + 1
    }

}