package es.etg.pmdm.viewbinding

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import es.etg.pmdm.viewbinding.databinding.ActivityMain2Binding

class MainActivity2 : AppCompatActivity() {

    private lateinit var binding: ActivityMain2Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMain2Binding.inflate(layoutInflater)
        setContentView(binding.root)

        val nombre = intent.getStringExtra("nombre")
        val letras = intent.getStringExtra("letras")
        val numero = intent.getStringExtra("numero")

        binding.textViewNombre.text = "Nombre: $nombre"
        binding.textViewLetras.text = "Letras: $letras"
        binding.textViewNumero.text = "Número: $numero"


        binding.botonVolver.setOnClickListener {
            finish()
        }
    }
}