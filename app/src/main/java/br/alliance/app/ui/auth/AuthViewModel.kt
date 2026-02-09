package br.alliance.app.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.alliance.app.data.model.UserProfile
import br.alliance.app.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(private val repo: AuthRepository) : ViewModel() {
    private val _state = MutableStateFlow<AuthState>(AuthState.Idle)
    val state: StateFlow<AuthState> = _state

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _state.value = AuthState.Loading
            repo.login(email, password)
                .onSuccess { _state.value = AuthState.Success(it) }
                .onFailure { _state.value = AuthState.Error(it.message ?: "Falha ao autenticar.") }
        }
    }

    fun reset(email: String) {
        viewModelScope.launch {
            runCatching { repo.resetPassword(email) }
                .onSuccess { _state.value = AuthState.Info("E-mail de recuperação enviado.") }
                .onFailure { _state.value = AuthState.Error(it.message ?: "Falha ao enviar recuperação.") }
        }
    }

    fun logout() = repo.logout()
}

sealed class AuthState {
    data object Idle : AuthState()
    data object Loading : AuthState()
    data class Success(val profile: UserProfile) : AuthState()
    data class Error(val message: String) : AuthState()
    data class Info(val message: String) : AuthState()
}
