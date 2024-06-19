package app.unsimpledev.appNotificaciones.fragmentos

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import app.unsimpledev.appNotificaciones.R
import app.unsimpledev.appNotificaciones.adaptadores.AdaptadorCitaMedica
import app.unsimpledev.appNotificaciones.adaptadores.AdaptadorHistorialMedico
import app.unsimpledev.appNotificaciones.respuestasHttp.HistorialCitasMedicasResponse
import app.unsimpledev.appNotificaciones.respuestasHttp.MensajeRespuesta
import app.unsimpledev.appNotificaciones.utilidades.GlobalVariables
import com.android.volley.Request
import com.android.volley.RequestQueue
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
 * Use the [HistorialMedicoFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class HistorialMedicoFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null
    private lateinit var requestQueue: RequestQueue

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

      /*  val dataList = listOf("1", "2", "3", "4", "5")
        val dataListEspecialidades = listOf("Estetica Dental", "Extracciones", "Pediatria dental", "Implante dental", "Ortodoncia")
        val dataListIdEspecialidad = listOf("0", "1", "2", "3", "4")
        val dataListImagenes: MutableList<Int> = mutableListOf()

        // Datos para el historial

        val arrItem = ArrayList<String>()
        val arrNroFicha = ArrayList<String>()
        val arrNombreAFILIADO = ArrayList<String>()
        val arrNombreMedico = ArrayList<String>()
        val arrFecha = ArrayList<String>()
        var arrNombreEspecialidad = ArrayList<String>()

        arrItem.add("1")
        arrNroFicha.add("1")
        arrNombreAFILIADO.add("Ortodoncia")
        arrNombreMedico.add("Rildon Blanco")
        arrFecha.add("4/01/2024")
        // TODO -----------------------------------------------------------
        arrItem.add("2")
        arrNroFicha.add("4")
        arrNombreAFILIADO.add("Ortodoncia")
        arrNombreMedico.add("Esther Chambi")
        arrFecha.add("4/01/2024")

        arrItem.add("3")
        arrNroFicha.add("4")
        arrNombreAFILIADO.add("Ortodoncia")
        arrNombreMedico.add("Esther Chambi")
        arrFecha.add("4/01/2024")

        arrItem.add("4")
        arrNroFicha.add("4")
        arrNombreAFILIADO.add("Extracciones")
        arrNombreMedico.add("Esther Chambi")
        arrFecha.add("4/01/2024")
        arrItem.add("2")

        arrNroFicha.add("5")
        arrNombreAFILIADO.add("Curaciones")
        arrNombreMedico.add("Esther Chambi")
        arrFecha.add("4/01/2024")

        arrItem.add("1")
        arrNroFicha.add("1")
        arrNombreAFILIADO.add("Ortodoncia")
        arrNombreMedico.add("Rildon Blanco")
        arrFecha.add("4/01/2024")
        // TODO -----------------------------------------------------------
        arrItem.add("2")
        arrNroFicha.add("4")
        arrNombreAFILIADO.add("Ortodoncia")
        arrNombreMedico.add("Esther Chambi")
        arrFecha.add("4/01/2024")

        arrItem.add("3")
        arrNroFicha.add("4")
        arrNombreAFILIADO.add("Ortodoncia")
        arrNombreMedico.add("Esther Chambi")
        arrFecha.add("4/01/2024")

        arrItem.add("4")
        arrNroFicha.add("4")
        arrNombreAFILIADO.add("Extracciones")
        arrNombreMedico.add("Esther Chambi")
        arrFecha.add("4/01/2024")
        arrItem.add("2")

        arrNroFicha.add("5")
        arrNombreAFILIADO.add("Curaciones")
        arrNombreMedico.add("Esther Chambi")
        arrFecha.add("4/01/2024")

        Log.i("Datos=>", " ==>  " + arrItem   + " Arra Medico" + arrNroFicha);
*/

        val recyclerView: RecyclerView = view.findViewById(R.id.idReciclerHistorial)

        /* val spanCount = 2 // Número de columnas en el grid
         val gridLayoutManager = GridLayoutManager(requireContext(), spanCount)*/

        val layoutManagerVertical  = LinearLayoutManager(requireContext())
        requestQueue = Volley.newRequestQueue(context);
        val jsonHistorialCita = JSONObject().apply {
            put("id_paciente", 1)
            /*put("a_cuenta", vEditPagoCuentaCuota.text.toString())
            put("debe", vEditpagoDebeCuota!!.text.toString())
            put("fecha_pago", vEditPagoFecha!!.text.toString())*/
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
                    arraListItem.add(index)
                    arrListNroFicha.add(listaHistorial.nro_ficha_medica!!)
                    arrListEspecialidad.add(listaHistorial.nombre_especialidad!!)
                    arrListNombreMedico.add(listaHistorial.paterno!!+ " " + listaHistorial.paterno!!+ " " + listaHistorial.materno )
                    arrListaFecha.add("12-5-30")
                }

                layoutManagerVertical.orientation = LinearLayoutManager.VERTICAL
                recyclerView.layoutManager = layoutManagerVertical
                // Crea tu adaptador
                val adapter = AdaptadorHistorialMedico(arraListItem, arrListNroFicha, arrListEspecialidad,arrListNombreMedico, arrListaFecha)
                // Asigna el adaptador al RecyclerView
                recyclerView.adapter = adapter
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