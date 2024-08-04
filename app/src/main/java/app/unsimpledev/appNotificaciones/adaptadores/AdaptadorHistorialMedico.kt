package app.unsimpledev.appNotificaciones.adaptadores

import android.content.Context
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import app.unsimpledev.appNotificaciones.R
import app.unsimpledev.appNotificaciones.actividades.SeguimientoPaciente
import app.unsimpledev.appNotificaciones.actividades.SeleccionCitaActivity

class AdaptadorHistorialMedico(private val arrItem: MutableList<Int>,
                               private val arrNroFicha: MutableList<Int>,
                               private val arrNombreAFILIADO: List<String>,
                               private val arrNombreMedico: List<String>,
                               private val arrFecha: List<String>,
                               private val arrIdCitaMedica: MutableList<Int>,
                               private val vIdPaciente: Int,
                               private val vIdDoctor: Int
): RecyclerView.Adapter<AdaptadorHistorialMedico.ViewHolderDatosCitaHistorial>() {

    var resId = 0

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int):ViewHolderDatosCitaHistorial {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_historial, parent, false)
        return ViewHolderDatosCitaHistorial(view)
    }

    override fun onBindViewHolder(holder: ViewHolderDatosCitaHistorial, position: Int) {
        val item = arrItem[position]
        val itemFicha = arrNroFicha[position]
        val itemNombreAfiliado = arrNombreAFILIADO[position]
        val itemNombreMedico = arrNombreMedico[position]
        val itemFecha = arrFecha[position]

        holder.textNro.text = arrItem[position].toString()
        holder.textNroFicha.text = arrNroFicha[position].toString()
        holder.textIdAfiliado.text = arrNombreAFILIADO[position]
        holder.textIdMedico.text = arrNombreMedico[position]
        holder.textIdFecha.text = arrFecha[position]


        /*holder.ButtonViewItem.setBackgroundResource(dataListImagenes.get(position))
        holder.textViewTitulo.setText(dataListEspecialidades.get(position))*/
    }

    override fun getItemCount(): Int {
        Log.i("Array Tamaño + " , " ==> "+  arrItem.size);
        return arrItem.size
    }

    // O para limpiar los datos
    fun clearData() {
        arrItem.clear()
        arrNroFicha.clear()
        /*arrNombreAFILIADO.clear()
        arrNombreMedico.clear()
        arrFecha.clear()*/
        arrIdCitaMedica.clear()
        notifyDataSetChanged()
    }

    inner class ViewHolderDatosCitaHistorial(itemView: View) : RecyclerView.ViewHolder(itemView),
        View.OnClickListener {
        private val context: Context = itemView.context
        val textNro: TextView = itemView.findViewById(R.id.txtNumeralGet)
        val textNroFicha: TextView = itemView.findViewById(R.id.txtFichaMedicaG)
        val textIdAfiliado: TextView = itemView.findViewById(R.id.cTextNomEspecialidad)
        val textIdMedico: TextView = itemView.findViewById(R.id.txtNomMedico)
        val textIdFecha: TextView = itemView.findViewById(R.id.txt_Fecha)
        val btnVer: Button = itemView.findViewById(R.id.Registrar_e)
        init {
            setOnClickListeners()
        }
        private fun setOnClickListeners() {
            btnVer.setOnClickListener(this)
        }

        override fun onClick(p0: View?) {
            Log.i("GARyMor", " Entra Aqui para descarga ")
            val intent = Intent(context, SeguimientoPaciente::class.java)


            intent.putExtra("nombrePaciente", arrNombreAFILIADO[adapterPosition])
            intent.putExtra("nombreDoctor", arrNombreMedico[adapterPosition])
            intent.putExtra("idCitaMedica", arrIdCitaMedica[adapterPosition])
            intent.putExtra("idPaciente", vIdPaciente)
            intent.putExtra("idDoctor", vIdDoctor)
            //intent.putExtra("", dataListEspecialidades[adapterPosition])
            //intent.putExtra("otro_dato", "valor") // P
            context.startActivity(intent)

        }
    }
}