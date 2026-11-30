package com.example.myapplication

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class SofaAdapter(val context: Context) : RecyclerView.Adapter<SofaHolder>(){

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SofaHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_view, parent, false)
        return SofaHolder(view)
    }

    override fun onBindViewHolder(
        holder: SofaHolder,
        position: Int
    ) {
        val item = SofaList[position]
        holder.iconImg.setImageResource(item.ImageRes)
        holder.tvName.text = item.Name
        holder.tvDes.text = item.Des
        holder.tvPri.text = item.Price
        holder.itemView.setOnClickListener {
            val intent = Intent(context, SofaDetail::class.java).apply {
                putExtra("IMG", item.ImageRes)
                putExtra("NAME", item.Name)
                putExtra("DES", item.Des)
                putExtra("PRICE", item.Price)
            }
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return SofaList.size
    }
}