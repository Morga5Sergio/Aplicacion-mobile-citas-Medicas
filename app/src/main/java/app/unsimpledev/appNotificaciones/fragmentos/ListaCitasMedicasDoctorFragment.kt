package app.unsimpledev.appNotificaciones.fragmentos

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import app.unsimpledev.appNotificaciones.ObjetoClases.Paciente
import app.unsimpledev.appNotificaciones.R
import app.unsimpledev.appNotificaciones.adaptadores.AdaptadorHistorialMedico
import app.unsimpledev.appNotificaciones.respuestasHttp.Doctor
import app.unsimpledev.appNotificaciones.respuestasHttp.HistorialCitasMedicasDoctorResponse
import app.unsimpledev.appNotificaciones.respuestasHttp.HistorialCitasMedicasResponse
import app.unsimpledev.appNotificaciones.respuestasHttp.ListaPacientesDoctor
import app.unsimpledev.appNotificaciones.utilidades.GlobalVariables
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.Response
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.google.gson.Gson
import org.json.JSONObject

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [ListaCitasMedicasDoctorFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class ListaCitasMedicasDoctorFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var vIdPersonaIdDoctor: Int? = null
    private var vDoctorId: Int? = null
    private lateinit var requestQueue: RequestQueue
    private  var vRecyclerViewLista: RecyclerView? = null
    private lateinit var spinner: Spinner
    private lateinit var vTextVisi: TextView
    private lateinit var listaNombre: MutableList<String>
    private lateinit var listaPaciente: MutableList<Paciente>
    private lateinit var listaIdPersona: MutableList<Int>
    private lateinit var listaIdPaciente: MutableList<Int>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view  = inflater.inflate(R.layout.fragment_lista_citas_medicas_doctor, container, false)

        val usuarioRecibido = arguments?.getParcelable<Doctor>("DatosDoctor")
        vIdPersonaIdDoctor = usuarioRecibido!!.persona_id!!.toInt()
        vDoctorId = usuarioRecibido!!.doctor_Id!!.toInt()
        requestQueue = Volley.newRequestQueue(context);
        spinner = view.findViewById(R.id.spinner_paciente)
        vTextVisi = view.findViewById(R.id.idVisiVility)
        Log.i("DatosRecibidos", " usuarioRecibido===> " + usuarioRecibido)
        listarPacientesDoctor()

        vRecyclerViewLista = view.findViewById(R.id.idReciclerHistorialDoctor)


        return view
    }

    private fun listarPacientesDoctor(){
        listaNombre = mutableListOf()
        listaPaciente = mutableListOf()
        listaIdPersona = mutableListOf()
        listaIdPaciente = mutableListOf()

        val jsonObjectRequest = JsonObjectRequest(
            Request.Method.GET, GlobalVariables.UriListaPacientesDoctor, null,{
                    response ->
                val gson = Gson() // Asegúrate de tener la dependencia de Gson en tu archivo build.gradle
                val vEspecialidades = gson.fromJson(response.toString(), ListaPacientesDoctor::class.java)
                Log.i("ListaSergio", " ===>Lista de Especialidades ==> " + vEspecialidades );
                listaNombre.add("Seleccione Paciente")
                listaIdPersona.add(0)
                listaIdPaciente.add(0)
                vEspecialidades.arrListaPacientesDoctor.forEachIndexed { index, listaPacientes ->
                    var nombrePaciente = listaPacientes.paterno + " " + listaPacientes.materno + " " + listaPacientes.nombre
                    listaNombre.add(nombrePaciente)
                    listaIdPersona.add(listaPacientes.idPersona!!)
                    listaIdPaciente.add(listaPacientes.id!!)
                    listaPaciente.add(Paciente(nombrePaciente,listaPacientes.idPersona!!,listaPacientes.id!!))
                }
                Log.i("ListaSergio", " ===>Lista de Especialidades ==> " + listaNombre );

                val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, listaNombre)
                spinner.adapter = adapter
                spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                    override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                        val selectedItem = parent?.getItemAtPosition(position).toString()
                        // Log.i("GaryMOrgaS", " Datos prueba ==> " + selectedItem  +" posicion DF "+  position);
                        Log.i("ListaPacientes" , " AAAA==> " + listaPaciente)
                        Log.i("ListaPacientes" , " listaIdPersona " + listaIdPersona[position])
                        // TODO Me quede Aqui
                        // Log.i("ListaPacienteObjeto" , " AAAA==> "  + listaPaciente[position].nombre + " Identificadod " + listaPaciente[position].idPaciente)
                        // Log.i("posicionID", "  ==>IdPersona ==> "  + listaIdPersona[position])

                        listDatosRecycler(listaIdPaciente[position] )



                    }
                    override fun onNothingSelected(parent: AdapterView<*>?) {
                        // Acción a realizar cuando no se selecciona nada
                    }
                }

            },
            Response.ErrorListener { error ->
                // Handle error
                Log.e("Error", "Error occurred", error)
            }
        )
        requestQueue.add(jsonObjectRequest)
    }
    /**
    * @author GaryMorga
    * */
    fun listDatosRecycler(vPositionIdPaciente: Int ){
        //copiaIdPersona = listaIdPersona[position];
        Log.i("DatosPrueba", " ==> => listaIdPaciente[position] " + vPositionIdPaciente );
        Log.i("DatosPrueba", " ==> vIdPersonaIdDoctor " + vIdPersonaIdDoctor );
        // TODO  Datos del Recycler View
        val layoutManagerVertical  = LinearLayoutManager(requireContext())
        requestQueue = Volley.newRequestQueue(context);
        val jsonHistorialCita = JSONObject().apply {
            put("id_paciente", vPositionIdPaciente)
            put("id_persona_doctor", vIdPersonaIdDoctor)
        }
        val arraListIdCitaMedica: MutableList<Int> = mutableListOf()
        val arraListItem: MutableList<Int> = mutableListOf()
        val arrListNroFicha: MutableList<Int> = mutableListOf()
        val arrListEspecialidad: MutableList<String> = mutableListOf()
        val arrListNombreMedico: MutableList<String> = mutableListOf()
        val arrListaFecha: MutableList<String> = mutableListOf()

        val jsonObjectRequest = JsonObjectRequest(
            Request.Method.POST, GlobalVariables.UriHistorialCitasMedicasDoctor, jsonHistorialCita,
            { response ->
                Log.i("GaryMorgaLiuca", " respuesta del pago " + response );
                val gson = Gson() // Asegúrate de tener la dependencia de Gson en tu archivo build.gradle
                val vResponse = gson.fromJson(response.toString(), HistorialCitasMedicasDoctorResponse::class.java)
                Log.i("GAryMorga", "  Respuesta ==> "  + vResponse);
                if(vResponse.longitud != 0 ){
                    vTextVisi.visibility = View.GONE
                    vResponse.arrListaCitaMedica.forEachIndexed{index , listaHistorial ->
                        arraListItem.add(index+1)
                        arraListIdCitaMedica.add(listaHistorial.id_cita_medica!!)
                        arrListNroFicha.add(listaHistorial.nro_ficha_medica!!)
                        arrListEspecialidad.add(listaHistorial.nombre_especialidad!!)
                        arrListNombreMedico.add(listaHistorial.paterno!!+ " " + listaHistorial.paterno!!+ " " + listaHistorial.materno )
                        arrListaFecha.add(listaHistorial.fecha!!)
                    }

                    layoutManagerVertical.orientation = LinearLayoutManager.VERTICAL
                    vRecyclerViewLista!!.layoutManager = layoutManagerVertical
                    // Crea tu adaptador
                    val adapter = AdaptadorHistorialMedico(arraListItem, arrListNroFicha, arrListEspecialidad,arrListNombreMedico, arrListaFecha,arraListIdCitaMedica, vDoctorId!!, vPositionIdPaciente)
                    // Asigna el adaptador al RecyclerView
                    vRecyclerViewLista!!.adapter = adapter
                    requestQueue = Volley.newRequestQueue(requireContext())

                    /*if(vResponse.transaccion){
                        vEditTextMontoPagado.setText("")
                        vEditTextACuenta.setText("")
                        vEditTextDebe!!.setText("")
                        dFecha!!.setText("")
                        val snackbar2 = Snackbar.make(view, "El registro se relazo con exito", 1500)
                        snackbar2.show()
                        // TODO Mostrar los datos de las pruebas de control de como debe realizar.
                        //
                        cargarDatosNuevos(view);
                        // Ocultar Y mostra registro realizado con exito
                    }*/
                }else {
                    val adapter = AdaptadorHistorialMedico(arraListItem, arrListNroFicha, arrListEspecialidad,arrListNombreMedico, arrListaFecha,arraListIdCitaMedica, vDoctorId!!, vPositionIdPaciente)
                    // Asigna el adaptador al RecyclerView
                    vRecyclerViewLista!!.adapter = adapter
                    adapter.clearData()
                    vTextVisi.visibility = View.VISIBLE
                }

            }, { error ->
                println("Error: ${error.message}")
            }
        )

        requestQueue.add(jsonObjectRequest);
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment ListaCitasMedicasDoctorFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            ListaCitasMedicasDoctorFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}