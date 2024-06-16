package app.unsimpledev.appNotificaciones

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Environment
import androidx.appcompat.app.AlertDialog
import app.unsimpledev.appNotificaciones.databinding.ActivityPdfVistaBinding
import java.io.File

class PdfVista : AppCompatActivity() {

    private lateinit var binding: ActivityPdfVistaBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding =  ActivityPdfVistaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val file = File(Environment.getExternalStorageDirectory(), "Archivo.pdf")
        binding.vistaPdf.fromFile(file)
        binding.vistaPdf.isZoomEnabled = true
        binding.vistaPdf.show()
    }

    override fun onBackPressed() {
        // Aquí puedes manejar el evento del botón "Atrás".
        // Por ejemplo, mostrar un diálogo de confirmación.
        // TODO Ir al MenuPrincial



        val dialog = AlertDialog.Builder(this)
            .setTitle("Salir")
            .setMessage("¿Usted ya saco una Ficha Medica, Desea salir de la App?")
            .setPositiveButton("Sí") { _, _ ->
                // Si el usuario confirma, puedes llamar a super.onBackPressed()
                // para que se comporte como normalmente lo haría.
                super.onBackPressed()
                // Crear un Intent para ir a SecondActivity
                val intent = Intent(this, MainActivity::class.java)
                // Agregar banderas para limpiar la pila de actividades
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                // Iniciar la actividad con el Intent
                startActivity(intent)

            }
            .setNegativeButton("No", null)
            .create()

        dialog.show()
    }
}