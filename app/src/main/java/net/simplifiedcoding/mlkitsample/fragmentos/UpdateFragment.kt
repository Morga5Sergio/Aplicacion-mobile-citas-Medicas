package net.simplifiedcoding.mlkitsample.fragmentos

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import net.simplifiedcoding.mlkitsample.R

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


        // Obtener una referencia al botón desde el diseño inflado
        botonUpdate = view.findViewById(R.id.btnRegistro)

        // Configurar un OnClickListener para el botón
        botonUpdate.setOnClickListener {
            // Aquí puedes agregar la lógica que deseas realizar cuando se hace clic en el botón
            // Por ejemplo, puedes iniciar la actualización de datos
            actualizarDatos()
            mostrarToast("Datos actualizados")
        }

        return view
    }

    private fun actualizarDatos() {

        // Agrega la lógica de actualización de datos aquí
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