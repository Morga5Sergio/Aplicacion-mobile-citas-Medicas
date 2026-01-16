package app.unsimpledev.appNotificaciones.actividades
import android.content.pm.PackageManager
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.annotation.RequiresApi
import androidx.appcompat.widget.Toolbar
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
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
import org.w3c.dom.Text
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
    private var pIdEspecialidad : String?=null
    lateinit var pTextoVal: TextView
    val apiLevel = android.os.Build.VERSION.SDK_INT
    public  val REQUEST_CODE = 2
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_seleccion_cita)

        val mySharedPreferences = MySharedPreferences(this)
        // Referenciar la Toolbar desde el archivo XML
        val toolbar: Toolbar = findViewById(R.id.myToolbarCitaMedica)
        val vFechaHoy : TextView = findViewById(R.id.idFechaHoy)
        pTextoVal = findViewById(R.id.idSinDatos)


        // Uso

        // TODO Obtener datos de las citas medicas

        pIdEspecialidad = intent.getStringExtra("id_especialidad")
        val vNombreEspecialidad = intent.getStringExtra("nombre_especialidad")

        mySharedPreferences.saveString("nombre_especialidad", vNombreEspecialidad.toString())

        Log.i("DatoEspeci", " Morga ===> " + pIdEspecialidad );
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

        consultaMedicoEspecialista(pIdEspecialidad)

        if (apiLevel >= 33) {
            obtenerPermiso33() // Falta realizar
        }/* else {
            obtenerPermisosOtros()
        }*/

        // val dataList = listOf("Item 1", "Item 2", "Item 3", "Item 4", "Item 5")
        /*if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            if (!Environment.isExternalStorageManager()) {
                val intent = Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION)
                startActivity(intent)
            }
        }
        permisoAlamcenamiento()*/
    }

    fun obtenerPermiso33(): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.READ_EXTERNAL_STORAGE
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(
                        android.Manifest.permission.READ_EXTERNAL_STORAGE,
                        android.Manifest.permission.WRITE_EXTERNAL_STORAGE
                    ),
                    33
                )
                //redireccionarCarpetaUno();
                true
            } else {
                ActivityCompat.requestPermissions(
                    this,
                    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.R) {
                        arrayOf(android.Manifest.permission.WRITE_EXTERNAL_STORAGE)
                    } else {
                        arrayOf(android.Manifest.permission.MANAGE_EXTERNAL_STORAGE)
                    },
                    1
                )
                false
            }
        } else {
            //redireccionarCarpeta()
            true
        }
    }
    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    fun permisoAlamcenamiento(){
        val permissions = arrayOf(android.Manifest.permission.READ_MEDIA_IMAGES, android.Manifest.permission.READ_MEDIA_VIDEO)

        if (ContextCompat.checkSelfPermission(this, permissions[0]) != PackageManager.PERMISSION_GRANTED ||
            ContextCompat.checkSelfPermission(this, permissions[1]) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(this, permissions, REQUEST_CODE)
        }
        //ActivityCompat.requestPermissions(this, permissions, REQUEST_CODE)
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        if (requestCode == REQUEST_CODE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Permiso concedido, puedes acceder a los archivos
            } else {
                // Permiso denegado, muestra un mensaje al usuario
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun consultaMedicoEspecialista(idEspecialidad: String?) {
        val scope = CoroutineScope(Dispatchers.Main) // Define el scope de las corrutinas
        var requestQueue: RequestQueue = Volley.newRequestQueue(this@SeleccionCitaActivity);
        val diaActual = obtenerDiaActual()
        scope.launch {
            Log.i("idEspecialdad", " ==>Especialidad_Gary_ver==> " + idEspecialidad!!.toInt() )
            val jsonEspecialidad = JSONObject().apply { put("id", idEspecialidad.toInt()) }

            val jsonObjectRequest = JsonObjectRequest(
                Request.Method.POST, GlobalVariables.UriDoctorHorarioEspecialidad, jsonEspecialidad,
                { response ->
                    Log.i("DatosEncontrado", " Datos Sergiodsd ==> " +  response)
                    // Manejar la respuesta JSON array
                    val gson = Gson() // Asegúrate de tener la dependencia de Gson en tu archivo build.gradle
                    // Deserializar la respuesta JSON usando el DTO
                    // val listaDoctoresEspecialidad = gson.fromJson(response.toString(), ListaDoctoresEspecialidad::class.java)
                    val listaDoctoresEspecialidad = gson.fromJson(response.toString(), ListaDoctorHorario::class.java)
                    // Respuesta Vacia =>  {"longitud":"0","arrDoctorHorario":[],"fechaActual":"2024-12-10"}
                    if(listaDoctoresEspecialidad.longitud > 0){
                        pTextoVal.visibility = View.GONE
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
                    }else {
                        pTextoVal.visibility = View.VISIBLE
                    }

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