package net.simplifiedcoding.mlkitsample.adaptadores

import android.content.Context
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import net.simplifiedcoding.mlkitsample.R
import net.simplifiedcoding.mlkitsample.actividades.SeleccionCitaActivity


class AdaptadorCitaMedica(private val dataList: List<String>,
                          private val dataListImagenes: List<Int>,
                          private val dataListEspecialidades: List<String>) : RecyclerView.Adapter<AdaptadorCitaMedica.ViewHolderDatos>() {

    var resId = 0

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
            // Asignar el listener de clic al botón
            setOnClickListeners()
        }

        private fun setOnClickListeners() {
            ButtonViewItem.setOnClickListener(this)
        }
        override fun onClick(v: View) {
            when (v.id) {
                R.id.idButtonEspecialidad -> {
                    val intent = Intent(context, SeleccionCitaActivity::class.java)
                    context.startActivity(intent)
                    Log.i("Prueba", "Le da click fasd")
                    /*val intent = Intent(context, DetallesActivity::class.java)
                    intent.putExtra("Nombre", tituloTv.text)
                    intent.putExtra("IdEspecialidad", getArrayListIdEspecialidad()[adapterPosition])
                    intent.putExtra("matriculaAfi", getMatricula())
                    intent.putExtra("nombreAfi", getNombreAfi())
                    intent.putExtra("nombreEspe", getNombreEspecialidad())
                    intent.putExtra("longitudBeneficiario", getLongitudBeneficiario().toString())
                    intent.putExtra("paternoAfi", getPaternoAfi())
                    intent.putExtra("maternoAfi", getMaternoAfi())
                    context.startActivity(intent)*/
                }
            }
        }
    }
}