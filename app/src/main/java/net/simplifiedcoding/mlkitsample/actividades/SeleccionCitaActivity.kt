package net.simplifiedcoding.mlkitsample.actividades

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.google.gson.Gson
import net.simplifiedcoding.mlkitsample.R
import net.simplifiedcoding.mlkitsample.adaptadores.AdaptadorSeleccionCitaMedica
import net.simplifiedcoding.mlkitsample.respuestasHttp.DoctorEspecialidades
import net.simplifiedcoding.mlkitsample.respuestasHttp.ListaDoctoresEspecialidad
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Calendar

class SeleccionCitaActivity : AppCompatActivity() {

    private var vReciclerView : RecyclerView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_seleccion_cita)

        // Referenciar la Toolbar desde el archivo XML
        val toolbar: Toolbar = findViewById(R.id.myToolbarCitaMedica)
        val vFechaHoy : TextView = findViewById(R.id.idFechaHoy);
        // TODO Obtener datos de las citas medicas

        val vIdEspecialidad = intent.getStringExtra("id_especialidad");
        Log.i("DatoEspeci", " Morga ===> " + vIdEspecialidad );
        // TODO Se tiene que encontrar a todos los doctores con la especialidad dada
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
        val calendar = Calendar.getInstance()
        val dateFormat = SimpleDateFormat("dd/MM/yyyy")
        val fechaHoy = dateFormat.format(calendar.time)
        vFechaHoy.setText(fechaHoy.toString())
        vReciclerView = findViewById(R.id.recyclerIdficha)

        //vReciclerView!!.layoutManager = LinearLayoutManager(this)

        consultaMedicoEspecialista()
        // val dataList = listOf("Item 1", "Item 2", "Item 3", "Item 4", "Item 5")

    }

    private fun consultaMedicoEspecialista(){
        var requestQueue: RequestQueue = Volley.newRequestQueue(this);
        val url = "http://192.168.1.210/BackProyectoDental/listaDoctorEspecialidades.php"
        val jsonUsuario = JSONObject().apply { put("id", 1) }
        val dataListNombreDoctores: MutableList<String> = mutableListOf()
        //val dataListNombreDoctores: MutableList<String> = mutableListOf()
        val jsonObjectRequest = JsonObjectRequest(
            Request.Method.POST, url, jsonUsuario,
            { response ->
                // Manejar la respuesta JSON array
                val gson = Gson() // Asegúrate de tener la dependencia de Gson en tu archivo build.gradle
                // Deserializar la respuesta JSON usando el DTO
                val listaDoctoresEspecialidad = gson.fromJson(response.toString(), ListaDoctoresEspecialidad::class.java)
                // Acceder a la lista de usuarios
                val listaDoctores: List<DoctorEspecialidades> = listaDoctoresEspecialidad.arrEspecialidades

                listaDoctores.forEachIndexed { index, doctorEspecialidades ->
                    val vNombreDoctor = doctorEspecialidades.paterno + " "+ doctorEspecialidades.materno  +" "+ doctorEspecialidades.nombre

                    dataListNombreDoctores.add(vNombreDoctor)
                }

                Log.i("DatosSDSD", " ListaDoctores==> " + listaDoctoresEspecialidad )
                // Iterar sobre los usuarios y realizar operaciones necesarias

                vReciclerView!!.layoutManager = LinearLayoutManager(this)
                //val dataList = listOf("Rildon Blanco", "Esther Chambi")
                val adapter = AdaptadorSeleccionCitaMedica(dataListNombreDoctores)
                vReciclerView!!.adapter = adapter

            },
            { error ->
                println("Error: ${error.message}")
            }
        )
        requestQueue.add(jsonObjectRequest);
    }
    // Implementar cualquier acción cuando se presiona el botón de retroceso
    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}