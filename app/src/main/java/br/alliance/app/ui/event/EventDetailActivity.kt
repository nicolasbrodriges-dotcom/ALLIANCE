package br.alliance.app.ui.event

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import br.alliance.app.databinding.ActivityEventDetailBinding

class EventDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityEventDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEventDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val id = intent.getStringExtra("id").orEmpty()
        binding.tvId.text = id

        binding.btnMapa.setOnClickListener {
            val query = Uri.encode(binding.etEndereco.text.toString())
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=$query")))
        }
        binding.btnAbrirPdf.setOnClickListener {
            val url = binding.etPdfUrl.text.toString()
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        }
    }
}
