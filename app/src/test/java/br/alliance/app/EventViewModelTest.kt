package br.alliance.app

import br.alliance.app.data.repository.EventRepository
import br.alliance.app.ui.event.EventViewModel
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class EventViewModelTest {
    @Test
    fun `deve confirmar presenca`() = runTest {
        val repo = mockk<EventRepository>(relaxed = true)
        val vm = EventViewModel(repo)
        vm.confirm("events", "id1", "uid", "confirmo", null)
        coVerify { repo.confirmAttendance("events", "id1", "uid", "confirmo", null) }
    }
}
