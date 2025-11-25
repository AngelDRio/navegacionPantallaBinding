package es.etg.dam.psp.aplicacioncambiopantalla

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import es.etg.dam.psp.aplicacioncambiopantalla.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    companion object {
        const val KEY_NOMBRE = "nombre"
        const val KEY_TELEFONO = "telefono"
        const val KEY_CIUDAD = "ciudad"

    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnNext.setOnClickListener {
            navegar()
        }
    }
    fun navegar(){

        val intent = Intent(this, Segunda::class.java)

        intent.putExtra(KEY_NOMBRE, binding.etName.text.toString())
        intent.putExtra(KEY_TELEFONO, binding.etPhone.text.toString())
        intent.putExtra(KEY_CIUDAD, binding.etCity.text.toString())

        startActivity(intent)
    }
}