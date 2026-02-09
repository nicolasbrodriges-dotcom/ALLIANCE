package br.alliance.app.data.repository

import br.alliance.app.data.model.Attendance
import br.alliance.app.data.model.EventItem
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EventRepository @Inject constructor(private val firestore: FirebaseFirestore) {
    fun observeCollection(collection: String): Flow<List<EventItem>> = callbackFlow {
        val reg = firestore.collection(collection).addSnapshotListener { snap, err ->
            if (err != null) close(err)
            val list = snap?.documents?.mapNotNull { d -> d.toObject(EventItem::class.java)?.copy(id = d.id) } ?: emptyList()
            trySend(list)
        }
        awaitClose { reg.remove() }
    }

    suspend fun save(collection: String, event: EventItem, actorUid: String) {
        val doc = if (event.id.isBlank()) firestore.collection(collection).document() else firestore.collection(collection).document(event.id)
        doc.set(event.copy(id = doc.id)).await()
        log("save_$collection", actorUid, doc.id)
    }

    suspend fun delete(collection: String, id: String, actorUid: String) {
        firestore.collection(collection).document(id).delete().await()
        log("delete_$collection", actorUid, id)
    }

    suspend fun confirmAttendance(collection: String, eventId: String, uid: String, status: String, justification: String?) {
        val payload = mapOf("status" to status, "justification" to justification, "timestamp" to Timestamp.now(), "viewed" to true)
        firestore.collection(collection).document(eventId).update("attendees.$uid", payload).await()
    }

    suspend fun markViewed(collection: String, eventId: String, uid: String) {
        firestore.collection(collection).document(eventId).update("attendees.$uid.viewed", true).await()
    }

    private suspend fun log(action: String, actorUid: String, targetId: String) {
        firestore.collection("adminLogs").add(mapOf("action" to action, "actorUid" to actorUid, "targetId" to targetId, "timestamp" to Timestamp.now())).await()
    }
}
