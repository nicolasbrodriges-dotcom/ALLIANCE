package br.alliance.app

import br.alliance.app.data.repository.SongRepository
import br.alliance.app.domain.usecase.ValidateUploadUseCase
import br.alliance.app.ui.songs.SongViewModel
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SongViewModelTest {
    @Test
    fun `deve alternar finalizada`() = runTest {
        val repo = mockk<SongRepository>(relaxed = true)
        val vm = SongViewModel(repo, ValidateUploadUseCase())
        vm.toggle("song1", true)
        coVerify { repo.toggleFinished("song1", true) }
    }
}
