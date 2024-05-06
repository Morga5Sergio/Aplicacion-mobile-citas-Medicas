package app.unsimpledev.appNotificaciones.adaptadores

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import app.unsimpledev.appNotificaciones.R


    class AdaptadorListaPaceintes( private val dataListItem: List<Int>,
                                   private val dataListNombre: List<String>,
                               private val dataListPaterno: List<String>,
                               private val dataListMaterno: List<String>,
                               private val dataListGenero: List<String>
): RecyclerView.Adapter<AdaptadorListaPaceintes.ViewHolderDatosCitaHistorial>() {

    var resId = 0

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int):ViewHolderDatosCitaHistorial {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_list_paciente, parent, false)
        return ViewHolderDatosCitaHistorial(view)
    }

    override fun onBindViewHolder(holder: ViewHolderDatosCitaHistorial, position: Int) {
        val item = dataListItem[position]

        holder.textNro.text = item.toString()
        holder.textNombrePaciente.text = dataListNombre[position]
        holder.textPaterno.text = dataListPaterno[position]
        holder.textMaterno.text = dataListMaterno[position]
        holder.textGenero.text = dataListGenero[position]

    }

    override fun getItemCount(): Int {

        return dataListItem.size
    }

    inner class ViewHolderDatosCitaHistorial(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val textNro: TextView = itemView.findViewById(R.id.idNroPa)
        val textNombrePaciente: TextView = itemView.findViewById(R.id.NombrePaciente)
        val textPaterno: TextView = itemView.findViewById(R.id.idPaternoPa)
        val textMaterno: TextView = itemView.findViewById(R.id.idMaterno)
        val textGenero: TextView = itemView.findViewById(R.id.idGeneroPa)
        //private val context: Context = itemView.context


    }
}