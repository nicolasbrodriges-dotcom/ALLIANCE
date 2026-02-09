package br.alliance.app.ui.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import br.alliance.app.databinding.ActivityLoginBinding
import br.alliance.app.ui.home.MainActivity
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    private val vm: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            vm.login(binding.etEmail.text.toString().trim(), binding.etSenha.text.toString())
        }
        binding.btnRecuperar.setOnClickListener { vm.reset(binding.etEmail.text.toString().trim()) }

        lifecycleScope.launch {
            vm.state.collect { s ->
                when (s) {
                    is AuthState.Success -> {
                        startActivity(Intent(this@LoginActivity, MainActivity::class.java).putExtra("role", s.profile.role))
                        finish()
                    }
                    is AuthState.Error -> Toast.makeText(this@LoginActivity, s.message, Toast.LENGTH_LONG).show()
                    is AuthState.Info -> Toast.makeText(this@LoginActivity, s.message, Toast.LENGTH_LONG).show()
                    else -> Unit
                }
            }
        }
    }
}
