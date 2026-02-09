package br.alliance.app.data.repository

import android.net.Uri
import br.alliance.app.data.model.ChatMessage
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ChatRepository @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val storage: FirebaseStorage
) {
    fun observeMessages(bandId: String): Flow<List<ChatMessage>> = callbackFlow {
        val reg = firestore.collection("chats").document(bandId).collection("messages")
            .orderBy("timestamp")
            .addSnapshotListener { s, e ->
                if (e != null) close(e)
                val list = s?.documents?.mapNotNull { d -> d.toObject(ChatMessage::class.java)?.copy(id = d.id) } ?: emptyList()
                trySend(list)
            }
        awaitClose { reg.remove() }
    }

    suspend fun sendMessage(bandId: String, uid: String, text: String, mediaUrl: String? = null, mediaType: String? = null) {
        val doc = firestore.collection("chats").document(bandId).collection("messages").document()
        doc.set(ChatMessage(doc.id, uid, text, mediaUrl, mediaType, Timestamp.now(), listOf(uid))).await()
    }

    suspend fun uploadMedia(uri: Uri, path: String): String {
        val ref = storage.reference.child(path)
        ref.putFile(uri).await()
        return ref.downloadUrl.await().toString()
    }
}
