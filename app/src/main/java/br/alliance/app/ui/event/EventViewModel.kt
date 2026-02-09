package br.alliance.app.ui.event

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.alliance.app.data.model.EventItem
import br.alliance.app.data.repository.EventRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EventViewModel @Inject constructor(private val repo: EventRepository) : ViewModel() {
    private val _events = MutableStateFlow<List<EventItem>>(emptyList())
    val events: StateFlow<List<EventItem>> = _events

    fun observe(collection: String) {
        viewModelScope.launch { repo.observeCollection(collection).collect { _events.value = it } }
    }

    fun save(collection: String, event: EventItem, uid: String) = viewModelScope.launch { repo.save(collection, event, uid) }

    fun confirm(collection: String, id: String, uid: String, status: String, justification: String?) = viewModelScope.launch {
        repo.confirmAttendance(collection, id, uid, status, justification)
    }
}
