package com.example.myapplication

import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SofaHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val iconImg = itemView.findViewById<ImageView>(R.id.icon)
    val tvName = itemView.findViewById<TextView>(R.id.txtName)
    val tvDes = itemView.findViewById<TextView>(R.id.txtDes)
    val tvPri = itemView.findViewById<TextView>(R.id.txtPrice)

    val btnUpdate = itemView.findViewById<Button>(R.id.btnUpdate)
}

val iconList = listOf(
    R.drawable.img,
    R.drawable.img_1,
    R.drawable.img_2,
    R.drawable.img_3
)

data class SofaDic(
    val Name: String,
    val Des: String,
    val Price: String,
    val ImageRes: Int = iconList.random()
)

var SofaList = mutableListOf<SofaDic>(
    SofaDic("Sofa gi do","sofa se ra sao gia ca nhu nao hop li ra sao","123.000.000 VND"),
    SofaDic("Sofa gi do 2","sofa se ra sao gia ca nhu nao hop li ra sao","113.000.000 VND")
)