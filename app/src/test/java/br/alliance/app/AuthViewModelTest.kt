package br.alliance.app

import br.alliance.app.data.model.UserProfile
import br.alliance.app.data.repository.AuthRepository
import br.alliance.app.ui.auth.AuthState
import br.alliance.app.ui.auth.AuthViewModel
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class AuthViewModelTest {
    private val repo = mockk<AuthRepository>(relaxed = true)

    @Test
    fun `deve emitir sucesso no login`() = runTest {
        coEvery { repo.login("admin@alliance.com", "123456") } returns Result.success(UserProfile(uid = "1", role = "admin"))
        val vm = AuthViewModel(repo)
        vm.login("admin@alliance.com", "123456")
        assertTrue(vm.state.value is AuthState.Success)
    }
}
