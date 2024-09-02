package app.unsimpledev.appNotificaciones.fragmentos


import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.Response
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.google.gson.Gson
import app.unsimpledev.appNotificaciones.R
import app.unsimpledev.appNotificaciones.adaptadores.AdaptadorCitaMedica
import app.unsimpledev.appNotificaciones.adaptadores.AdaptadorListaPaceintes
import app.unsimpledev.appNotificaciones.respuestasHttp.Doctor
import app.unsimpledev.appNotificaciones.respuestasHttp.ListaEspecialidades
import app.unsimpledev.appNotificaciones.respuestasHttp.ListaPacientesResponse
import app.unsimpledev.appNotificaciones.utilidades.GlobalVariables

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [ListaPacientesFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class ListaPacientesFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var urlPacientes: String? = null
    private var recyclerView: RecyclerView? = null
    private var vTextView: TextView? =null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            // param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_lista_pacientes, container, false)
        Log.i("GaryMorga", " ==> Datos del Doctor")
        var requestQueue: RequestQueue = Volley.newRequestQueue(context)
        val DatosDoctor = arguments?.getParcelable<Doctor>("DatosDoctor")
        urlPacientes = GlobalVariables.UriListaPacientes
        recyclerView = view.findViewById(R.id.idReciclerListaPacientes)
        vTextView = view.findViewById(R.id.idNombreDoctor)
        Log.i("GaryMorga"," Datos ==> " + DatosDoctor!!.nombre + " " + DatosDoctor!!.materno + " "+ DatosDoctor!!.paterno)
        vTextView!!.setText("Doctor: " +  DatosDoctor!!.nombre + " " + DatosDoctor!!.materno + " "+ DatosDoctor!!.paterno)
        val dataListItem: MutableList<Int> = mutableListOf()
        val dataListNombre: MutableList<String> = mutableListOf()
        val dataListPaterno: MutableList<String> = mutableListOf()
        val dataListMaterno: MutableList<String> = mutableListOf()
        val dataListGenero: MutableList<String> = mutableListOf()
        // DatosDoctor.
        // Log.i("GaryMorga", " ===> Doctor ")
        val jsonObjectRequest = JsonObjectRequest(
            Request.Method.GET, urlPacientes, null,{
                response ->
                val gson = Gson() // Asegúrate de tener la dependencia de Gson en tu archivo build.gradle
                val vEspecialidades = gson.fromJson(response.toString(), ListaPacientesResponse::class.java)

                vEspecialidades.arrListaPacientes.forEachIndexed { index, listaPacientes ->
                    dataListItem.add(index+1)
                    dataListNombre.add(listaPacientes.nombre+"")
                    dataListPaterno.add(listaPacientes.paterno+"")
                    dataListMaterno.add(listaPacientes.materno+"")
                    dataListGenero.add(listaPacientes.genero+"")
                }
                val layoutManagerVertical  = LinearLayoutManager(requireContext())
                layoutManagerVertical.orientation = LinearLayoutManager.VERTICAL
                recyclerView!!.layoutManager = layoutManagerVertical
                // Crea tu adaptador
                val adapter = AdaptadorListaPaceintes(dataListItem,dataListNombre, dataListPaterno, dataListMaterno, dataListGenero)
                // Asigna el adaptador al RecyclerView
                recyclerView!!.adapter = adapter
                Log.i("GaryMorga", " ===>Lista de Especialidades ==> " + vEspecialidades );

            },
            Response.ErrorListener { error ->
                // Handle error
                Log.e("Error", "Error occurred", error)
            }
        )
        requestQueue.add(jsonObjectRequest)


        val recyclerView: RecyclerView = view.findViewById(R.id.idReciclerListaPacientes)

        val layoutManagerVertical  = LinearLayoutManager(requireContext())
        layoutManagerVertical.orientation = LinearLayoutManager.VERTICAL
        recyclerView.layoutManager = layoutManagerVertical
        return view;
    }



    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment ListaPacientesFragment.
         */
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment ListaPacientesFragment.
         */

        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            ListaPacientesFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}