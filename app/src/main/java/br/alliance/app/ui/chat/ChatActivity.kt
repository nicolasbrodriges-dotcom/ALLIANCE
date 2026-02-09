package br.alliance.app.ui.chat

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import br.alliance.app.databinding.ActivityChatBinding
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ChatActivity : AppCompatActivity() {
    private lateinit var binding: ActivityChatBinding
    private val vm: ChatViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChatBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val bandId = "alliance-band"
        val uid = FirebaseAuth.getInstance().currentUser?.uid.orEmpty()
        vm.observe(bandId)

        binding.btnEnviar.setOnClickListener {
            vm.send(bandId, uid, binding.etMensagem.text.toString())
            binding.etMensagem.text?.clear()
        }

        lifecycleScope.launch {
            vm.messages.collect { msgs ->
                binding.tvChat.text = msgs.joinToString("\n") { "${it.senderUid}: ${it.text}" }
            }
        }
    }
}
