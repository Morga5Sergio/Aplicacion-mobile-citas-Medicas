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
import app.unsimpledev.appNotificaciones.actividades.SeleccionCitaActivity


class AdaptadorCitaMedica(private val dataList: List<String>,
                          private val dataListImagenes: List<Int>,
                          private val dataListEspecialidades: List<String>,
                          private val vIdPersona: Int) : RecyclerView.Adapter<AdaptadorCitaMedica.ViewHolderDatos>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolderDatos {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_list, parent, false)
        return ViewHolderDatos(view)
    }

    override fun onBindViewHolder(holder: ViewHolderDatos, position: Int) {
        val item = dataList[position]
        holder.textViewItem.text = item
        holder.ButtonViewItem.setBackgroundResource(dataListImagenes.get(position))
        holder.textViewTitulo.setText(dataListEspecialidades.get(position))
    }

    override fun getItemCount(): Int {
        return dataList.size
    }
    inner class ViewHolderDatos(itemView: View) : RecyclerView.ViewHolder(itemView) , View.OnClickListener {

        private val context: Context = itemView.context
        val textViewItem: TextView = itemView.findViewById(R.id.id_numeroFicha)
        val textViewTitulo: TextView = itemView.findViewById(R.id.id_tv_titulo)
        val ButtonViewItem: Button = itemView.findViewById(R.id.idButtonEspecialidad)

        init {
            setOnClickListeners()
        }

        private fun setOnClickListeners() {
            ButtonViewItem.setOnClickListener(this)
        }
        override fun onClick(v: View) {
            when (v.id) {
                R.id.idButtonEspecialidad -> {
                    Log.i("Datoss", " ==>S " + dataList[adapterPosition])
                    val intent = Intent(context, SeleccionCitaActivity::class.java)

                    intent.putExtra("id_especialidad", dataList[adapterPosition])
                    intent.putExtra("id_persona", vIdPersona)
                    intent.putExtra("nombre_especialidad", dataListEspecialidades[adapterPosition])
                    //intent.putExtra("otro_dato", "valor") // P
                    context.startActivity(intent)
                }
            }
        }
    }
}