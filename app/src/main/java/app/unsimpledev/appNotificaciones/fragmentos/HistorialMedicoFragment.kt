package app.unsimpledev.appNotificaciones.fragmentos

import Usuario
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import app.unsimpledev.appNotificaciones.R
import app.unsimpledev.appNotificaciones.adaptadores.AdaptadorHistorialMedico
import app.unsimpledev.appNotificaciones.adaptadores.AdaptadorHistorialPaciente
import app.unsimpledev.appNotificaciones.respuestasHttp.HistorialCitasMedicasResponse
import app.unsimpledev.appNotificaciones.utilidades.GlobalVariables
import com.android.volley.Request
import com.android.volley.RequestQueue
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
 * Use the [HistorialMedicoFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class HistorialMedicoFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null
    private lateinit var requestQueue: RequestQueue
    private var pIdPaciente: Int? = null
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
        val view = inflater.inflate(R.layout.fragment_historial_medico, container, false)
        val recyclerView: RecyclerView = view.findViewById(R.id.idReciclerHistorial)
        val layoutManagerVertical  = LinearLayoutManager(requireContext())

        val usuarioRecibido = arguments?.getParcelable<Usuario>("DatosActu")

        Log.i("morga_SSS", " ====> " + usuarioRecibido)
        pIdPaciente = usuarioRecibido!!.id_paciente
        Log.i("morga_SSS", " ====>Id_persona _Original " + usuarioRecibido)
        requestQueue = Volley.newRequestQueue(context);
        val jsonHistorialCita = JSONObject().apply {
            put("id_paciente", pIdPaciente)
        }

        val arraListItem: MutableList<Int> = mutableListOf()
        val arrListNroFicha: MutableList<Int> = mutableListOf()
        val arrListEspecialidad: MutableList<String> = mutableListOf()
        val arrListNombreMedico: MutableList<String> = mutableListOf()
        val arrListaFecha: MutableList<String> = mutableListOf()


        val jsonObjectRequest = JsonObjectRequest(
            Request.Method.POST, GlobalVariables.UriHistorialCitasMedicas, jsonHistorialCita,
            { response ->
                Log.i("GaryMorgaLiuca", " respuesta del pago " + response );
                val gson = Gson() // Asegúrate de tener la dependencia de Gson en tu archivo build.gradle
                val vResponse = gson.fromJson(response.toString(), HistorialCitasMedicasResponse::class.java)
                Log.i("GAryMorga", "  Respuesta ==> "  + vResponse);

                vResponse.arrListaCitaMedica.forEachIndexed{index , listaHistorial ->
                    arraListItem.add(index+1)
                    arrListNroFicha.add(listaHistorial.nro_ficha_medica!!)
                    arrListEspecialidad.add(listaHistorial.nombre_especialidad!!)
                    arrListNombreMedico.add(listaHistorial.paterno!!+ " " + listaHistorial.paterno!!+ " " + listaHistorial.materno )
                    arrListaFecha.add(listaHistorial.fecha!!)
                }

                layoutManagerVertical.orientation = LinearLayoutManager.VERTICAL
                recyclerView.layoutManager = layoutManagerVertical
                // Crea tu adaptador
                val adapter = AdaptadorHistorialPaciente(arraListItem, arrListNroFicha, arrListEspecialidad,arrListNombreMedico, arrListaFecha)
                // Asigna el adaptador al RecyclerView
                recyclerView.adapter = adapter
                requestQueue = Volley.newRequestQueue(requireContext())


            }, { error ->
                println("Error: ${error.message}")
            }
        )

        requestQueue.add(jsonObjectRequest);



        return view;
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment HistorialMedicoFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            HistorialMedicoFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}