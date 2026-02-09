package br.alliance.app.data.repository

import android.net.Uri
import br.alliance.app.data.model.Song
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
class SongRepository @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val storage: FirebaseStorage
) {
    fun observeSongs(): Flow<List<Song>> = callbackFlow {
        val reg = firestore.collection("songs").addSnapshotListener { s, e ->
            if (e != null) close(e)
            val list = s?.documents?.mapNotNull { d -> d.toObject(Song::class.java)?.copy(id = d.id) } ?: emptyList()
            trySend(list)
        }
        awaitClose { reg.remove() }
    }

    suspend fun uploadFile(path: String, uri: Uri): String {
        val ref = storage.reference.child(path)
        ref.putFile(uri).await()
        return ref.downloadUrl.await().toString()
    }

    suspend fun save(song: Song, actorUid: String) {
        val doc = if (song.id.isBlank()) firestore.collection("songs").document() else firestore.collection("songs").document(song.id)
        doc.set(song.copy(id = doc.id, createdAt = song.createdAt ?: Timestamp.now(), createdBy = actorUid)).await()
    }

    suspend fun toggleFinished(id: String, finished: Boolean) {
        firestore.collection("songs").document(id).update("finished", finished).await()
    }
}
