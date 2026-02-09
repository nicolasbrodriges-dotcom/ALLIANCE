package br.alliance.app.data.model

import com.google.firebase.Timestamp

data class UserProfile(
    val uid: String = "",
    val email: String = "",
    val role: String = "membro",
    val displayName: String = ""
)

data class EventItem(
    val id: String = "",
    val title: String = "",
    val datetime: String = "",
    val location: String = "",
    val songs: List<String> = emptyList(),
    val pdfs: List<String> = emptyList(),
    val createdBy: String = "",
    val attendees: Map<String, Attendance> = emptyMap()
)

data class Attendance(
    val status: String = "confirmo",
    val justification: String? = null,
    val timestamp: Timestamp? = null,
    val viewed: Boolean = false
)

data class Song(
    val id: String = "",
    val title: String = "",
    val author: String = "",
    val audioUrl: String = "",
    val pdfUrl: String = "",
    val finished: Boolean = false,
    val createdBy: String = "",
    val createdAt: Timestamp? = null
)

data class ChatMessage(
    val id: String = "",
    val senderUid: String = "",
    val text: String = "",
    val mediaUrl: String? = null,
    val mediaType: String? = null,
    val timestamp: Timestamp? = null,
    val readBy: List<String> = emptyList()
)

data class AdminLog(
    val id: String = "",
    val action: String = "",
    val actorUid: String = "",
    val targetId: String = "",
    val timestamp: Timestamp? = null
)
