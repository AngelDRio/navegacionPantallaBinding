package es.etg.dam.psp.aplicacioncambiopantalla

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import es.etg.dam.psp.aplicacioncambiopantalla.databinding.ActivitySegundaBinding

class Segunda : AppCompatActivity() {

    private lateinit var binding: ActivitySegundaBinding
    companion object {
        const val KEY_NOMBRE = "nombre"
        const val KEY_TELEFONO = "telefono"
        const val KEY_CIUDAD = "ciudad"

    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySegundaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val nombre = intent.getStringExtra(KEY_NOMBRE)
        val telefono = intent.getStringExtra(KEY_TELEFONO)
        val ciudad = intent.getStringExtra(KEY_CIUDAD)

        binding.etName2.text = nombre
        binding.etPhone2.text = telefono
        binding.etCity2.text = ciudad


        binding.btnBack.setOnClickListener {
            navegar()
        }
    }

    fun navegar(){
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
    }
}