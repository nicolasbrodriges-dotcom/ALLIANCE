package br.alliance.app.ui.songs

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import br.alliance.app.data.model.Song
import br.alliance.app.databinding.ActivitySongsBinding
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SongActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySongsBinding
    private val vm: SongViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySongsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        vm.observe()
        val uid = FirebaseAuth.getInstance().currentUser?.uid.orEmpty()

        binding.btnSalvarMusica.setOnClickListener {
            vm.save(Song(title = binding.etTituloMusica.text.toString(), author = binding.etAutor.text.toString(), finished = binding.cbFinalizada.isChecked), uid)
        }

        lifecycleScope.launch {
            vm.songs.collect { songs ->
                val term = binding.etBusca.text.toString()
                val filtroFinalizada = binding.switchFinalizadas.isChecked
                val filtered = songs.filter { it.title.contains(term, true) && (!filtroFinalizada || it.finished) }
                binding.tvSongs.text = filtered.joinToString("\n") { "${it.id} - ${it.title} (${if (it.finished) "Finalizada" else "Não finalizada"})" }
            }
        }
    }
}
