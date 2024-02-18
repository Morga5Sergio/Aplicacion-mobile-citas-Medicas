package net.simplifiedcoding.mlkitsample.actividades

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import net.simplifiedcoding.mlkitsample.R

class FichaActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ficha)

        val btnRegistro: Button = findViewById(R.id.botonDescargaPdf)

        val pNombreMedico = intent.getStringExtra("nombreMedico");
        val pDia = intent.getIntExtra("dia", 0);
        val phorario = intent.getStringExtra("horario");

        Log.i("Datos ", " ==>pNombreMedico  " + pNombreMedico + " pDia " + pDia + " phorario " + phorario );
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