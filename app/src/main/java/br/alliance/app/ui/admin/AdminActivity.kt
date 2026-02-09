package br.alliance.app.ui.admin

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import br.alliance.app.databinding.ActivityAdminBinding
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AdminActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAdminBinding
    private val vm: AdminViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCriarUsuario.setOnClickListener {
            vm.createUser(binding.etNovoEmail.text.toString(), if (binding.rbAdmin.isChecked) "admin" else "membro", FirebaseAuth.getInstance().currentUser?.uid.orEmpty())
            Toast.makeText(this, "Solicitação de criação registrada.", Toast.LENGTH_LONG).show()
        }

        binding.btnEnviarNotificacao.setOnClickListener {
            vm.sendAdminNotification(binding.etTipoNotificacao.text.toString(), binding.etMensagemNotificacao.text.toString())
            Toast.makeText(this, "Notificação registrada para envio.", Toast.LENGTH_LONG).show()
        }
    }
}
