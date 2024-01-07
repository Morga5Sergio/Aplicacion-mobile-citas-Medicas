package net.simplifiedcoding.mlkitsample.adaptadores

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import android.view.LayoutInflater
import android.view.ViewGroup
import net.simplifiedcoding.mlkitsample.R


class AdaptadorCitaMedica (private val dataList: List<String>) : RecyclerView.Adapter<AdaptadorCitaMedica.ViewHolder>() {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textViewItem: TextView = itemView.findViewById(R.id.id_numeroFicha)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_list, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = dataList[position]
        holder.textViewItem.text = item
    }

    override fun getItemCount(): Int {
        return dataList.size
    }
}