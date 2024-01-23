package net.simplifiedcoding.mlkitsample.actividades

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import net.simplifiedcoding.mlkitsample.R
import net.simplifiedcoding.mlkitsample.adaptadores.AdaptadorSeleccionCitaMedica

class SeleccionCitaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_seleccion_cita)

        // Referenciar la Toolbar desde el archivo XML
        val toolbar: Toolbar = findViewById(R.id.myToolbarCitaMedica)
        // Configurar la Toolbar como la Action Bar de la actividad
        setSupportActionBar(toolbar)
        // Personalizar la Action Bar según sea necesario
        supportActionBar?.apply {
            // Habilitar el botón de retroceso (si es necesario)
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)

            // Otros ajustes según sea necesario
        }

        // TODO Aplicando RecyclerView

        val recyclerView: RecyclerView = findViewById(R.id.recyclerIdficha)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // val dataList = listOf("Item 1", "Item 2", "Item 3", "Item 4", "Item 5")
        val dataList = listOf("Rildon Blanco", "Esther Chambi")
        val adapter = AdaptadorSeleccionCitaMedica(dataList)
        recyclerView.adapter = adapter
    }
    // Implementar cualquier acción cuando se presiona el botón de retroceso
    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}