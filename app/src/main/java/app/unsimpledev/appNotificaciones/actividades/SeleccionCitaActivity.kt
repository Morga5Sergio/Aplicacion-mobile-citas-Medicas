package app.unsimpledev.appNotificaciones.actividades

import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.annotation.RequiresApi
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.google.gson.Gson
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import app.unsimpledev.appNotificaciones.R
import app.unsimpledev.appNotificaciones.adaptadores.AdaptadorSeleccionCitaMedica
import app.unsimpledev.appNotificaciones.respuestasHttp.*
import app.unsimpledev.appNotificaciones.utilidades.GlobalVariables
import app.unsimpledev.appNotificaciones.utilidades.MySharedPreferences
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.util.Calendar

class SeleccionCitaActivity : AppCompatActivity() {

    private var vReciclerView : RecyclerView? = null
    private var dataListNombreDoctoresList: MutableList<String> = mutableListOf()
    private var dataListNombreIdDoctoresList: MutableList<Int> = mutableListOf()
    private var pDiaValorList: MutableList<Int> = mutableListOf()
    private var pHorarioValorListMañana: MutableList<String> = mutableListOf()
    private var pFichaMedicaLista: MutableList<Int> = mutableListOf()
    private var DiasDoctoresList: MutableList<Int> = mutableListOf()
    private var pDiaValor : Int? =null
    /*private val dataListNombreDoctoresList: MutableList<String> = mutableListOf()
    private val DiasDoctoresList: MutableList<Int> = mutableListOf()*/

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_seleccion_cita)

        val mySharedPreferences = MySharedPreferences(this)
        // Referenciar la Toolbar desde el archivo XML
        val toolbar: Toolbar = findViewById(R.id.myToolbarCitaMedica)
        val vFechaHoy : TextView = findViewById(R.id.idFechaHoy);
        // Uso

        // TODO Obtener datos de las citas medicas

        val vIdEspecialidad = intent.getStringExtra("id_especialidad")
        val vNombreEspecialidad = intent.getStringExtra("nombre_especialidad")

        mySharedPreferences.saveString("nombre_especialidad", vNombreEspecialidad.toString())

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

    @RequiresApi(Build.VERSION_CODES.O)
    private fun consultaMedicoEspecialista() {
        val scope = CoroutineScope(Dispatchers.Main) // Define el scope de las corrutinas
        var requestQueue: RequestQueue = Volley.newRequestQueue(this@SeleccionCitaActivity);
        val diaActual = obtenerDiaActual()
        scope.launch {
            // val urlEspecialidad = "http://192.168.1.211/BackProyectoDental/listaDoctorEspecialidades.php"
            //val urlEspecialidad = "http://192.168.1.211/BackProyectoDental/listaDoctorHorario.php"

            // Se tiene que sacar el Dia Habil

            val url = GlobalVariables.UriDoctorHorarioEspecialidad
            val jsonEspecialidad = JSONObject().apply { put("id", 1) }
            val dataListNombreDoctores: MutableList<String> = mutableListOf()
            //val dataListNombreDoctores: MutableList<String> = mutableListOf()

            val jsonObjectRequest = JsonObjectRequest(
                Request.Method.POST, url, jsonEspecialidad,
                { response ->
                    // Manejar la respuesta JSON array
                    val gson = Gson() // Asegúrate de tener la dependencia de Gson en tu archivo build.gradle
                    // Deserializar la respuesta JSON usando el DTO
                    // val listaDoctoresEspecialidad = gson.fromJson(response.toString(), ListaDoctoresEspecialidad::class.java)
                    val listaDoctoresEspecialidad = gson.fromJson(
                        response.toString(),
                        ListaDoctorHorario::class.java
                    )
                    // Acceder a la lista de usuarios
                    val listaDoctoresNuevo: List<DoctorHorario> = listaDoctoresEspecialidad.arrDoctorHorario

                    val fechaActual = obtenerFechaActual()
                    val año = fechaActual.year
                    val mes = fechaActual.monthValue
                    val dia = fechaActual.dayOfMonth
                    val vfechaActual = año.toString()+"-"+mes.toString()+"-"+dia;
                    /*if(vfechaActual.equals(listaDoctoresEspecialidad.fechaActual)){

                    }*/

                    // val listaDoctoresCopia: List<DoctorEspecialidades> = listaDoctoresEspecialidad.arrEspecialidades
                    //val dataListNombreDoctoresList: MutableList<String> = mutableListOf()
                    //val DiasDoctoresList: MutableList<Int> = mutableListOf()
                    Log.i("GaryMorga", " ArrayEspecialidades==> " + listaDoctoresNuevo);

                    listaDoctoresNuevo.forEachIndexed { index, doctorEspecialidades ->
                        // val vNombreDoctor = doctorEspecialidades.paterno + " "+ doctorEspecialidades.materno  +" "+ doctorEspecialidades.nombre
                        // dataListNombreDoctores.add(vNombreDoctor)
                        // TODO Aumentar el idDoctor
                        val nombreDoctor = doctorEspecialidades.nombre + " " + doctorEspecialidades.materno + " " +  doctorEspecialidades.paterno
                        dataListNombreDoctoresList.add(nombreDoctor)
                        dataListNombreIdDoctoresList.add(doctorEspecialidades.doctorId!!)
                        pDiaValorList.add(doctorEspecialidades.diaId!!.toInt())
                        Log.i("ASASAS", " ==> " + doctorEspecialidades.horaInicioMan.toString() )
                        pHorarioValorListMañana.add(doctorEspecialidades.horaInicioMan.toString())
                        pFichaMedicaLista.add(doctorEspecialidades.nroFicha!!)
                    }

                    Log.i("DatosSDSD", " ListaDoctores==> " + listaDoctoresEspecialidad )
                    // Iterar sobre los usuarios y realizar operaciones necesarias
                    vReciclerView!!.layoutManager = LinearLayoutManager(this@SeleccionCitaActivity)
                    //val dataList = listOf("Rildon Blanco", "Esther Chambi")
                    val adapter = AdaptadorSeleccionCitaMedica(dataListNombreIdDoctoresList,dataListNombreDoctoresList, pDiaValorList, pHorarioValorListMañana, listaDoctoresEspecialidad.fechaActual, pFichaMedicaLista)
                    vReciclerView!!.adapter = adapter

                    Log.i("DaTOsdF", " ==>dataListNombreDoctoresList_1" + dataListNombreDoctoresList)
                },
                { error ->
                    println("Error: ${error.message}")
                }
            )
            requestQueue.add(jsonObjectRequest);

        }
        Log.i("DaTOsdF", " ==>dataListNombreDoctoresList_pati " + dataListNombreDoctoresList)
        Log.i("DaTOsdF", " ==>DiasDoctoresList_pati " + DiasDoctoresList)
       /* Log.i("DaTOsdF", " ==>dataListNombreDoctoresList " + dataListNombreDoctoresList)
        Log.i("DaTOsdF", " ==>DiasDoctoresList " + DiasDoctoresList)*/
    }
    // Implementar cualquier acción cuando se presiona el botón de retroceso
    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun obtenerFechaActual(): LocalDate {
        return LocalDate.now()
    }
    fun obtenerDiaActual(): Int {
        val calendario = Calendar.getInstance()
        return calendario.get(Calendar.DAY_OF_MONTH)
    }

}