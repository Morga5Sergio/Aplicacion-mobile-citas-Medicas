package app.unsimpledev.appNotificaciones.fragmentos

import Usuario
import UsuarioResponse
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.google.android.material.snackbar.Snackbar
import com.google.gson.Gson
import app.unsimpledev.appNotificaciones.MenuSlideCon
import app.unsimpledev.appNotificaciones.R
import app.unsimpledev.appNotificaciones.respuestasHttp.ActualizacionResponse
import app.unsimpledev.appNotificaciones.utilidades.GlobalVariables
import org.json.JSONObject

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [UpdateFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class UpdateFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null
    private lateinit var botonUpdate: Button;
    private lateinit var codigoConsulta: EditText
    lateinit var vNombre: EditText
    private lateinit var vMaterno: EditText
    private lateinit var vPaterno: EditText
    private lateinit var vDireccion: EditText
    private lateinit var vCedula: EditText
    private lateinit var vCelular: EditText
    private lateinit var vTelefono: EditText
    private lateinit var requestQueue: RequestQueue
    private var idPersona = "";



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
        val view = inflater.inflate(R.layout.fragment_update, container, false)

        val usuarioRecibido = arguments?.getParcelable<Usuario>("DatosActu")
        Log.i("Morga", " ==> DAtos" + usuarioRecibido );
        requestQueue = Volley.newRequestQueue(requireContext())
        // Obtener una referencia al botón desde el diseño inflado
        botonUpdate = view.findViewById(R.id.btnRegistro)
        codigoConsulta = view.findViewById(R.id.txtMatricula)
        vNombre = view.findViewById(R.id.txtNombre)
        vMaterno = view.findViewById(R.id.txtMaterno)
        vDireccion = view.findViewById(R.id.editDireccion)
        vPaterno = view.findViewById(R.id.txtPaterno)
        vCedula = view.findViewById(R.id.idCedula)
        vCelular = view.findViewById(R.id.txtCelular)
        vTelefono = view.findViewById(R.id.txtTelefono)

        codigoConsulta.setText(usuarioRecibido!!.password)

        // TODO Recibir el dato de la persona
        idPersona = usuarioRecibido!!.id_persona.toString();

        actualizarDatos(view, idPersona.toInt())

        // Configurar un OnClickListener para el botón
        botonUpdate.setOnClickListener {
            // Aquí puedes agregar la lógica que deseas realizar cuando se hace clic en el botón
            // Por ejemplo, puedes iniciar la actualización de datos
            var requestQueue: RequestQueue  = Volley.newRequestQueue(view.context);
            val url = GlobalVariables.UriActualizarDatosPersonales

            val jsonUsuario = JSONObject().apply {
                put("id", idPersona.toInt())
                put("nombre", vNombre.text.toString())
                put("paterno", vPaterno.text.toString())
                put("materno", vMaterno.text.toString())
                put("celular", vCelular.text.toString())
                put("telefono", vTelefono.text.toString())
                put("direccion", vDireccion.text.toString())
                put("ci", vCedula.text.toString())
            }

                val jsonObjectRequest = JsonObjectRequest(
                    Request.Method.POST, url, jsonUsuario,
                    { response ->
                        // Manejar la respuesta JSON array
                        val gson = Gson() // Asegúrate de tener la dependencia de Gson en tu archivo build.gradle
                        // Deserializar la respuesta JSON usando el DTO

                        val usuarioResponse = gson.fromJson(response.toString(), ActualizacionResponse::class.java)
                        // Acceder a la lista de usuarios
                        // val usuarios: List<Usuario> = usuarioResponse.arrUsuario
                        // Iterar sobre los usuarios y realizar operaciones necesarias
                        if(usuarioResponse.transaccion){
                            vNombre.setText(usuarioResponse.arrUsuario.get(0).nombre)
                            vPaterno.setText(usuarioResponse.arrUsuario.get(0).paterno)
                            vMaterno.setText(usuarioResponse.arrUsuario.get(0).materno)
                            vDireccion.setText(usuarioResponse.arrUsuario.get(0).direccion)
                            vCedula.setText(usuarioResponse.arrUsuario.get(0).ci)
                            vCelular.setText(usuarioResponse.arrUsuario.get(0).celular)
                            vTelefono.setText(usuarioResponse.arrUsuario.get(0).telefono)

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

        return view
    }

    private fun actualizarDatos( view: View, idPersona: Int) {
        var requestQueue: RequestQueue  = Volley.newRequestQueue(view.context);
        val url = GlobalVariables.UriConsultarDatosPersonales

        val jsonUsuario = JSONObject().apply {
            put("id", idPersona.toInt())
        }

        val jsonObjectRequest = JsonObjectRequest(
            Request.Method.POST, url, jsonUsuario,
            { response ->
                // Manejar la respuesta JSON array
                val gson = Gson() // Asegúrate de tener la dependencia de Gson en tu archivo build.gradle
                // Deserializar la respuesta JSON usando el DTO

                val usuarioResponse = gson.fromJson(response.toString(), UsuarioResponse::class.java)
                // Acceder a la lista de usuarios
                // val usuarios: List<Usuario> = usuarioResponse.arrUsuario
                // Iterar sobre los usuarios y realizar operaciones necesarias
                vNombre.setText(usuarioResponse.arrUsuario.get(0).nombre)
                vPaterno.setText(usuarioResponse.arrUsuario.get(0).paterno)
                vMaterno.setText(usuarioResponse.arrUsuario.get(0).materno)
                vDireccion.setText(usuarioResponse.arrUsuario.get(0).direccion)
                vCedula.setText(usuarioResponse.arrUsuario.get(0).ci)
                vCelular.setText(usuarioResponse.arrUsuario.get(0).celular)
                vTelefono.setText(usuarioResponse.arrUsuario.get(0).telefono)
            },
            { error ->
                println("Error: ${error.message}")
            }
        )
        requestQueue.add(jsonObjectRequest);
    }
    private fun mostrarToast(mensaje: String) {
        // Obtener el contexto del fragmento (puede ser 'requireContext()' o 'context')
        val context: Context = requireContext()

        // Crear y mostrar el Toast
        Toast.makeText(context, mensaje, Toast.LENGTH_SHORT).show()
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment UpdateFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            UpdateFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}