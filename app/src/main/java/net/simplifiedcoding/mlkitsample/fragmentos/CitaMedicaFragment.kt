package net.simplifiedcoding.mlkitsample.fragmentos

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import net.simplifiedcoding.mlkitsample.R
import net.simplifiedcoding.mlkitsample.adaptadores.AdaptadorCitaMedica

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

        // Lista de datos

        val dataList = listOf("1", "2", "3", "4", "5")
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


        val recyclerView: RecyclerView = view.findViewById(R.id.idReciclerCitaMedica)

        val spanCount = 2 // Número de columnas en el grid
        val gridLayoutManager = GridLayoutManager(requireContext(), spanCount)
        recyclerView.layoutManager = gridLayoutManager
        // Crea tu adaptador
        val adapter = AdaptadorCitaMedica(dataList, dataListImagenes, dataListEspecialidades)
        // Asigna el adaptador al RecyclerView
        recyclerView.adapter = adapter
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_cita_medica, container, false)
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