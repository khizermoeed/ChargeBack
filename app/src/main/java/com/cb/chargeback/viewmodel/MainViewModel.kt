package com.cb.chargeback.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cb.chargeback.data.FakeRepository
import com.cb.chargeback.data.Subscription
import com.cb.chargeback.data.Summary
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    private val repo = FakeRepository()

    private val _summary = MutableStateFlow<Summary?>(null)
    val summary: StateFlow<Summary?> = _summary.asStateFlow()

    private val _upcoming = MutableStateFlow<List<Subscription>>(emptyList())
    val upcoming: StateFlow<List<Subscription>> = _upcoming.asStateFlow()

    private val _recent = MutableStateFlow<List<Subscription>>(emptyList())
    val recent: StateFlow<List<Subscription>> = _recent.asStateFlow()

    init {
        loadAll()
    }

    fun loadAll() {
        viewModelScope.launch {
            _summary.value = repo.fetchSummary()
            _upcoming.value = repo.fetchUpcoming()
            _recent.value = repo.fetchRecentlyPaid()
        }
    }
}