package br.alliance.app.data.repository

import br.alliance.app.data.model.UserProfile
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) {
    suspend fun login(email: String, password: String): Result<UserProfile> = runCatching {
        val result = auth.signInWithEmailAndPassword(email, password).await()
        val uid = result.user?.uid.orEmpty()
        getProfile(uid)
    }

    suspend fun resetPassword(email: String) = auth.sendPasswordResetEmail(email).await()

    fun logout() = auth.signOut()

    suspend fun getProfile(uid: String): UserProfile {
        val doc = firestore.collection("users").document(uid).get().await()
        return doc.toObject(UserProfile::class.java)?.copy(uid = uid)
            ?: UserProfile(uid = uid, email = auth.currentUser?.email.orEmpty())
    }

    suspend fun createUserByAdmin(email: String, role: String, adminUid: String) {
        val data = mapOf("email" to email, "role" to role, "displayName" to email.substringBefore("@"))
        firestore.collection("pendingUsers").add(data).await()
        firestore.collection("adminLogs").add(mapOf("action" to "create_user_request", "actorUid" to adminUid, "targetId" to email)).await()
    }
}
