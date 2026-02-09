package br.alliance.app.ui.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.alliance.app.data.model.ChatMessage
import br.alliance.app.data.repository.ChatRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(private val repo: ChatRepository) : ViewModel() {
    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages

    fun observe(bandId: String) = viewModelScope.launch { repo.observeMessages(bandId).collect { _messages.value = it } }

    fun send(bandId: String, uid: String, text: String) = viewModelScope.launch { repo.sendMessage(bandId, uid, text) }
}
