package app.unsimpledev.appNotificaciones.actividades

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.MenuItem
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import app.unsimpledev.appNotificaciones.R
import app.unsimpledev.appNotificaciones.adaptadores.AdaptadorSeguimiento
import app.unsimpledev.appNotificaciones.dialogo.DialogoGrabarSeguimiento
import app.unsimpledev.appNotificaciones.respuestasHttp.SeguimientoPacienteResponse
import app.unsimpledev.appNotificaciones.utilidades.GlobalVariables
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.google.gson.Gson
import org.json.JSONObject

class SeguimientoPaciente : AppCompatActivity() {
    private var nombrePaciente: String? = null
    private var nombreDoctor: String? = null
    private var vIdCitaMedica: Int? = null
    private var vIdPaciente: Int? = null
    private var vIdDoctor: Int? = null
    private  var vRecyclerViewLista: RecyclerView? = null
    private  var vButtonSeguimiento: Button? = null
    private lateinit var requestQueue: RequestQueue

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_seguimiento_paciente)
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        // Habilitar el botón de retroceso
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        vIdCitaMedica = intent.getIntExtra("idCitaMedica",0)
        vIdPaciente = intent.getIntExtra("idPaciente",0)
        vIdDoctor = intent.getIntExtra("idDoctor",0)
        nombrePaciente = intent.getStringExtra("nombrePaciente")
        nombreDoctor = intent.getStringExtra("nombreDoctor")
        vRecyclerViewLista = findViewById(R.id.idReciclerSeguimientoPaciente)
        vButtonSeguimiento = findViewById(R.id.idbtnSeguimiento)


        vButtonSeguimiento!!.setOnClickListener {
            DialogoGrabarSeguimiento(vIdCitaMedica,vIdPaciente,vIdDoctor, DialogoGrabarSeguimiento.OnClickAceptar{
                    swTransaccion: Boolean ->
                    if(swTransaccion){
                        cargaDedatos()
                    }else {

                    }
                Log.i("DAtos ", "Datos")
            }).show(supportFragmentManager, "tag_tu_dialog_fragment")
        }

        cargaDedatos()
        /*val layoutManagerVertical  = LinearLayoutManager(this)
        requestQueue = Volley.newRequestQueue(this);
        Log.i("GaryMOrga", " Nombre ==>" + nombrePaciente)
        Log.i("GaryMOrga", " nombreDoctor" + nombreDoctor)

        val jsonHistorialCita = JSONObject().apply {
            put("id_cita_medica", vIdCitaMedica)
        }
        val arraListItem: MutableList<Int> = mutableListOf()
        val arrListFecha: MutableList<String> = mutableListOf()
        val arrListDescripcion: MutableList<String> = mutableListOf()
        val jsonObjectRequest = JsonObjectRequest(
            Request.Method.POST, GlobalVariables.UriSeguimientoCitaMedica, jsonHistorialCita,
            { response ->
                Log.i("GaryMorgaLiuca", " respuesta del pago " + response );
                val gson = Gson() // Asegúrate de tener la dependencia de Gson en tu archivo build.gradle
                val vResponse = gson.fromJson(response.toString(), SeguimientoPacienteResponse::class.java)
                if(vResponse.longitud > 0){
                    vResponse.arrSeguimiento_citaMedica.forEachIndexed{index, seguimientoPaciente ->
                        arraListItem.add(index+1)
                        arrListFecha.add(seguimientoPaciente.fecha!!)
                        arrListDescripcion.add(seguimientoPaciente.descripcion!!)
                    }

                    layoutManagerVertical.orientation = LinearLayoutManager.VERTICAL
                    vRecyclerViewLista!!.layoutManager = layoutManagerVertical
                    // Crea tu adaptador
                    val adapter = AdaptadorSeguimiento(arraListItem, arrListFecha,arrListDescripcion)
                    // Asigna el adaptador al RecyclerView
                    vRecyclerViewLista!!.adapter = adapter
                }else {
                    Toast.makeText(this, "No existe elementos " , Toast.LENGTH_SHORT).show()
                }
            }, { error ->
                println("Error: ${error.message}")
            }
        )
        requestQueue.add(jsonObjectRequest);*/


    }

    fun cargaDedatos(){
        val layoutManagerVertical  = LinearLayoutManager(this)
        requestQueue = Volley.newRequestQueue(this);
        Log.i("GaryMOrga", " Nombre ==>" + nombrePaciente)
        Log.i("GaryMOrga", " nombreDoctor" + nombreDoctor)

        val jsonHistorialCita = JSONObject().apply {
            put("id_cita_medica", vIdCitaMedica)
        }
        val arraListItem: MutableList<Int> = mutableListOf()
        val arrListFecha: MutableList<String> = mutableListOf()
        val arrListDescripcion: MutableList<String> = mutableListOf()
        val jsonObjectRequest = JsonObjectRequest(
            Request.Method.POST, GlobalVariables.UriSeguimientoCitaMedica, jsonHistorialCita,
            { response ->
                Log.i("GaryMorgaLiuca", " respuesta del pago " + response );
                val gson = Gson() // Asegúrate de tener la dependencia de Gson en tu archivo build.gradle
                val vResponse = gson.fromJson(response.toString(), SeguimientoPacienteResponse::class.java)
                if(vResponse.longitud > 0){
                    vResponse.arrSeguimiento_citaMedica.forEachIndexed{index, seguimientoPaciente ->
                        arraListItem.add(index+1)
                        arrListFecha.add(seguimientoPaciente.fecha!!)
                        arrListDescripcion.add(seguimientoPaciente.descripcion!!)
                    }

                    layoutManagerVertical.orientation = LinearLayoutManager.VERTICAL
                    vRecyclerViewLista!!.layoutManager = layoutManagerVertical
                    // Crea tu adaptador
                    val adapter = AdaptadorSeguimiento(arraListItem, arrListFecha,arrListDescripcion)
                    // Asigna el adaptador al RecyclerView
                    vRecyclerViewLista!!.adapter = adapter
                }else {
                    Toast.makeText(this, "No existe elementos " , Toast.LENGTH_SHORT).show()
                }
            }, { error ->
                println("Error: ${error.message}")
            }
        )
        requestQueue.add(jsonObjectRequest);

    }


    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                // Acción al presionar el botón de retroceso
                onBackPressed()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

}