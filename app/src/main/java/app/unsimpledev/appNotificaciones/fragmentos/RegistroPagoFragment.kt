package app.unsimpledev.appNotificaciones.fragmentos

import android.app.DatePickerDialog
import android.graphics.Typeface
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import app.unsimpledev.appNotificaciones.ObjetoClases.Paciente
import app.unsimpledev.appNotificaciones.R
import app.unsimpledev.appNotificaciones.adaptadores.AdaptadorCitaMedica
import app.unsimpledev.appNotificaciones.adaptadores.AdaptadorPagoCuota
import app.unsimpledev.appNotificaciones.respuestasHttp.*
import app.unsimpledev.appNotificaciones.utilidades.GlobalVariables
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.Response
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.textfield.TextInputLayout
import com.google.gson.Gson
import org.json.JSONObject
import java.util.Calendar

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [RegistroPagoFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class RegistroPagoFragment : Fragment(), TextWatcher {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var vPersonaId: String? = null
    private var urlPacientesDoctor: String? = null
    private var copiaIdPersona: Int? = null
    private var copiaIdPago: Int? = null
    private var copiaIdPersonaPacienteDoctor: Int? = null
    private var copiaIdPersonaDoctor: Int? = null
    private var copiaIdPersonaDoctorId: Int? = null
    private var urlListaEspecialidadesDoctor: String? = null
    private lateinit var dFecha: EditText
    private lateinit var requestQueue: RequestQueue
    private lateinit var listaNombre: MutableList<String>
    private lateinit var listaDoctores: MutableList<String>
    private lateinit var listaEspecialidades: MutableList<String>
    private lateinit var idListaPersonaDoctor: MutableList<Int>
    private lateinit var idListaPersonaDoctorId: MutableList<Int>
    private lateinit var listaIdPersona: MutableList<Int>
    private lateinit var listaIdPaciente: MutableList<Int>
    private lateinit var listaPaciente: MutableList<Paciente>
    private lateinit var spinner: Spinner
    private lateinit var spinnerEspecialidad: Spinner
    private lateinit var vCardMontoPagar: CardView
    private lateinit var vCardMontoPagarCuota: CardView
    private lateinit var vEditTextMontoPagado: EditText
    private lateinit var vEditTextACuenta: EditText
    private lateinit var vEditTextDebe: EditText
    private lateinit var vEditPagoCuentaCuota: EditText
    private lateinit var vEditpagoDebeCuota: EditText
    private lateinit var vEditPagoFecha: EditText
    private lateinit var vTotalPago: TextView
    private lateinit var vBotonPago: Button
    private lateinit var vBotonPagoCuota: Button
    private lateinit var cajaTextopago: TextInputLayout
    private var recyclerView: RecyclerView? = null
    private var pagoTotal: String? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            //param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment

        val view = inflater.inflate(R.layout.fragment_registro_pago, container, false)
        spinner = view.findViewById(R.id.spinner_paciente)
        spinnerEspecialidad = view.findViewById(R.id.spinner_especialidad)
        vCardMontoPagar = view.findViewById(R.id.cardMontoPagar)
        vEditTextMontoPagado = view.findViewById(R.id.editTextMontoPagado)
        vEditTextACuenta = view.findViewById(R.id.editTextACuenta)
        vEditTextDebe = view.findViewById(R.id.editTextDebe)
        vBotonPago = view.findViewById(R.id.buttonRegistrarPago)
        vBotonPagoCuota = view.findViewById(R.id.buttonRegistrarPagoCuota)
        cajaTextopago = view.findViewById(R.id.idMontoPagarCaja)
        recyclerView = view.findViewById(R.id.idReciclerPagos)
        // CUOTA = cardMontoPagarCuota
        vCardMontoPagarCuota = view.findViewById(R.id.cardMontoPagarCuota)
        vEditPagoCuentaCuota = view.findViewById(R.id.editTextACuentaCuota)
        vEditpagoDebeCuota = view.findViewById(R.id.editTextDebeCuota)
        vTotalPago = view.findViewById(R.id.txtTotalpagov)

        // TextWatcher
     /*   vEditTextACuenta.addTextChangedListener(this)
        vEditTextDebe.addTextChangedListener(this)*/


        requestQueue = Volley.newRequestQueue(context);
        vEditPagoFecha = view.findViewById(R.id.editFechaActualCuota)
        // sadfasdfsda
        dFecha = view.findViewById(R.id.editFechaActual)
        dFecha.setOnClickListener {
            showDatePickerDialog()
        }
        vEditPagoFecha.setOnClickListener {
            showDatePickerDialog2()
        }
        val usuarioRecibido = arguments?.getParcelable<Doctor>("DatosDoctor")
        // val items = listOf("Sergio Gary Morga Liuca", "Marible Rasgiudo")
        // TODO ErrorMorga
        Log.i("FATT", " ==> Datos del Dcotor" + usuarioRecibido!!.persona_id);
        vPersonaId = usuarioRecibido!!.persona_id;

        // val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, items)

        listaEspecialidades(view)

        listarPacientesDoctor()

        vBotonPagoCuota.setOnClickListener { v ->

            val jsonDoctorAndEspcialidad = JSONObject().apply {
                put("id_pago", copiaIdPago!!.toInt())
                put("a_cuenta", vEditPagoCuentaCuota.text.toString())
                put("debe", vEditpagoDebeCuota!!.text.toString())
                put("fecha_pago", vEditPagoFecha!!.text.toString())
            }
            val jsonObjectRequest = JsonObjectRequest(
                Request.Method.POST,
                GlobalVariables.UriAdicionarFechaPagoCuota,
                jsonDoctorAndEspcialidad,
                { response ->
                    Log.i("GaryMorgaLiuca", " respuesta del pago " + response);
                    val gson =
                        Gson() // Asegúrate de tener la dependencia de Gson en tu archivo build.gradle
                    val vResponse = gson.fromJson(response.toString(), MensajeRespuesta::class.java)
                    if (vResponse.transaccion) {
                        vEditPagoCuentaCuota.setText("")
                        vEditpagoDebeCuota.setText("")
                        vEditPagoFecha!!.setText("")
                        val snackbar2 = Snackbar.make(view, "El registro se relazo con exito", 1500)
                        snackbar2.show()
                        // TODO Actualizar el recycler view pago
                        cargarDatosNuevos(view)
                        // listaEspecialidades2(view)
                        // Ocultar Y mostra registro realizado con exito
                    }
                },
                { error ->
                    println("Error: ${error.message}")
                }
            )
            requestQueue.add(jsonObjectRequest);
        }

        vBotonPago.setOnClickListener { v ->
            Log.i("GARYMorga", " ==> Este es un Pago " + vEditTextMontoPagado.text.toString())
            Log.i("HOLAsd", " ==> Este es un Pago ");
            if (validacion()) {
                val jsonDoctorAndEspcialidad = JSONObject().apply {
                    put("id_paciente", copiaIdPersonaPacienteDoctor!!.toInt())
                    put("id_doctor", copiaIdPersonaDoctorId!!.toInt())
                    put("monto_pagado", vEditTextMontoPagado.text.toString())
                    put("a_cuenta", vEditTextACuenta.text.toString())
                    put("debe", vEditTextDebe!!.text.toString())
                    put("fecha_pago", dFecha!!.text.toString())
                }
                Log.i("HOLAsd", " Pago SSS==> " + jsonDoctorAndEspcialidad);
                val jsonObjectRequest = JsonObjectRequest(
                    Request.Method.POST,
                    GlobalVariables.UriAdicionarFechaPago,
                    jsonDoctorAndEspcialidad,
                    { response ->
                        Log.i("GaryMorgaLiuca", " respuesta del pago " + response);
                        val gson =
                            Gson() // Asegúrate de tener la dependencia de Gson en tu archivo build.gradle
                        val vResponse =
                            gson.fromJson(response.toString(), MensajeRespuesta::class.java)
                        if (vResponse.transaccion) {
                            vEditTextMontoPagado.setText("")
                            vEditTextACuenta.setText("")
                            vEditTextDebe!!.setText("")
                            dFecha!!.setText("")
                            val snackbar2 =
                                Snackbar.make(view, "El registro se relazo con exito", 1500)
                            snackbar2.show()
                            // TODO Mostrar los datos de las pruebas de control de como debe realizar.
                            //
                            cargarDatosNuevos(view);
                            // Ocultar Y mostra registro realizado con exito
                        }
                    },
                    { error ->
                        println("Error: ${error.message}")
                    }
                )
                requestQueue.add(jsonObjectRequest);
            } else {
                Toast.makeText(context, " Falta seleccionar datos ", Toast.LENGTH_SHORT).show()
                //Log.i("HOLAsd", " Falta seleccionar datos ");
            }
        }

        /*spinner.adapter = adapter
        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val selectedItem = parent?.getItemAtPosition(position).toString()
                // Manejar la selección del usuario
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                // Acción a realizar cuando no se selecciona nada
            }
        }*/

        return view
    }

    private fun validacionCorta(): Boolean {
        return !vEditTextMontoPagado.text.toString().isEmpty() ||
                !vEditTextACuenta.text.toString().isEmpty() ||
                !vEditTextDebe?.text.toString().isEmpty() ||
                !dFecha?.text.toString().isEmpty()
    }

    private fun validacion(): Boolean {
        var sw = false;
        if (vEditTextMontoPagado.text.toString() != "") {
            sw = true;
        }
        if (vEditTextACuenta.text.toString() != "") {
            sw = true;
        }
        if (vEditTextDebe!!.text.toString() != "") {
            sw = true;
        }
        if (dFecha!!.text.toString() != "") {
            sw = true;
        }
        return sw
    }

    private fun listaEspecialidades(view: View) {
        listaEspecialidades = mutableListOf()
        idListaPersonaDoctor = mutableListOf()
        idListaPersonaDoctorId = mutableListOf()
        val jsonUsuario = JSONObject().apply {
            put("id_persona", vPersonaId!!.toInt())
        }
        Log.i("DatosDoctor__", " ==>Entra_ Aqui ")
        urlListaEspecialidadesDoctor = GlobalVariables.UriListaEspecialidadesIdDoctor
        val jsonObjectRequest = JsonObjectRequest(
            Request.Method.POST, urlListaEspecialidadesDoctor, jsonUsuario,
            { response ->
                // Manejar la respuesta JSON array
                val gson =
                    Gson() // Asegúrate de tener la dependencia de Gson en tu archivo build.gradle
                // Deserializar la respuesta JSON usando el DTO

                val usuarioResponse = gson.fromJson(
                    response.toString(),
                    ListaEspecialidadesDoctorResponse::class.java
                )
                // Acceder a la lista de usuarios
                // val usuarios: List<Usuario> = usuarioResponse.arrUsuario
                // Iterar sobre los usuarios y realizar operaciones necesarias
                if (usuarioResponse.longitud > 0) {
                    listaEspecialidades.add("Seleccione Especialidad")
                    idListaPersonaDoctor.add(0)
                    idListaPersonaDoctorId.add(0)
                    usuarioResponse.arrListEspecialidades.forEachIndexed { index, especialidad ->
                        listaEspecialidades.add(especialidad.nombreEspecialidad + "")
                        idListaPersonaDoctor.add(especialidad.personaId!!)
                        idListaPersonaDoctorId.add(especialidad.doctorId!!)
                    }

                    val adapter = ArrayAdapter(
                        requireContext(),
                        android.R.layout.simple_spinner_dropdown_item,
                        listaEspecialidades
                    )
                    spinnerEspecialidad.adapter = adapter
                    spinnerEspecialidad.onItemSelectedListener =
                        object : AdapterView.OnItemSelectedListener {
                            override fun onItemSelected(
                                parent: AdapterView<*>?,
                                view: View?,
                                position: Int,
                                id: Long
                            ) {
                                val selectedItem = parent?.getItemAtPosition(position).toString()
                                Log.i(
                                    "GaryMOrgaS",
                                    " Datos prueba ==> " + selectedItem + " posicion DF " + position
                                );
                                Log.i("GaryMOrgaS", " copiaIdPersona " + copiaIdPersona);

                                copiaIdPersonaDoctor = idListaPersonaDoctor[position]
                                copiaIdPersonaDoctorId = idListaPersonaDoctorId[position]
                                Log.i(
                                    "GaryMOrgaS",
                                    " Especialidades => copiaIdPersonaDoctor " + copiaIdPersonaDoctor + " copiaIdPersona =>  " + copiaIdPersona
                                );

                                if (copiaIdPersona == null) {
                                    copiaIdPersona = 0
                                }
                                if (copiaIdPersonaDoctor == null) {
                                    copiaIdPersonaDoctor = 0
                                }
                                val jsonDoctorAndEspcialidad = JSONObject().apply {
                                    put("id_persona_paciente", copiaIdPersona!!.toInt())
                                    put("id_persona_doctor", copiaIdPersonaDoctor!!.toInt())
                                }

                                val jsonObjectRequest = JsonObjectRequest(
                                    Request.Method.POST,
                                    GlobalVariables.UriSeleccionarSiHayPago,
                                    jsonDoctorAndEspcialidad,
                                    { response ->
                                        Log.i(
                                            "DatosSiHayPago",
                                            " datosSiHayPago=>Especialidades==> " + response
                                        );
                                        val pagoResponse = gson.fromJson(
                                            response.toString(),
                                            SeleccionaSiHayPago::class.java
                                        )
                                        if (pagoResponse.arrListPagopaciente.size != 0) {
                                            Log.i("GaryMorgaS", " Mostrar Los pagos en un REcicler")
                                            vCardMontoPagar.visibility = View.GONE
                                            vBotonPago.visibility = View.GONE
                                            // TODO Mostrar pago Cuota
                                            if (pagoResponse.verificarTerminoPago.equals("YaPago")) {
                                                vCardMontoPagarCuota.visibility = View.GONE
                                                vBotonPagoCuota.visibility = View.GONE
                                            } else {
                                                vCardMontoPagarCuota.visibility = View.VISIBLE
                                                vBotonPagoCuota.visibility = View.VISIBLE
                                            }

                                            recyclerView!!.visibility = View.VISIBLE
                                            // TODO preparar el Array list
                                            val dataListACuenta: MutableList<String> =
                                                mutableListOf()
                                            val dataListDebe: MutableList<String> = mutableListOf()
                                            val dataListFecha: MutableList<String> = mutableListOf()

                                            pagoResponse.arrListPagopaciente.forEachIndexed { index, listaPago ->
                                                copiaIdPago = listaPago.idPago
                                                dataListACuenta.add(listaPago.aCuenta!!)
                                                dataListDebe.add(listaPago.debe!!)
                                                dataListFecha.add(listaPago.fechaPagoDebe!!)

                                                vTotalPago.text = "    TOTAL: " + listaPago.monto
                                                pagoTotal = listaPago.monto
                                                vTotalPago.setTypeface(null, Typeface.BOLD)
                                            }
                                            val layoutManagerVertical =
                                                LinearLayoutManager(requireContext())
                                            layoutManagerVertical.orientation =
                                                LinearLayoutManager.VERTICAL
                                            recyclerView!!.layoutManager = layoutManagerVertical

                                            val adapter = AdaptadorPagoCuota(
                                                dataListACuenta,
                                                dataListDebe,
                                                dataListFecha
                                            )
                                            recyclerView!!.adapter = adapter

                                            // Mostrar Recicler
                                        } else {
                                            Log.i(
                                                "GaryMorgaS",
                                                " Si no Almacenar los nuevos datos en un Recylcer Vire"
                                            )
                                            vCardMontoPagar.visibility = View.VISIBLE
                                            vBotonPago.visibility = View.VISIBLE

                                            // TODO Mostrar pago Cuota
                                            vCardMontoPagarCuota.visibility = View.GONE
                                            vBotonPagoCuota.visibility = View.GONE

                                            recyclerView!!.visibility = View.GONE
                                        }
                                    },
                                    { error ->
                                        println("Error: ${error.message}")
                                    }
                                )
                                requestQueue.add(jsonObjectRequest);
                                //  Log.i("GaryMOrgaS", " copiaIdPersonaDoctor " + copiaIdPersonaDoctor);

                            }

                            override fun onNothingSelected(parent: AdapterView<*>?) {
                                // Acción a realizar cuando no se selecciona nada
                                Log.i(
                                    "SeleccionMNada",
                                    " Especialidades => copiaIdPersonaDoctor " + copiaIdPersonaDoctor + " copiaIdPersona =>  " + copiaIdPersona
                                );
                            }
                        }
                    val snackbar2 =
                        Snackbar.make(view, "Los Datos se actualizaron exitosamente", 1500)
                    snackbar2.show()
                } else {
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

    /*private fun listaEspecialidades(view: View ){
        listaEspecialidades = mutableListOf()
        idListaPersonaDoctor = mutableListOf()
        idListaPersonaDoctorId = mutableListOf()
        val jsonUsuario = JSONObject().apply {
            put("id_persona", vPersonaId!!.toInt())
        }
        Log.i("DatosDoctor__", " ==>Entra_ Aqui " )
        urlListaEspecialidadesDoctor = GlobalVariables.UriListaEspecialidadesIdDoctor
        val jsonObjectRequest = JsonObjectRequest(
            Request.Method.POST, urlListaEspecialidadesDoctor, jsonUsuario,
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
                    idListaPersonaDoctor.add(0)
                    idListaPersonaDoctorId.add(0)
                    usuarioResponse.arrListEspecialidades.forEachIndexed{ index, especialidad ->
                        listaEspecialidades.add(especialidad.nombreEspecialidad+"")
                        idListaPersonaDoctor.add(especialidad.personaId!!)
                        idListaPersonaDoctorId.add(especialidad.doctorId!!)
                    }

                    val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, listaEspecialidades)
                    spinnerEspecialidad.adapter = adapter
                    spinnerEspecialidad.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                        override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                            val selectedItem = parent?.getItemAtPosition(position).toString()
                            Log.i("GaryMOrgaS", " Datos prueba ==> " + selectedItem  +" posicion DF "+  position);
                            Log.i("GaryMOrgaS", " copiaIdPersona " + copiaIdPersona);

                            copiaIdPersonaDoctor = idListaPersonaDoctor[position]
                            copiaIdPersonaDoctorId = idListaPersonaDoctorId[position]
                            Log.i("GaryMOrgaS", " Especialidades => copiaIdPersonaDoctor " + copiaIdPersonaDoctor +  " copiaIdPersona =>  "+ copiaIdPersona);

                            if(copiaIdPersona == null){
                                copiaIdPersona = 0
                            }
                            if(copiaIdPersonaDoctor == null){
                                copiaIdPersonaDoctor = 0
                            }
                            val jsonDoctorAndEspcialidad = JSONObject().apply {
                                put("id_persona_paciente", copiaIdPersona!!.toInt())
                                put("id_persona_doctor", copiaIdPersonaDoctor!!.toInt())
                            }

                            val jsonObjectRequest = JsonObjectRequest(
                                Request.Method.POST, GlobalVariables.UriSeleccionarSiHayPago, jsonDoctorAndEspcialidad,
                                { response ->
                                    Log.i("DatosSiHayPago", " datosSiHayPago=>Especialidades==> " + response);
                                    val pagoResponse = gson.fromJson(response.toString(), SeleccionaSiHayPago::class.java)
                                    if(pagoResponse.arrListPagopaciente.size != 0){
                                        Log.i("GaryMorgaS", " Mostrar Los pagos en un REcicler")
                                        vCardMontoPagar.visibility = View.GONE
                                        vBotonPago.visibility = View.GONE
                                        // TODO Mostrar pago Cuota
                                        if(pagoResponse.verificarTerminoPago.equals("YaPago")){
                                            vCardMontoPagarCuota.visibility = View.GONE
                                            vBotonPagoCuota.visibility = View.GONE
                                        }else {
                                            vCardMontoPagarCuota.visibility = View.VISIBLE
                                            vBotonPagoCuota.visibility = View.VISIBLE
                                        }

                                        recyclerView!!.visibility =  View.VISIBLE
                                        // TODO preparar el Array list
                                        val dataListACuenta: MutableList<String> = mutableListOf()
                                        val dataListDebe: MutableList<String> = mutableListOf()
                                        val dataListFecha: MutableList<String> = mutableListOf()

                                        pagoResponse.arrListPagopaciente.forEachIndexed{index, listaPago ->
                                            copiaIdPago =  listaPago.idPago
                                            dataListACuenta.add(listaPago.aCuenta!!)
                                            dataListDebe.add(listaPago.debe!!)
                                            dataListFecha.add(listaPago.fechaPagoDebe!!)
                                            vTotalPago.text = "    TOTAL: " + listaPago.monto
                                            vTotalPago.setTypeface(null, Typeface.BOLD)
                                        }
                                        val layoutManagerVertical  = LinearLayoutManager(requireContext())
                                        layoutManagerVertical.orientation = LinearLayoutManager.VERTICAL
                                        recyclerView!!.layoutManager = layoutManagerVertical

                                        val adapter = AdaptadorPagoCuota(dataListACuenta,dataListDebe, dataListFecha)
                                        recyclerView!!.adapter = adapter

                                        // Mostrar Recicler
                                    }else {
                                        Log.i("GaryMorgaS", " Si no Almacenar los nuevos datos en un Recylcer Vire")
                                        vCardMontoPagar.visibility = View.VISIBLE
                                        vBotonPago.visibility = View.VISIBLE

                                        // TODO Mostrar pago Cuota
                                        vCardMontoPagarCuota.visibility = View.GONE
                                        vBotonPagoCuota.visibility = View.GONE

                                        recyclerView!!.visibility =  View.GONE
                                    }
                                },
                                { error ->
                                    println("Error: ${error.message}")
                                }
                            )
                            requestQueue.add(jsonObjectRequest);
                            //  Log.i("GaryMOrgaS", " copiaIdPersonaDoctor " + copiaIdPersonaDoctor);

                        }
                        override fun onNothingSelected(parent: AdapterView<*>?) {
                            // Acción a realizar cuando no se selecciona nada
                            Log.i("SeleccionMNada", " Especialidades => copiaIdPersonaDoctor " + copiaIdPersonaDoctor +  " copiaIdPersona =>  "+ copiaIdPersona);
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
    }*/

    private fun listarPacientesDoctor() {
        listaNombre = mutableListOf()
        listaPaciente = mutableListOf()
        listaIdPersona = mutableListOf()
        listaIdPaciente = mutableListOf()
        urlPacientesDoctor = GlobalVariables.UriListaPacientesDoctor
        val jsonObjectRequest = JsonObjectRequest(
            Request.Method.GET, urlPacientesDoctor, null, { response ->
                val gson =
                    Gson() // Asegúrate de tener la dependencia de Gson en tu archivo build.gradle
                val vEspecialidades =
                    gson.fromJson(response.toString(), ListaPacientesDoctor::class.java)
                Log.i("ListaSergio", " ===>Lista de Especialidades ==> " + vEspecialidades);
                listaNombre.add("Seleccione Paciente")
                listaIdPersona.add(0)
                listaIdPaciente.add(0)
                vEspecialidades.arrListaPacientesDoctor.forEachIndexed { index, listaPacientes ->
                    var nombrePaciente =
                        listaPacientes.paterno + " " + listaPacientes.materno + " " + listaPacientes.nombre
                    listaNombre.add(nombrePaciente)
                    listaIdPersona.add(listaPacientes.idPersona!!)
                    listaIdPaciente.add(listaPacientes.id!!)
                    listaPaciente.add(
                        Paciente(
                            nombrePaciente,
                            listaPacientes.idPersona!!,
                            listaPacientes.id!!
                        )
                    )
                }
                Log.i("ListaSergio", " ===>Lista de Especialidades ==> " + listaNombre);

                val adapter = ArrayAdapter(
                    requireContext(),
                    android.R.layout.simple_spinner_dropdown_item,
                    listaNombre
                )
                spinner.adapter = adapter
                spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                    override fun onItemSelected(
                        parent: AdapterView<*>?,
                        view: View?,
                        position: Int,
                        id: Long
                    ) {
                        val selectedItem = parent?.getItemAtPosition(position).toString()
                        // Log.i("GaryMOrgaS", " Datos prueba ==> " + selectedItem  +" posicion DF "+  position);
                        Log.i("ListaPacientes", " AAAA==> " + listaPaciente)
                        // Log.i("ListaPacienteObjeto" , " AAAA==> "  + listaPaciente[position].nombre + " Identificadod " + listaPaciente[position].idPaciente)
                        // Log.i("posicionID", "  ==>IdPersona ==> "  + listaIdPersona[position])
                        copiaIdPersona = listaIdPersona[position];
                        copiaIdPersonaPacienteDoctor = listaIdPaciente[position];
                        Log.i(
                            "GaryMOrgaS",
                            " Pacientes => copiaIdPersonaDoctor " + copiaIdPersonaDoctor + " copiaIdPersona =>  " + copiaIdPersona
                        );

                        if (copiaIdPersona == null) {
                            copiaIdPersona = 0
                        }
                        if (copiaIdPersonaDoctor == null) {
                            copiaIdPersonaDoctor = 0
                        }
                        val jsonDoctorAndEspcialidad = JSONObject().apply {
                            put("id_persona_paciente", copiaIdPersona!!.toInt())
                            put("id_persona_doctor", copiaIdPersonaDoctor!!.toInt())
                        }

                        val jsonObjectRequest = JsonObjectRequest(
                            Request.Method.POST,
                            GlobalVariables.UriSeleccionarSiHayPago,
                            jsonDoctorAndEspcialidad,
                            { response ->
                                Log.i(
                                    "DatosSiHayPago",
                                    " datosSiHayPago=>PacienteDoctor " + response
                                );
                                val pagoResponse = gson.fromJson(
                                    response.toString(),
                                    SeleccionaSiHayPago::class.java
                                )
                                if (pagoResponse.arrListPagopaciente.size != 0) {
                                    Log.i("GaryMorgaS", " Mostrar Los pagos en un REcicler")

                                    vCardMontoPagar.visibility = View.GONE
                                    vBotonPago.visibility = View.GONE
                                    // TODO Mostrar pago Cuota
                                    if (pagoResponse.verificarTerminoPago.equals("YaPago")) {
                                        vCardMontoPagarCuota.visibility = View.GONE
                                        vBotonPagoCuota.visibility = View.GONE
                                    } else {
                                        vCardMontoPagarCuota.visibility = View.VISIBLE
                                        vBotonPagoCuota.visibility = View.VISIBLE
                                    }
                                    /*vCardMontoPagarCuota.visibility = View.VISIBLE
                                    vBotonPagoCuota.visibility = View.VISIBLE*/
                                    recyclerView!!.visibility = View.VISIBLE

                                    val dataListACuenta: MutableList<String> = mutableListOf()
                                    val dataListDebe: MutableList<String> = mutableListOf()
                                    val dataListFecha: MutableList<String> = mutableListOf()

                                    pagoResponse.arrListPagopaciente.forEachIndexed { index, listaPago ->
                                        copiaIdPago = listaPago.idPago
                                        dataListACuenta.add(listaPago.aCuenta!!)
                                        dataListDebe.add(listaPago.debe!!)
                                        dataListFecha.add(listaPago.fechaPagoDebe!!)
                                        vTotalPago.text = "    TOTAL: " + listaPago.monto
                                        vTotalPago.setTypeface(null, Typeface.BOLD)
                                    }
                                    val layoutManagerVertical =
                                        LinearLayoutManager(requireContext())
                                    layoutManagerVertical.orientation = LinearLayoutManager.VERTICAL
                                    recyclerView!!.layoutManager = layoutManagerVertical

                                    val adapter = AdaptadorPagoCuota(
                                        dataListACuenta,
                                        dataListDebe,
                                        dataListFecha
                                    )
                                    recyclerView!!.adapter = adapter
                                } else {
                                    Log.i("GaryMorgaS", " Si añadir los datos de pago")
                                    vCardMontoPagar.visibility = View.VISIBLE
                                    vBotonPago.visibility = View.VISIBLE
                                    // TODO Mostrar pago Cuota
                                    vCardMontoPagarCuota.visibility = View.GONE
                                    vBotonPagoCuota.visibility = View.GONE
                                    recyclerView!!.visibility = View.GONE
                                    Log.i(
                                        "GARYMorga",
                                        "  vEditTextMontoPagado==> " + vEditTextMontoPagado.text.toString()
                                    )
                                }
                            },
                            { error ->
                                println("Error: ${error.message}")
                            }
                        )
                        requestQueue.add(jsonObjectRequest);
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

    private fun showDatePickerDialog() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(
            requireContext(),
            DatePickerDialog.OnDateSetListener { view, year, monthOfYear, dayOfMonth ->
                val selectedDate =
                    "$dayOfMonth/${monthOfYear + 1}/$year" // +1 porque los meses comienzan en 0
                dFecha.setText(selectedDate)
            },
            year,
            month,
            day
        )
        datePickerDialog.show()
    }

    private fun showDatePickerDialog2() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(
            requireContext(),
            DatePickerDialog.OnDateSetListener { view, year, monthOfYear, dayOfMonth ->
                val selectedDate =
                    "$dayOfMonth/${monthOfYear + 1}/$year" // +1 porque los meses comienzan en 0
                vEditPagoFecha.setText(selectedDate)
            },
            year,
            month,
            day
        )
        datePickerDialog.show()
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment RegistroPagoFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            RegistroPagoFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }

    private fun listaEspecialidades2(view: View) {
        listaEspecialidades = mutableListOf()
        idListaPersonaDoctor = mutableListOf()
        idListaPersonaDoctorId = mutableListOf()
        val jsonUsuario = JSONObject().apply {
            put("id_persona", vPersonaId!!.toInt())
        }
        Log.i("DatosDoctor__", " ==>Entra_ Aqui ")
        urlListaEspecialidadesDoctor = GlobalVariables.UriListaEspecialidadesIdDoctor
        val jsonObjectRequest = JsonObjectRequest(
            Request.Method.POST, urlListaEspecialidadesDoctor, jsonUsuario,
            { response ->
                // Manejar la respuesta JSON array
                val gson =
                    Gson() // Asegúrate de tener la dependencia de Gson en tu archivo build.gradle
                // Deserializar la respuesta JSON usando el DTO

                val usuarioResponse = gson.fromJson(
                    response.toString(),
                    ListaEspecialidadesDoctorResponse::class.java
                )
                // Acceder a la lista de usuarios
                // val usuarios: List<Usuario> = usuarioResponse.arrUsuario
                // Iterar sobre los usuarios y realizar operaciones necesarias
                if (usuarioResponse.longitud > 0) {
                    listaEspecialidades.add("Seleccione Especialidad")
                    idListaPersonaDoctor.add(0)
                    idListaPersonaDoctorId.add(0)
                    usuarioResponse.arrListEspecialidades.forEachIndexed { index, especialidad ->
                        listaEspecialidades.add(especialidad.nombreEspecialidad + "")
                        idListaPersonaDoctor.add(especialidad.personaId!!)
                        idListaPersonaDoctorId.add(especialidad.doctorId!!)
                    }

                    val adapter = ArrayAdapter(
                        requireContext(),
                        android.R.layout.simple_spinner_dropdown_item,
                        listaEspecialidades
                    )
                    spinnerEspecialidad.adapter = adapter
                    spinnerEspecialidad.onItemSelectedListener =
                        object : AdapterView.OnItemSelectedListener {
                            override fun onItemSelected(
                                parent: AdapterView<*>?,
                                view: View?,
                                position: Int,
                                id: Long
                            ) {
                                val selectedItem = parent?.getItemAtPosition(position).toString()
                                Log.i(
                                    "GaryMOrgaS",
                                    " Datos prueba ==> " + selectedItem + " posicion DF " + position
                                );
                                Log.i("GaryMOrgaS", " copiaIdPersona " + copiaIdPersona);

                                /*copiaIdPersonaDoctor = idListaPersonaDoctor[position]
                            copiaIdPersonaDoctorId = idListaPersonaDoctorId[position]*/
                                Log.i(
                                    "GaryMOrgaS",
                                    " Especialidades => copiaIdPersonaDoctor " + copiaIdPersonaDoctor + " copiaIdPersona =>  " + copiaIdPersona
                                );

                                if (copiaIdPersona == null) {
                                    copiaIdPersona = 0
                                }
                                if (copiaIdPersonaDoctor == null) {
                                    copiaIdPersonaDoctor = 0
                                }

                                val jsonDoctorAndEspcialidad = JSONObject().apply {
                                    put("id_persona_paciente", copiaIdPersona!!.toInt())
                                    put("id_persona_doctor", copiaIdPersonaDoctor!!.toInt())
                                }

                                val jsonObjectRequest = JsonObjectRequest(
                                    Request.Method.POST,
                                    GlobalVariables.UriSeleccionarSiHayPago,
                                    jsonDoctorAndEspcialidad,
                                    { response ->
                                        Log.i(
                                            "DatosSiHayPago",
                                            " datosSiHayPago=>Especialidades==> " + response
                                        );
                                        val pagoResponse = gson.fromJson(
                                            response.toString(),
                                            SeleccionaSiHayPago::class.java
                                        )
                                        if (pagoResponse.arrListPagopaciente.size != 0) {
                                            Log.i("GaryMorgaS", " Mostrar Los pagos en un REcicler")
                                            vCardMontoPagar.visibility = View.GONE
                                            vBotonPago.visibility = View.GONE
                                            // TODO Mostrar pago Cuota
                                            vCardMontoPagarCuota.visibility = View.VISIBLE
                                            vBotonPagoCuota.visibility = View.VISIBLE
                                            recyclerView!!.visibility = View.VISIBLE
                                            // TODO preparar el Array list
                                            val dataListACuenta: MutableList<String> =
                                                mutableListOf()
                                            val dataListDebe: MutableList<String> = mutableListOf()
                                            val dataListFecha: MutableList<String> = mutableListOf()

                                            pagoResponse.arrListPagopaciente.forEachIndexed { index, listaPago ->
                                                copiaIdPago = listaPago.idPago
                                                dataListACuenta.add(listaPago.aCuenta!!)
                                                dataListDebe.add(listaPago.debe!!)
                                                dataListFecha.add(listaPago.fechaPagoDebe!!)
                                                vTotalPago.text = "    TOTAL: " + listaPago.monto
                                                vTotalPago.setTypeface(null, Typeface.BOLD)
                                            }
                                            val layoutManagerVertical =
                                                LinearLayoutManager(requireContext())
                                            layoutManagerVertical.orientation =
                                                LinearLayoutManager.VERTICAL
                                            recyclerView!!.layoutManager = layoutManagerVertical

                                            val adapter = AdaptadorPagoCuota(
                                                dataListACuenta,
                                                dataListDebe,
                                                dataListFecha
                                            )
                                            recyclerView!!.adapter = adapter
                                            // Mostrar Recicler
                                        } else {
                                            Log.i(
                                                "GaryMorgaS",
                                                " Si no Almacenar los nuevos datos en un Recylcer Vire"
                                            )
                                            vCardMontoPagar.visibility = View.VISIBLE
                                            vBotonPago.visibility = View.VISIBLE

                                            // TODO Mostrar pago Cuota
                                            vCardMontoPagarCuota.visibility = View.GONE
                                            vBotonPagoCuota.visibility = View.GONE

                                            recyclerView!!.visibility = View.GONE
                                        }
                                    },
                                    { error ->
                                        println("Error: ${error.message}")
                                    }
                                )
                                requestQueue.add(jsonObjectRequest);
                                //  Log.i("GaryMOrgaS", " copiaIdPersonaDoctor " + copiaIdPersonaDoctor);

                            }

                            override fun onNothingSelected(parent: AdapterView<*>?) {
                                // Acción a realizar cuando no se selecciona nada
                                Log.i(
                                    "SeleccionMNada",
                                    " Especialidades => copiaIdPersonaDoctor " + copiaIdPersonaDoctor + " copiaIdPersona =>  " + copiaIdPersona
                                );
                            }
                        }
                    val snackbar2 =
                        Snackbar.make(view, "Los Datos se actualizaron exitosamente", 1500)
                    snackbar2.show()
                } else {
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


    private fun cargarDatosNuevos(view: View) {
        val gson = Gson() // Asegúrate de tener la dependencia de Gson en tu archivo build.gradle
        val jsonDoctorAndEspcialidad = JSONObject().apply {
            put("id_persona_paciente", copiaIdPersona!!.toInt())
            put("id_persona_doctor", copiaIdPersonaDoctor!!.toInt())
        }

        val jsonObjectRequest = JsonObjectRequest(
            Request.Method.POST, GlobalVariables.UriSeleccionarSiHayPago, jsonDoctorAndEspcialidad,
            { response ->
                Log.i("DatosSiHayPago", " datosSiHayPago=>Especialidades==> " + response);
                val pagoResponse =
                    gson.fromJson(response.toString(), SeleccionaSiHayPago::class.java)
                if (pagoResponse.arrListPagopaciente.size != 0) {
                    Log.i("GaryMorgaS", " Mostrar Los pagos en un REcicler")
                    vCardMontoPagar.visibility = View.GONE
                    vBotonPago.visibility = View.GONE
                    // TODO Mostrar pago Cuota
                    if (pagoResponse.verificarTerminoPago.equals("YaPago")) {
                        vCardMontoPagarCuota.visibility = View.GONE
                        vBotonPagoCuota.visibility = View.GONE
                    } else {
                        vCardMontoPagarCuota.visibility = View.VISIBLE
                        vBotonPagoCuota.visibility = View.VISIBLE
                    }
                    /*vCardMontoPagarCuota.visibility = View.VISIBLE
                    vBotonPagoCuota.visibility = View.VISIBLE*/
                    recyclerView!!.visibility = View.VISIBLE
                    // TODO preparar el Array list
                    val dataListACuenta: MutableList<String> = mutableListOf()
                    val dataListDebe: MutableList<String> = mutableListOf()
                    val dataListFecha: MutableList<String> = mutableListOf()

                    pagoResponse.arrListPagopaciente.forEachIndexed { index, listaPago ->
                        copiaIdPago = listaPago.idPago
                        dataListACuenta.add(listaPago.aCuenta!!)
                        dataListDebe.add(listaPago.debe!!)
                        dataListFecha.add(listaPago.fechaPagoDebe!!)
                        vTotalPago.text = "    TOTAL: " + listaPago.monto
                        vTotalPago.setTypeface(null, Typeface.BOLD)
                    }
                    val layoutManagerVertical = LinearLayoutManager(requireContext())
                    layoutManagerVertical.orientation = LinearLayoutManager.VERTICAL
                    recyclerView!!.layoutManager = layoutManagerVertical

                    val adapter = AdaptadorPagoCuota(dataListACuenta, dataListDebe, dataListFecha)
                    recyclerView!!.adapter = adapter
                    // Mostrar Recicler
                } else {
                    Log.i("GaryMorgaS", " Si no Almacenar los nuevos datos en un Recylcer Vire")
                    vCardMontoPagar.visibility = View.VISIBLE
                    vBotonPago.visibility = View.VISIBLE

                    // TODO Mostrar pago Cuota
                    vCardMontoPagarCuota.visibility = View.GONE
                    vBotonPagoCuota.visibility = View.GONE

                    recyclerView!!.visibility = View.GONE
                }
            },
            { error ->
                println("Error: ${error.message}")
            }
        )
        requestQueue.add(jsonObjectRequest);
    }




    override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
        vEditTextACuenta.addTextChangedListener(this)
        vEditTextDebe.addTextChangedListener(this)
    }

    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
        // actualizarTotal()
    }

    override fun afterTextChanged(s: Editable?) {

    }

    private fun actualizarTotal() {
        // Obtener valores de los EditText
        val aCuenta = vEditTextACuenta.text.toString().toDoubleOrNull() ?: 0.0
        val debe = vEditTextDebe.text.toString().toDoubleOrNull() ?: 0.0

        val total = aCuenta + debe

        // Verificar que el total no exceda el límite máximo
        if (total > pagoTotal!!.toInt())
        {
            // Toast.makeText(this@RegistroPagoFragment,"Error mensaje==> " + pagoTotal, Toast.LENGTH_LONG).show()
            Toast.makeText(context, "Error mensaje==> " + pagoTotal, Toast.LENGTH_LONG).show()

            Log.i("DatosPrueba", " Prueba de datos " + pagoTotal)
            // totalTextView.text = "Total excede el límite de $totalMaximo"
            // submitButton.isEnabled = false
        } else {
            // totalTextView.text = "Total: $total"
            // submitButton.isEnabled = true
        }
    }

}