package br.alliance.app.ui.songs

import android.content.ContentResolver
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.alliance.app.data.model.Song
import br.alliance.app.data.repository.SongRepository
import br.alliance.app.domain.usecase.ValidateUploadUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SongViewModel @Inject constructor(
    private val repo: SongRepository,
    private val validateUploadUseCase: ValidateUploadUseCase
) : ViewModel() {
    private val _songs = MutableStateFlow<List<Song>>(emptyList())
    val songs: StateFlow<List<Song>> = _songs

    fun observe() = viewModelScope.launch { repo.observeSongs().collect { _songs.value = it } }

    fun save(song: Song, uid: String) = viewModelScope.launch { repo.save(song, uid) }

    fun toggle(id: String, finished: Boolean) = viewModelScope.launch { repo.toggleFinished(id, finished) }

    suspend fun upload(contentResolver: ContentResolver, uri: Uri, path: String, allowedTypes: List<String>): Result<String> {
        return validateUploadUseCase.validate(contentResolver, uri, allowedTypes).mapCatching { repo.uploadFile(path, uri) }
    }
}
