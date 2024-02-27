package net.simplifiedcoding.mlkitsample.fragmentos

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.textfield.TextInputLayout
import com.google.gson.Gson
import net.simplifiedcoding.mlkitsample.R
import net.simplifiedcoding.mlkitsample.respuestasHttp.ActualizacionResponse
import net.simplifiedcoding.mlkitsample.respuestasHttp.MensajeRespuesta
import net.simplifiedcoding.mlkitsample.utilidades.GlobalVariables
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
class AdicionarPacienteFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    private lateinit var botonRegistro: Button;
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
    public lateinit var vCajaNombre: TextInputLayout
    public lateinit var vCajaPaterno: TextInputLayout
    public lateinit var vCajaMaterno: TextInputLayout
    public lateinit var vCajaCedula: TextInputLayout
    public lateinit var vCajaSexo: TextInputLayout
    public lateinit var vCajaCelular: TextInputLayout
    public lateinit var vCajaTelefono: TextInputLayout
    public lateinit var vCajaCorreo: TextInputLayout
    public lateinit var vCajaDireccion: TextInputLayout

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
        val view = inflater.inflate(R.layout.fragment_adicionar_paciente, container, false)

        botonRegistro = view.findViewById(R.id.btnRegistro)
        vNombre = view.findViewById(R.id.txtNombreAd)
        vPaterno = view.findViewById(R.id.txtPaternoAd)
        vMaterno = view.findViewById(R.id.txtMaternoAd)
        vSexo = view.findViewById(R.id.txtSexoAd)
        vCedula = view.findViewById(R.id.idCedulaAd)
        vCelular = view.findViewById(R.id.txtCelularAd)
        vTelefono = view.findViewById(R.id.txtTelefonoAd)
        vDireccion = view.findViewById(R.id.editDireccionAd)
        vCorreo = view.findViewById(R.id.EdtEditCorreoAd)
        // ID de Cajas
        vCajaNombre = view.findViewById(R.id.vCajaNombre)
        vCajaPaterno = view.findViewById(R.id.vCajaMaterno)
        vCajaMaterno = view.findViewById(R.id.vCajaPaterno)
        vCajaSexo = view.findViewById(R.id.vCajaSexo)
        vCajaCedula = view.findViewById(R.id.vCajaCedula)
        vCajaCelular = view.findViewById(R.id.vCajaCelular)
        vCajaTelefono = view.findViewById(R.id.vCajaTelefono)
        vCajaCorreo = view.findViewById(R.id.vCajaCorreo)
        vCajaDireccion = view.findViewById(R.id.vCajaDireccion)

        requestQueue = Volley.newRequestQueue(requireContext())

        botonRegistro.setOnClickListener {
            var requestQueue: RequestQueue  = Volley.newRequestQueue(view.context);
            val url = GlobalVariables.UriAdicionarDatosPersonales

            if(!vNombre.text.toString().equals("") &&
                !vPaterno.text.toString().equals("") &&
                !vMaterno.text.toString().equals("") &&
                !vSexo.text.toString().equals("") &&
                !vCedula.text.toString().equals("") &&
                !vCelular.text.toString().equals("") &&
                !vTelefono.text.toString().equals("") &&
                !vDireccion.text.toString().equals("") &&
                !vCorreo.text.toString().equals("")
                    ){
                val jsonUsuario = JSONObject().apply {
                    put("nombre", vNombre.text.toString())
                    put("paterno", vPaterno.text.toString())
                    put("materno", vMaterno.text.toString())
                    put("genero", vSexo.text.toString())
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
                            vSexo.setText("")
                            vCedula.setText("")
                            vCelular.setText("")
                            vTelefono.setText("")
                            vDireccion.setText("")
                            vCorreo.setText("")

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
            }else {
                vCajaNombre.helperText = "   Debe ingresar el Nombre"
                vCajaPaterno.helperText = "   Debe ingresar el Paterno"
                vCajaMaterno.helperText = "   Debe ingresar el Materno"
                vCajaSexo.helperText = "   Debe ingresar el Sexo"
                vCajaCedula.helperText = "   Debe ingresar la CI"
                vCajaCelular.helperText = "   Debe ingresal el Celular"
                vCajaTelefono.helperText = "   Debe ingresar el Telefono"
                vCajaCorreo.helperText = "   Debe ingresar el Correo"
                vCajaDireccion.helperText = "   Debe ingresar la direccion"
                val snackbar2 = Snackbar.make(it, "Algunos Datos no tienen Datos", 1500)
                snackbar2.show()
            }

        }
        return view;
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
}