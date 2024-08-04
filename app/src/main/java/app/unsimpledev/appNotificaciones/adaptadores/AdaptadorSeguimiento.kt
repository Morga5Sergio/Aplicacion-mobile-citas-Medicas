package app.unsimpledev.appNotificaciones.adaptadores

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import app.unsimpledev.appNotificaciones.R

class AdaptadorSeguimiento (private val arrItem: MutableList<Int>,
                            private val arrFecha: MutableList<String>,
                            private val arrDescripcion: MutableList<String>
): RecyclerView.Adapter<AdaptadorSeguimiento.ViewHolderDatosCitaHistorial>() {

    var resId = 0

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int):ViewHolderDatosCitaHistorial {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_seguimiento, parent, false)
        return ViewHolderDatosCitaHistorial(view)
    }

    override fun onBindViewHolder(holder: ViewHolderDatosCitaHistorial, position: Int) {
        val item = arrItem[position]
        val itemFecha = arrFecha[position]
        val itemDescripcion = arrDescripcion[position]


        holder.textNro.text = arrItem[position].toString()
        holder.textFecha.text = itemFecha
        holder.textDescripcion.text = itemDescripcion
        /*holder.textIdMedico.text = arrNombreMedico[position]
        holder.textIdFecha.text = arrFecha[position]*/


        /*holder.ButtonViewItem.setBackgroundResource(dataListImagenes.get(position))
        holder.textViewTitulo.setText(dataListEspecialidades.get(position))*/
    }

    override fun getItemCount(): Int {
        Log.i("Array Tamaño + " , " ==> "+  arrItem.size);
        return arrItem.size
    }

    inner class ViewHolderDatosCitaHistorial(itemView: View) : RecyclerView.ViewHolder(itemView){
        private val context: Context = itemView.context
        val textNro: TextView = itemView.findViewById(R.id.txtNumeralGet)
        val textFecha: TextView = itemView.findViewById(R.id.txtFecha)
        val textDescripcion: TextView = itemView.findViewById(R.id.cTextDescripcion)

        /* init {
             setOnClickListeners()
         }*/
        /* private fun setOnClickListeners() {
             btnVer.setOnClickListener(this)
         }*/

        /* override fun onClick(p0: View?) {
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

         }*/
    }
}