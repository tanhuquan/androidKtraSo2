package com.example.myapplication

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import androidx.room.Room
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

class SofaAdapter(val context: Context) : RecyclerView.Adapter<SofaHolder>() {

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
        holder.itemView.setOnLongClickListener {
            val currentPosition = holder.adapterPosition
            if (currentPosition != RecyclerView.NO_POSITION) {
                val item = SofaList[currentPosition]
                SofaList.removeAt(currentPosition)
                notifyItemRemoved(currentPosition)
                onDelete(item)
            }
            return@setOnLongClickListener true
        }

        holder.btnUpdate.setOnClickListener {
            val intent = Intent(context, UpdateActivity::class.java).apply {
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

//    fun Ondelete(item: Sofa){
//        GlobalScope.launch(Dispatchers.IO) {
//            val db = Room.databaseBuilder(
//                context,
//                SofaDB::class.java,
//                "sofa"
//            ).build()
//
//            db.sofaDao().delete(item)
//            db.close()
//        }
//}

    fun onDelete(item: SofaDic) {
        GlobalScope.launch(Dispatchers.IO) {
            val db = Room.databaseBuilder(
                context,
                SofaDB::class.java,
                "sofa"
            ).build()

            val sofa = Sofa(item.Name, item.Des, item.Price, item.ImageRes)
            db.sofaDao().delete(sofa)
            db.close()
        }
    }
}

