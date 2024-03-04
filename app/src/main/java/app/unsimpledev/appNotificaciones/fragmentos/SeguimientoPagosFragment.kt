package app.unsimpledev.appNotificaciones.fragmentos

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import app.unsimpledev.appNotificaciones.R
import app.unsimpledev.appNotificaciones.adaptadores.AdaptadorHistorialMedico
import app.unsimpledev.appNotificaciones.adaptadores.Adaptadorpagos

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
    private lateinit var spinerPagos: Spinner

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
        val languages = resources.getStringArray(R.array.Languages)
        spinerPagos = view.findViewById(R.id.idSpinnerEstadoCivil)

        // Crear un ArrayAdapter usando el array de opciones y un diseño predefinido
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, languages)

        // Especificar el diseño para mostrar las opciones (opcional)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        // Asignar el adaptador al Spinner
        spinerPagos.adapter = adapter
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


        val recyclerView: RecyclerView = view.findViewById(R.id.idReciclerPagos)

        val layoutManagerVertical  = LinearLayoutManager(requireContext())
        layoutManagerVertical.orientation = LinearLayoutManager.VERTICAL
        recyclerView.layoutManager = layoutManagerVertical

        val adapter = Adaptadorpagos(arrItem, arrNroFicha, arrNombreAFILIADO)
        // Asigna el adaptador al RecyclerView
        recyclerView.adapter = adapter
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
}