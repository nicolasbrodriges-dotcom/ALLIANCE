package br.alliance.app.ui.home

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import br.alliance.app.R
import br.alliance.app.databinding.ActivityMainBinding
import br.alliance.app.ui.admin.AdminActivity
import br.alliance.app.ui.auth.LoginActivity
import br.alliance.app.ui.chat.ChatActivity
import br.alliance.app.ui.event.EventListActivity
import br.alliance.app.ui.songs.SongActivity
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val role = intent.getStringExtra("role") ?: "membro"
        binding.tvRole.text = getString(R.string.perfil_atual, role)
        binding.btnAdmin.isEnabled = role == "admin"

        binding.btnEventos.setOnClickListener { startActivity(Intent(this, EventListActivity::class.java)) }
        binding.btnRepertorio.setOnClickListener { startActivity(Intent(this, SongActivity::class.java)) }
        binding.btnChat.setOnClickListener { startActivity(Intent(this, ChatActivity::class.java)) }
        binding.btnAdmin.setOnClickListener { startActivity(Intent(this, AdminActivity::class.java)) }
        binding.btnLogout.setOnClickListener {
            FirebaseAuth.getInstance().signOut()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}
