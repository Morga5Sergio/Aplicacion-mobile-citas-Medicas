package app.unsimpledev.appNotificaciones.fragmentos

import Usuario
import UsuarioResponse
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.Response
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.google.gson.Gson
import app.unsimpledev.appNotificaciones.R
import app.unsimpledev.appNotificaciones.adaptadores.AdaptadorCitaMedica
import app.unsimpledev.appNotificaciones.respuestasHttp.ListaEspecialidades
import app.unsimpledev.appNotificaciones.utilidades.GlobalVariables
import org.json.JSONObject

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [CitaMedicaFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class CitaMedicaFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null
    private var idPersona: String? = null
    private var usuario: Usuario? =null
    private var recyclerView: RecyclerView? = null;
    private lateinit var vAsegurado: TextView
    private lateinit var vCedula: TextView
    var resId = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

    }



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view =  inflater.inflate(R.layout.fragment_cita_medica, container, false)
        recyclerView  = view.findViewById(R.id.idReciclerCitaMedica)
        val usuarioRecibido = arguments?.getParcelable<Usuario>("DatosActu")
        Log.i("DatosRecibidos", " ==> usuarioRecibido" + usuarioRecibido );
        val vIdPersona = usuarioRecibido!!.id_persona

        actualizarDatos(view, vIdPersona!!.toInt())
        listadoCitasMedicas(vIdPersona.toInt())
        return view
    }

    private fun listadoCitasMedicas(idPersona: Int){

        var requestQueue: RequestQueue  = Volley.newRequestQueue(context);
        val url = GlobalVariables.UriListarEspecialidades
        val dataListImagenes: MutableList<Int> = mutableListOf()
        val dataList: MutableList<String> = mutableListOf()
        val dataListEspecialidades: MutableList<String> = mutableListOf()

        val jsonObjectRequest = JsonObjectRequest(
            Request.Method.GET, url, null,
            { response ->
                val gson = Gson() // Asegúrate de tener la dependencia de Gson en tu archivo build.gradle
                val vEspecialidades = gson.fromJson(response.toString(), ListaEspecialidades::class.java)
                /* DATOS Obtenidos -> 1 Cirugia Oral
                                      2 Ortodoncia
                                      3 Periodoncia
                  * */
                vEspecialidades.arrEspecialidades.forEachIndexed{index, especialidad ->
                    dataList.add(especialidad.idEspecialidad.toString())
                    dataListEspecialidades.add(especialidad.nombreEspecialidad.toString())
                    when (index) {
                        0 -> {
                            // Cirugia Oral
                            resId =  resources.getIdentifier("estetica_dental", "drawable", requireActivity().packageName)
                        }
                        1 -> {
                            // Ortodoncia
                            resId =  resources.getIdentifier("ortodoncia", "drawable", requireActivity().packageName)
                        }
                        2 -> {
                            // Periodoncia
                            resId =  resources.getIdentifier("ped_dental", "drawable", requireActivity().packageName)
                        }
                    }
                    dataListImagenes.add(resId)
                }

                val spanCount = 2 // Número de columnas en el grid
                val gridLayoutManager = GridLayoutManager(requireContext(), spanCount)
                recyclerView!!.layoutManager = gridLayoutManager
                // Crea tu adaptador
                val adapter = AdaptadorCitaMedica(dataList, dataListImagenes, dataListEspecialidades, idPersona)
                // Asigna el adaptador al RecyclerView
                recyclerView!!.adapter = adapter
                Log.i("SergioPapito", " ===>Lista de Especialidades ==> " + vEspecialidades );
            },
            Response.ErrorListener { error ->
                // Handle error
                Log.e("Error", "Error occurred", error)
            }
        )

        requestQueue.add(jsonObjectRequest)

        /*val dataList = listOf("1", "2", "3", "4", "5")
        val dataListEspecialidades = listOf("Estetica Dental", "Extracciones", "Pediatria dental", "Implante dental", "Ortodoncia")
        val dataListIdEspecialidad = listOf("0", "1", "2", "3", "4")
        val dataListImagenes: MutableList<Int> = mutableListOf()

        dataListIdEspecialidad.forEachIndexed() { index, idEspecialidad ->
            when (index) {
                0 -> {
                    println("Opción 1 seleccionada")
                    resId =  resources.getIdentifier("estetica_dental", "drawable", requireActivity().packageName)
                }
                1 -> {
                    resId =  resources.getIdentifier("extraccciones", "drawable", requireActivity().packageName)
                    println("Opción 2 seleccionada")
                }
                2 -> {
                    resId =  resources.getIdentifier("ped_dental", "drawable", requireActivity().packageName)
                    println("Opción 3 o 4 seleccionada")
                }
                3 -> {
                    resId =  resources.getIdentifier("impl_dental", "drawable", requireActivity().packageName)
                    println("Opción 2 seleccionada")
                }
                4 -> {
                    resId =  resources.getIdentifier("ortodoncia", "drawable", requireActivity().packageName)
                    println("Opción 2 seleccionada")
                }
                else -> {
                    println("Opción no reconocida")
                }
            }
            dataListImagenes.add(resId)
        }
*/

        //    val recyclerView: RecyclerView = view.findViewById(R.id.idReciclerCitaMedica)

   /*     val spanCount = 2 // Número de columnas en el grid
        val gridLayoutManager = GridLayoutManager(requireContext(), spanCount)
        recyclerView!!.layoutManager = gridLayoutManager
        // Crea tu adaptador
        val adapter = AdaptadorCitaMedica(dataList, dataListImagenes, dataListEspecialidades)
        // Asigna el adaptador al RecyclerView
        recyclerView!!.adapter = adapter*/
    }

    private fun actualizarDatos( view: View, idPersona: Int) {
        var requestQueue: RequestQueue = Volley.newRequestQueue(view.context);
        val vAsegurado: TextView = view.findViewById(R.id.id_asegurado)
        val vAseguradoCI: TextView = view.findViewById(R.id.id_tipo_afiliado)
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
                // vNombre.setText(usuarioResponse.arrUsuario.get(0).nombre)
                val nombreCompleto = usuarioResponse.arrUsuario.get(0).nombre + " " + usuarioResponse.arrUsuario.get(0).paterno + " " + usuarioResponse.arrUsuario.get(0).materno;
                vAsegurado.setText(nombreCompleto);
                vAseguradoCI.setText(usuarioResponse.arrUsuario.get(0).ci);
            },
            { error ->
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
         * @return A new instance of fragment CitaMedicaFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            CitaMedicaFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}