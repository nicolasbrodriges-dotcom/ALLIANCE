package br.alliance.app.domain.usecase

import android.content.ContentResolver
import android.net.Uri
import javax.inject.Inject

class ValidateUploadUseCase @Inject constructor() {
    fun validate(contentResolver: ContentResolver, uri: Uri, allowedTypes: List<String>, maxBytes: Long = 20L * 1024 * 1024): Result<Unit> {
        val type = contentResolver.getType(uri).orEmpty()
        val size = contentResolver.openAssetFileDescriptor(uri, "r")?.length ?: 0L
        return when {
            allowedTypes.none { type.contains(it) } -> Result.failure(IllegalArgumentException("Formato de arquivo inválido."))
            size > maxBytes -> Result.failure(IllegalArgumentException("Arquivo acima de 20MB."))
            else -> Result.success(Unit)
        }
    }
}
