package net.simplifiedcoding.mlkitsample.actividades

import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.core.content.ContentProviderCompat
import net.simplifiedcoding.mlkitsample.R

class FichaActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ficha)

        val btnRegistro: Button = findViewById(R.id.botonDescargaPdf)

        btnRegistro.setOnClickListener{
            mostrarToast("La descarga del PDF se hizo correctamente")
        }

    }

    private fun mostrarToast(mensaje: String) {
        // Obtener el contexto del fragmento (puede ser 'requireContext()' o 'context')
        // val context: Context = ContentProviderCompat.requireContext()

        // Crear y mostrar el Toast
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }
}