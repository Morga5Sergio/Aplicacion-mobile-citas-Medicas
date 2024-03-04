package app.unsimpledev.appNotificaciones.fragmentos

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import com.google.android.material.snackbar.Snackbar
import app.unsimpledev.appNotificaciones.R

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [PagoDentalFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class PagoDentalFragment : Fragment() {
    // TODO: Rename and change types of parameters

    private lateinit var butonPago: Button;
    private lateinit var NombrePaciente: EditText;
    private lateinit var FechaPago: EditText;
    private lateinit var MontoPagar: EditText;
    private lateinit var Especialidad: EditText;
    // private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            //param1 = it.getString(ARG_PARAM1)
            //param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view =  inflater.inflate(R.layout.fragment_pago_dental, container, false)
        butonPago = view.findViewById(R.id.buttonRegistrarPago)
        NombrePaciente = view.findViewById(R.id.editTextNombrePaciente)
        FechaPago = view.findViewById(R.id.editTextFechaPago)
        MontoPagar = view.findViewById(R.id.editTextMontoPagado)
        Especialidad = view.findViewById(R.id.editTextDescripcion)
        butonPago.setOnClickListener {
            if(!NombrePaciente.equals("") && !FechaPago.equals("") && !MontoPagar.equals("") && !Especialidad.equals("")){
                val snackbar2 = Snackbar.make(it, "El Pago se realizo con exito", 1500)
                snackbar2.show()
            }else {
                val snackbar2 = Snackbar.make(it, "no ingreso algunos Datos Ingrese los datos porfavor", 1500)
                snackbar2.show()
            }

        }
        return view
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment PagoDentalFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            PagoDentalFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}