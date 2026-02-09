package br.alliance.app.ui.event

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import br.alliance.app.data.model.EventItem
import br.alliance.app.databinding.ActivityEventsBinding
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class EventListActivity : AppCompatActivity() {
    private lateinit var binding: ActivityEventsBinding
    private val vm: EventViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEventsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vm.observe("events")
        val uid = FirebaseAuth.getInstance().currentUser?.uid.orEmpty()

        binding.btnNovoEvento.setOnClickListener {
            val e = EventItem(title = binding.etTitulo.text.toString(), datetime = binding.etData.text.toString(), location = binding.etLocal.text.toString(), createdBy = uid)
            vm.save("events", e, uid)
        }

        binding.btnConfirmar.setOnClickListener {
            val id = binding.etEventId.text.toString()
            val naoVou = binding.rbNaoVou.isChecked
            val just = binding.etJustificativa.text.toString().takeIf { naoVou }
            vm.confirm("events", id, uid, if (naoVou) "nao_vou" else "confirmo", just)
        }

        lifecycleScope.launch {
            vm.events.collect { list ->
                binding.tvEventos.text = list.joinToString("\n") { "${it.id} - ${it.title} - ${it.datetime}" }
            }
        }

        binding.btnDetalhe.setOnClickListener {
            startActivity(Intent(this, EventDetailActivity::class.java).putExtra("id", binding.etEventId.text.toString()))
        }
    }
}
