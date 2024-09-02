package app.unsimpledev.appNotificaciones.fragmentos

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import app.unsimpledev.appNotificaciones.R
import app.unsimpledev.appNotificaciones.respuestasHttp.MensajeRespuesta
import app.unsimpledev.appNotificaciones.utilidades.GlobalVariables
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.textfield.TextInputLayout
import com.google.gson.Gson
import org.json.JSONObject

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [AdicionarPacienteFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class AdicionarPacienteFragment : Fragment(), TextWatcher {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var spinnerSexo: String? = null
    private lateinit var botonRegistro: Button
    private lateinit var vSexo: EditText
    lateinit var vNombre: EditText
    private lateinit var vMaterno: EditText
    private lateinit var vPaterno: EditText
    private lateinit var vDireccion: EditText
    private lateinit var vCedula: EditText
    private lateinit var vCelular: EditText
    private lateinit var vTelefono: EditText
    private lateinit var vCorreo: EditText
    private lateinit var requestQueue: RequestQueue
    // TODO Cajas Correspondientes
    lateinit var vCajaNombre: TextInputLayout
    lateinit var vCajaPaterno: TextInputLayout
    lateinit var vCajaMaterno: TextInputLayout
    lateinit var vCajaCedula: TextInputLayout
    lateinit var vCajaSexo: TextInputLayout
    lateinit var vCajaCelular: TextInputLayout
    lateinit var vCajaTelefono: TextInputLayout
    lateinit var vCajaCorreo: TextInputLayout
    lateinit var vCajaDireccion: TextInputLayout

    private lateinit var spinner: Spinner
    private lateinit var listaNombre: MutableList<String>

    // spinner_sexo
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
        val view = inflater.inflate(R.layout.fragment_adicionar_paciente, container, false)

        botonRegistro = view.findViewById(R.id.btnRegistro)
        vNombre = view.findViewById(R.id.txtNombreAd)
        vPaterno = view.findViewById(R.id.txtPaternoAd)
        vMaterno = view.findViewById(R.id.txtMaternoAd)
        vCedula = view.findViewById(R.id.idCedulaAd)
        vCelular = view.findViewById(R.id.txtCelularAd)
        vTelefono = view.findViewById(R.id.txtTelefonoAd)
        vDireccion = view.findViewById(R.id.editDireccionAd)
        vCorreo = view.findViewById(R.id.EdtEditCorreoAd)

        vNombre.addTextChangedListener(this)
        vPaterno.addTextChangedListener(this)
        vMaterno.addTextChangedListener(this)
        vCedula.addTextChangedListener(this)
        vCelular.addTextChangedListener(this)
        vTelefono.addTextChangedListener(this)
        vDireccion.addTextChangedListener(this)
        vCorreo.addTextChangedListener(this)


        // ID de Cajas
        vCajaNombre = view.findViewById(R.id.vCajaNombre)
        vCajaPaterno = view.findViewById(R.id.vCajaPaterno)
        vCajaMaterno = view.findViewById(R.id.vCajaMaterno)
        vCajaSexo = view.findViewById(R.id.vCajaSexo)
        vCajaCedula = view.findViewById(R.id.vCajaCedula)
        vCajaCelular = view.findViewById(R.id.vCajaCelular)
        vCajaTelefono = view.findViewById(R.id.vCajaTelefono)
        vCajaCorreo = view.findViewById(R.id.vCajaCorreo)
        vCajaDireccion = view.findViewById(R.id.vCajaDireccion)
        spinner = view.findViewById(R.id.spinner_sexo)

        // Funcion ComboBox
        listaNombre = mutableListOf()
        listaNombre.add("Seleccione Sexo")
        listaNombre.add("Hombre")
        listaNombre.add("Mujer")

        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, listaNombre)
        spinner.adapter = adapter
        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val selectedItem = parent?.getItemAtPosition(position).toString()
                Log.i("ListaPacientes" , " AAAA==> " + selectedItem)
                if(!selectedItem.equals("Seleccione Sexo")){
                    spinnerSexo = selectedItem
                }else {
                    spinnerSexo = ""
                }


            }
            override fun onNothingSelected(parent: AdapterView<*>?) {
                // Acción a realizar cuando no se selecciona nada
            }
        }

        requestQueue = Volley.newRequestQueue(requireContext())

        botonRegistro.setOnClickListener {
            var requestQueue: RequestQueue  = Volley.newRequestQueue(view.context);
            val url = GlobalVariables.UriAdicionarDatosPersonales

            if(validarCampos()){
                val jsonUsuario = JSONObject().apply {
                    put("nombre", vNombre.text.toString())
                    put("paterno", vPaterno.text.toString())
                    put("materno", vMaterno.text.toString())
                    put("genero", spinnerSexo.toString())
                    put("tipoPaciente", "paciente")
                    put("celular", vCelular.text.toString())
                    put("telefono", vTelefono.text.toString())
                    put("ci", vCedula.text.toString())
                    put("direccion", vDireccion.text.toString())
                    put("correo", vCorreo.text.toString())
                }
                val jsonObjectRequest = JsonObjectRequest(
                    Request.Method.POST, url, jsonUsuario,
                    { response ->
                        // Manejar la respuesta JSON array
                        val gson = Gson() // Asegúrate de tener la dependencia de Gson en tu archivo build.gradle
                        // Deserializar la respuesta JSON usando el DTO

                        val usuarioResponse = gson.fromJson(response.toString(), MensajeRespuesta::class.java)
                        Log.i("HATYD", " ===> " + usuarioResponse );
                        // Acceder a la lista de usuarios
                        // val usuarios: List<Usuario> = usuarioResponse.arrUsuario
                        // Iterar sobre los usuarios y realizar operaciones necesarias
                        if(usuarioResponse.transaccion){

                            vNombre.setText("")
                            vPaterno.setText("")
                            vMaterno.setText("")

                            //spinnerSexo.toString() setText("")
                            // Suponiendo que tu adaptador es un ArrayAdapter o similar
                            val defaultPosition = (adapter as ArrayAdapter<String>).getPosition("Seleccione Sexo")

                            // Establecer el valor por defecto en el Spinner
                            spinner.setSelection(defaultPosition)

                            vCedula.setText("")
                            vCelular.setText("")
                            vTelefono.setText("")
                            vDireccion.setText("")
                            vCorreo.setText("")

                            // Crear un Drawable desde el recurso (si necesitas usar un Drawable)
                            val drawable = ContextCompat.getDrawable(requireContext(), R.drawable.bottom_border)
                            // Establecer el fondo directamente
                            vCajaSexo.background = drawable

                            vCajaNombre.helperText = null
                            vCajaPaterno.helperText = null
                            vCajaMaterno.helperText = null
                            vCajaSexo.helperText = null
                            vCajaCedula.helperText = null
                            vCajaCelular.helperText = null
                            vCajaTelefono.helperText = null
                            vCajaCorreo.helperText = null
                            vCajaDireccion.helperText = null
                            val snackbar2 = Snackbar.make(it, "Los Datos se actualizaron exitosamente", 1500)
                            snackbar2.show()
                        }else {
                            val snackbar2 = Snackbar.make(it, "No se pudo actualizar los datos", 1500)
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
        return view;
    }

    fun validarCampos() : Boolean
    {
        var valor = true
        if(vNombre.text.toString().equals("")){
            valor = false
            vCajaNombre.helperText = "   Debe ingresar el Nombre"
        }
        if(vPaterno.text.toString().equals("")){
            valor = false
            vCajaPaterno.helperText = " Debe ingresal el Paterno"
        }
        if(vMaterno.text.toString().equals("")){
            valor = false
            vCajaMaterno.helperText = "   Debe ingresar el Materno"
        }
        if(spinnerSexo.toString().equals("")){
            valor = false
            vCajaSexo.background = null
            vCajaSexo.helperText = "   Debe ingresar el Sexo"
        }
        if(vCedula.text.toString().equals("")){
            valor = false
            vCajaCedula.helperText = "   Debe ingresar la CI"
        }
        if(vCelular.text.toString().equals("")){
            valor = false
            vCajaCelular.helperText = "   Debe ingresal el Celular"
        }
        if(vTelefono.text.toString().equals("")){
            valor = false
            vCajaTelefono.helperText = "   Debe ingresar el Telefono"
        }
        if(vDireccion.text.toString().equals("")){
            valor = false
            vCajaDireccion.helperText = "   Debe ingresar la direccion"
        }
        if(vCorreo.text.toString().equals("")){
            valor = false
            vCajaCorreo.helperText = "   Debe ingresar el Correo"
        }
        return valor
    }
    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment AdicionarPacienteFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            AdicionarPacienteFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }

    override fun beforeTextChanged(charSequence: CharSequence?, p1: Int, p2: Int, p3: Int) {

    }

    override fun onTextChanged(charSequence: CharSequence?, p1: Int, p2: Int, p3: Int) {
        if (vNombre.getText().hashCode() == charSequence.hashCode()) {
            if (charSequence!!.length > 0) vCajaNombre.setHelperText("")
        }
        if (vPaterno.getText().hashCode() == charSequence.hashCode()) {
            if (charSequence!!.length > 0) vCajaPaterno.setHelperText("")
        }
        if (vMaterno.getText().hashCode() == charSequence.hashCode()) {
            if (charSequence!!.length > 0) vCajaMaterno.setHelperText("")
        }

        if (vCedula.getText().hashCode() == charSequence.hashCode()) {
            if (charSequence!!.length > 0) vCajaCedula.setHelperText("")
        }
        if (vCelular.getText().hashCode() == charSequence.hashCode()) {
            if (charSequence!!.length > 0) vCajaCelular.setHelperText("")
        }
        if (vTelefono.getText().hashCode() == charSequence.hashCode()) {
            if (charSequence!!.length > 0) vCajaTelefono.setHelperText("")
        }
        if (vDireccion.getText().hashCode() == charSequence.hashCode()) {
            if (charSequence!!.length > 0) vCajaDireccion.setHelperText("")
        }
        if (vCorreo.getText().hashCode() == charSequence.hashCode()) {
            if (charSequence!!.length > 0) vCajaCorreo.setHelperText("")
        }

        if(!spinnerSexo.equals("Seleccione Sexo")){
            vCajaSexo.background = null
            vCajaSexo.helperText = ""
        }
    }

    override fun afterTextChanged(p0: Editable?) {

    }
}