package app.unsimpledev.appNotificaciones.fragmentos

import Usuario
import android.annotation.SuppressLint
import android.graphics.Typeface
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import app.unsimpledev.appNotificaciones.R
import app.unsimpledev.appNotificaciones.adaptadores.AdaptadorHistorialMedico
import app.unsimpledev.appNotificaciones.adaptadores.AdaptadorPagoCuota
import app.unsimpledev.appNotificaciones.adaptadores.Adaptadorpagos
import app.unsimpledev.appNotificaciones.respuestasHttp.ListaEspecialidadesDoctorResponse
import app.unsimpledev.appNotificaciones.respuestasHttp.SeleccionaSiHayPago
import app.unsimpledev.appNotificaciones.respuestasHttp.listaDoctoresResponse
import app.unsimpledev.appNotificaciones.utilidades.GlobalVariables
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.Response
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.google.android.material.snackbar.Snackbar
import com.google.gson.Gson
import org.json.JSONObject

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [SeguimientoPagosFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class SeguimientoPagosFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null
    private lateinit var spinerEspecialidad: Spinner
    private lateinit var spinerDoctor: Spinner

    private lateinit var listaEspecialidades: MutableList<String>
    private lateinit var idListaEspecialidades: MutableList<Int>
    private lateinit var idListaPersonaDoctorCopia: MutableList<Int>
    private lateinit var idListaPersonaDoctor: MutableList<Int>
    private lateinit var idListaPersonaDoctorId: MutableList<Int>
    private lateinit var listaDoctores: MutableList<String>
    private lateinit var requestQueue: RequestQueue
    private var copiaIdPersonaDoctor: Int? = null
    private var copiaIdEspecialidad: Int? = null
    private var copiaIdEspcialidad: Int? = null
    private var copiaIdPersonaDoctorId: Int? = null
    private var pIdPersona: Int? = null
    private var textViewMontoTotal: TextView? = null;
    private var textViewACuenta: TextView? = null;
    private var textViewDebe: TextView? = null;
    private var recyclerView: RecyclerView? = null;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_seguimiento_pagos, container, false)
        requestQueue = Volley.newRequestQueue(context);
        val languages = resources.getStringArray(R.array.Languages)
        spinerDoctor = view.findViewById(R.id.spinner_doctor)
        spinerEspecialidad = view.findViewById(R.id.spinner_especialidad)
        recyclerView = view.findViewById(R.id.idReciclerPagos)
        textViewMontoTotal = view.findViewById(R.id.idMontoTotal)
        textViewACuenta = view.findViewById(R.id.idAcuenta)
        textViewDebe = view.findViewById(R.id.idDebe)
        val usuarioRecibido = arguments?.getParcelable<Usuario>("DatosActu")

        Log.i("morga_SSS", " ====> " + usuarioRecibido);
        pIdPersona = usuarioRecibido!!.id_persona!!.toInt();
        // Crear un ArrayAdapter usando el array de opciones y un diseño predefinido
        /*val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, languages)
        // Especificar el diseño para mostrar las opciones (opcional)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        // Asignar el adaptador al Spinner
        spinerEspecialidad.adapter = adapter*/
        listaDoctores(view)

        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        val arrItem = ArrayList<String>()
        val arrNroFicha = ArrayList<String>()
        val arrNombreAFILIADO = ArrayList<String>()


        arrItem.add("1")
        arrNroFicha.add("10/02/2023")
        arrNombreAFILIADO.add("100")

        arrItem.add("2")
        arrNroFicha.add("20/02/2023")
        arrNombreAFILIADO.add("200")


        /*val recyclerView: RecyclerView = view.findViewById(R.id.idReciclerPagos)

        val layoutManagerVertical  = LinearLayoutManager(requireContext())
        layoutManagerVertical.orientation = LinearLayoutManager.VERTICAL
        recyclerView.layoutManager = layoutManagerVertical

        val adapter = Adaptadorpagos(arrItem, arrNroFicha, arrNombreAFILIADO)
        // Asigna el adaptador al RecyclerView
        recyclerView.adapter = adapter*/
    }





    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment SeguimientoPagosFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            SeguimientoPagosFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }

    private fun listaDoctores(viewP: View ){
        listaEspecialidades = mutableListOf()
        idListaPersonaDoctor = mutableListOf()
        idListaPersonaDoctorId = mutableListOf()
        idListaPersonaDoctorCopia = mutableListOf()
        listaDoctores = mutableListOf()
        val jsonObjectRequest = JsonObjectRequest(
            Request.Method.GET, GlobalVariables.UriListaDoctor, null,
            { response ->
                val gson = Gson() // Asegúrate de tener la dependencia de Gson en tu archivo build.gradle
                val vlistaDoctores = gson.fromJson(response.toString(), listaDoctoresResponse::class.java)
                /* DATOS Obtenidos -> 1 Cirugia Oral
                                      2 Ortodoncia
                                      3 Periodoncia
                  * */
                if(vlistaDoctores.longitud  > 0) {
                    listaDoctores.add("Selec.. Doctor")
                    idListaPersonaDoctorCopia.add(0)
                    //idListaPersonaDoctorId.add(0)
                    vlistaDoctores.arrListaNombreDoctor.forEachIndexed { index, nombreDoctor ->
                        listaDoctores.add(nombreDoctor + "")
                        idListaPersonaDoctorCopia.add(vlistaDoctores.arrListaIdDoctor[index])
                    }
                    val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, listaDoctores)
                    spinerDoctor.adapter = adapter
                    spinerDoctor.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                        override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                            val selectedItem = parent?.getItemAtPosition(position).toString()
                            Log.i("GaryMOrgaS", " Datos prueba ==> " + selectedItem  +" posicion DF "+  position);
                            Log.i("GaryMOrgaS", " pIdPersona " + pIdPersona );

                            copiaIdPersonaDoctor = idListaPersonaDoctorCopia[position]
                            // copiaIdEspcialidad =

                            if(copiaIdPersonaDoctor == null){
                                copiaIdPersonaDoctor = 0
                            }
                            if(copiaIdEspcialidad == null){
                                copiaIdEspcialidad = 0
                            }


                            listaEspecialidadesFunction(viewP)



                        }

                        override fun onNothingSelected(parent: AdapterView<*>?) {
                            TODO("Not yet implemented")
                        }
                    }

                    Log.i("GarMorga", " ===>listaDoctores " + listaDoctores + " ==>idListaPersonaDoctor " + idListaPersonaDoctor )
                }else {
                    val snackbar2 = Snackbar.make(viewP, "No se pudo actualizar los datos", 1500)
                    snackbar2.show()
                }
            },
            Response.ErrorListener { error ->
                // Handle error
                Log.e("Error", "Error occurred", error)
            }
        )
        requestQueue.add(jsonObjectRequest)
    }

    private fun listaEspecialidadesFunction(view: View ){
        listaEspecialidades = mutableListOf()
        idListaPersonaDoctor = mutableListOf()
        idListaPersonaDoctorId = mutableListOf()
        idListaEspecialidades = mutableListOf()
        val jsonUsuario = JSONObject().apply {
            put("id_persona", copiaIdPersonaDoctor!!.toInt())
        }
        Log.i("DatosDoctor__", " ==>Entra_ Aqui " )
        GlobalVariables.UriListaEspecialidadesIdDoctor
        val jsonObjectRequest = JsonObjectRequest(
            Request.Method.POST, GlobalVariables.UriListaEspecialidadesIdDoctor, jsonUsuario,
            { response ->
                // Manejar la respuesta JSON array
                val gson = Gson() // Asegúrate de tener la dependencia de Gson en tu archivo build.gradle
                // Deserializar la respuesta JSON usando el DTO

                val usuarioResponse = gson.fromJson(response.toString(), ListaEspecialidadesDoctorResponse::class.java)
                // Acceder a la lista de usuarios
                // val usuarios: List<Usuario> = usuarioResponse.arrUsuario
                // Iterar sobre los usuarios y realizar operaciones necesarias
                if(usuarioResponse.longitud > 0){
                    listaEspecialidades.add("Seleccione Especialidad")
                    idListaEspecialidades.add(0)
                    //idListaPersonaDoctorId.add(0)
                    usuarioResponse.arrListEspecialidades.forEachIndexed{ index, especialidad ->
                        listaEspecialidades.add(especialidad.nombreEspecialidad+"")
                        idListaEspecialidades.add(especialidad.idEspecialidad!!)
                        // idListaPersonaDoctorId.add(especialidad.doctorId!!)
                    }

                    val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, listaEspecialidades)
                    spinerEspecialidad.adapter = adapter
                    spinerEspecialidad.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                        override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                            val selectedItem = parent?.getItemAtPosition(position).toString()
                            Log.i("GaryMOrgaS", " Datos prueba ==> " + selectedItem  +" posicion DF "+  position);
                            // Log.i("GaryMOrgaS", " copiaIdPersona " + copiaIdPersona);

                            copiaIdEspecialidad = idListaEspecialidades[position]
                            //copiaIdPersonaDoctorId = idListaPersonaDoctorId[position]
                            Log.i("GaryMOrgaS", " Especialidades => copiaIdPersonaDoctor " + copiaIdPersonaDoctor);


                            if(copiaIdEspecialidad == null){
                                copiaIdEspecialidad = 0
                            }
                        Log.i("GaryMOrgaS", " pIdPersona ==> " + pIdPersona  +" copiaIdPersonaDoctor==> "+  copiaIdPersonaDoctor + " id_especialidad " + copiaIdEspecialidad);
                            val jsonDoctorAndEspcialidad = JSONObject().apply {
                                put("id_persona_paciente", pIdPersona!!.toInt())
                                put("id_persona_doctor", copiaIdPersonaDoctor!!.toInt())
                                put("id_especialidad", copiaIdEspecialidad!!.toInt())
                            }

                            val jsonObjectRequest = JsonObjectRequest(
                                Request.Method.POST, GlobalVariables.UriListaPagoPaciente, jsonDoctorAndEspcialidad,
                                { response ->
                                    Log.i("DatosSiHayPago", " datosSiHayPago=>Especialidades==> " + response);
                                    val pagoResponse = gson.fromJson(response.toString(), SeleccionaSiHayPago::class.java)
                                    Log.i("DatosSiHayPago", " datosSiHayPago=>Especialidades==> " + pagoResponse);

                                    recyclerView!!.visibility =  View.VISIBLE
                                    // TODO preparar el Array list
                                    val dataListACuenta: MutableList<String> = mutableListOf()
                                    val dataListDebe: MutableList<String> = mutableListOf()
                                    val dataListFecha: MutableList<String> = mutableListOf()

                                    pagoResponse.arrListPagopaciente.forEachIndexed{index, listaPago ->
                                        // copiaIdPago =  listaPago.idPago
                                        dataListACuenta.add(listaPago.aCuenta!!)
                                        dataListDebe.add(listaPago.debe!!)
                                        dataListFecha.add(listaPago.fechaPagoDebe!!)
                                        /*vTotalPago.text = "    TOTAL: " + listaPago.monto
                                        vTotalPago.setTypeface(null, Typeface.BOLD)*/
                                    }
                                    val layoutManagerVertical  = LinearLayoutManager(requireContext())
                                    layoutManagerVertical.orientation = LinearLayoutManager.VERTICAL
                                    recyclerView!!.layoutManager = layoutManagerVertical

                                    val adapter = AdaptadorPagoCuota(dataListACuenta,dataListDebe, dataListFecha)
                                    recyclerView!!.adapter = adapter
                                    if(pagoResponse.longitud > 0){
                                        textViewMontoTotal!!.setText("Monto Total: " + pagoResponse.arrListPagopaciente[0].monto)
                                        textViewACuenta!!.setText("A cuenta: " + pagoResponse.sumaACuenta)
                                        val pDeve = pagoResponse.arrListPagopaciente[0].monto!!.toDouble() - pagoResponse.sumaACuenta.toDouble()
                                        textViewDebe!!.setText("Debe: " + pDeve)
                                    }else {
                                        textViewMontoTotal!!.setText("Monto Total: ");
                                    }
                                },
                                { error ->
                                    println("Error: ${error.message}")
                                }
                            )
                            requestQueue.add(jsonObjectRequest);
                            // TODO Hasta Aqui

                        }
                        override fun onNothingSelected(parent: AdapterView<*>?) {
                            // Acción a realizar cuando no se selecciona nada
                            Log.i("SeleccionMNada", " Especialidades => copiaIdPersonaDoctor " + copiaIdPersonaDoctor);
                        }
                    }
                    val snackbar2 = Snackbar.make(view , "Los Datos se actualizaron exitosamente", 1500)
                    snackbar2.show()
                }else {
                    val snackbar2 = Snackbar.make(view, "No se pudo actualizar los datos", 1500)
                    snackbar2.show()
                }
            },
            { error ->
                println("Error: ${error.message}")
            }
        )
        requestQueue.add(jsonObjectRequest);
    }
}