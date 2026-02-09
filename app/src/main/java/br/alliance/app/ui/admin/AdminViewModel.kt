package br.alliance.app.ui.admin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.alliance.app.data.repository.AuthRepository
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

@HiltViewModel
class AdminViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val firestore: FirebaseFirestore
) : ViewModel() {
    fun createUser(email: String, role: String, adminUid: String) = viewModelScope.launch {
        authRepository.createUserByAdmin(email, role, adminUid)
    }

    fun sendAdminNotification(type: String, message: String) = viewModelScope.launch {
        firestore.collection("notificationsQueue").add(
            mapOf(
                "type" to type,
                "message" to message,
                "sender" to "admin",
                "timestamp" to Timestamp.now()
            )
        ).await()
    }
}
