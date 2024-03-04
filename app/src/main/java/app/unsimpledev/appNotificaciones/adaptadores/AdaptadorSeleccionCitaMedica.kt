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
import app.unsimpledev.appNotificaciones.R
import androidx.recyclerview.widget.RecyclerView
import app.unsimpledev.appNotificaciones.actividades.FichaActivity
import app.unsimpledev.appNotificaciones.actividades.SeleccionCitaActivity

class AdaptadorSeleccionCitaMedica(private val dataListIdDoctor: List<Int>,
                                   private val dataList: List<String>,
                                   private val diaList:List<Int>,
                                   private val dataListHorarioManana: List<String>,
                                   private val vFechaActualServidor: String,
                                   private val vListFichaMedica:List<Int>,):RecyclerView.Adapter<AdaptadorSeleccionCitaMedica.ViewHolderDatosCita>() {

    var resId = 0

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int):ViewHolderDatosCita {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_reserva, parent, false)
        return ViewHolderDatosCita(view)
    }

    override fun onBindViewHolder(holder: ViewHolderDatosCita, position: Int) {
        val item = dataList[position]
        holder.tituloMedico.text = item
        holder.textViewMedicoHorario.text = this.dataListHorarioManana[position]
        holder.checkBoxLunes.isChecked = this.diaList[position] == 1
        holder.checkBoxMartes.isChecked = this.diaList[position] == 2
        holder.checkBoxMiercoles.isChecked = this.diaList[position] == 3
        holder.checkboxJueves.isChecked = this.diaList[position] == 4
        holder.checkBoxViernes.isChecked = this.diaList[position] == 5
        holder.checkBoxSabado.isChecked = this.diaList[position] == 6
        holder.txtNroFicha.setText(vListFichaMedica[position].toString()+" ")
        //holder.checkBoxDomingo.isChecked = this.diaList[position] == 7

        /*holder.ButtonViewItem.setBackgroundResource(dataListImagenes.get(position))
        holder.textViewTitulo.setText(dataListEspecialidades.get(position))*/
    }

    override fun getItemCount(): Int {
        return dataList.size
    }

    inner class ViewHolderDatosCita(itemView: View) : RecyclerView.ViewHolder(itemView) , View.OnClickListener {

        /*val textViewItem: TextView = itemView.findViewById(R.id.id_numeroFicha)
        val textViewTitulo: TextView = itemView.findViewById(R.id.id_tv_titulo)
        val ButtonViewItem: Button = itemView.findViewById(R.id.idButtonEspecialidad)*/

        private val context: Context = itemView.context
        val tituloMedico: TextView = itemView.findViewById(R.id.idMedico)
        val textViewMedicoHorario:TextView  = itemView.findViewById(R.id.idMedicoHorario)
        var checkBoxLunes: CheckBox = itemView.findViewById(R.id.checkBoxLunes);
        val checkBoxMartes: CheckBox  = itemView.findViewById(R.id.checkBoxMartes)
        val checkBoxMiercoles :CheckBox = itemView.findViewById(R.id.checkBoxMiercoles)
        val checkboxJueves :CheckBox = itemView.findViewById(R.id.checkBoxJueves)
        val checkBoxViernes :CheckBox = itemView.findViewById(R.id.checkBoxViernes)
        val checkBoxSabado :CheckBox = itemView.findViewById(R.id.checkBoxSabado)
       // val checkBoxDomingo :CheckBox = itemView.findViewById(R.id.checkBoxDomingo)
        val txtNroFicha: TextView = itemView.findViewById(R.id.idNroFicha)

        val textViewLunes: TextView = itemView.findViewById(R.id.idTextLunes)
        val textViewMartes: TextView = itemView.findViewById(R.id.idTextMartes)
        val textViewMiercoles: TextView = itemView.findViewById(R.id.idTextMiercoles)
        val textViewJueves: TextView = itemView.findViewById(R.id.idTextJueves)
        val textViewViernes: TextView = itemView.findViewById(R.id.idTextViernes)
        val textViewSabado: TextView = itemView.findViewById(R.id.idTextSabado)
        //val textViewDomingo: TextView = itemView.findViewById(R.id.idTextDomingo)

        val boton :Button = itemView.findViewById(R.id.btnValidat)

        init {
            // Asignar el listener de clic al botón
            setOnClickListeners()
        }

        private fun setOnClickListeners() {
            boton.setOnClickListener(this)
        }
        override fun onClick(v: View) {
            when (v.id) {
                R.id.btnValidat -> {
                    Log.i("Prueba", "Le da click fasd")

                    val intent = Intent(context, FichaActivity::class.java)
                    intent.putExtra("nombreMedico", dataList[adapterPosition])
                    intent.putExtra("dia", diaList[adapterPosition])
                    intent.putExtra("horario", dataListHorarioManana[adapterPosition])
                    intent.putExtra("idDoctor", dataListIdDoctor[adapterPosition])
                    intent.putExtra("fechaActualServidor", vFechaActualServidor)
                    intent.putExtra("vNroFicha", vListFichaMedica[adapterPosition])

                    context.startActivity(intent)

                    // intent.putExtra("id_especialidad", dataList[adapterPosition])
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