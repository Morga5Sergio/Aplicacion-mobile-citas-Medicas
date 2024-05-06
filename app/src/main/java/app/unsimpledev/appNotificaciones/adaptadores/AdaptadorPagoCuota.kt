package app.unsimpledev.appNotificaciones.adaptadores

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import app.unsimpledev.appNotificaciones.R

class AdaptadorPagoCuota( private val dataListAcuenta: List<String>,
                          private val dataListdebe: List<String>,
                          private val dataListFecha: List<String>
): RecyclerView.Adapter<AdaptadorPagoCuota.ViewHolderPagoDebe>() {

    var resId = 0

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int):ViewHolderPagoDebe {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_pago_fecha, parent, false)
        return ViewHolderPagoDebe(view)
    }

    override fun onBindViewHolder(holder: ViewHolderPagoDebe, position: Int) {
        val item = dataListAcuenta[position]

        //holder.textNro.text = item.toString()
        holder.textAcuenta.text = dataListAcuenta[position]
        holder.textDebe.text = dataListdebe[position]
        holder.textFechapagoDebe.text = dataListFecha[position]
        // holder.textGenero.text = dataListGenero[position]

    }

    override fun getItemCount(): Int {

        return dataListAcuenta.size
    }

    inner class ViewHolderPagoDebe(itemView: View) : RecyclerView.ViewHolder(itemView) {

        // val textNro: TextView = itemView.findViewById(R.id.idNroPa)
        val textAcuenta: TextView = itemView.findViewById(R.id.txtACuenta)
        val textDebe: TextView = itemView.findViewById(R.id.txtDebe)
        val textFechapagoDebe: TextView = itemView.findViewById(R.id.txt_fecha_update)
        // val textGenero: TextView = itemView.findViewById(R.id.idGeneroPa)
        //private val context: Context = itemView.context


    }
}