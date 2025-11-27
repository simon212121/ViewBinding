package es.etg.pmdm.viewbinding

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import es.etg.pmdm.viewbinding.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonContinuar.setOnClickListener {

            val intent = Intent(this, MainActivity2::class.java)

            intent.putExtra("nombre", binding.editTextNombre.text.toString())
            intent.putExtra("letras", binding.editTextLetras.text.toString())
            intent.putExtra("numero", binding.editTextNumero.text.toString())

            startActivity(intent)
        }
    }
}
