package app.unsimpledev.appNotificaciones.adaptadores

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import app.unsimpledev.appNotificaciones.R


class Adaptadorpagos(private val arrItem: List<String>,
                     private val arrNroFecha: List<String>,
                     private val arrPago: List<String>,
): RecyclerView.Adapter<Adaptadorpagos.ViewHolderDatosCitaHistorial>() {

    var resId = 0

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int):ViewHolderDatosCitaHistorial {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_pago, parent, false)
        return ViewHolderDatosCitaHistorial(view)
    }

    override fun onBindViewHolder(holder: ViewHolderDatosCitaHistorial, position: Int) {
        val item = arrItem[position]
        val itemFicha = arrNroFecha[position]
        val itemNombreAfiliado = arrPago[position]
        holder.textNro.text = arrItem[position]
        // holder.textNroFecha.text = arrNroFecha[position]
        holder.textPago.text = arrPago[position]
    }

    override fun getItemCount(): Int {
        Log.i("Array Tamaño + " , " ==> "+  arrItem.size);
        return arrItem.size
    }

    inner class ViewHolderDatosCitaHistorial(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val textNro: TextView = itemView.findViewById(R.id.idNroPago)
        //val textNroFecha: TextView = itemView.findViewById(R.id.idFechaPago)
        val textPago: TextView = itemView.findViewById(R.id.idPago)


    }
}