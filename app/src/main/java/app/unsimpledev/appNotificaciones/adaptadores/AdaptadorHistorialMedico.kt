package app.unsimpledev.appNotificaciones.adaptadores

import android.content.Context
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import app.unsimpledev.appNotificaciones.R
import app.unsimpledev.appNotificaciones.actividades.FichaActivity


class AdaptadorHistorialMedico(private val arrItem: List<String>,
                               private val arrNroFicha: List<String>,
                               private val arrNombreAFILIADO: List<String>,
                               private val arrNombreMedico: List<String>,
                               private val arrFecha: List<String>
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

        holder.textNro.text = arrItem[position]
        holder.textNroFicha.text = arrNroFicha[position]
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

    inner class ViewHolderDatosCitaHistorial(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val textNro: TextView = itemView.findViewById(R.id.idNro)
        val textNroFicha: TextView = itemView.findViewById(R.id.idNroFicha)
        val textIdAfiliado: TextView = itemView.findViewById(R.id.idAfiliado)
        val textIdMedico: TextView = itemView.findViewById(R.id.idMedico)
        val textIdFecha: TextView = itemView.findViewById(R.id.idFecha)
        //private val context: Context = itemView.context


    }
}