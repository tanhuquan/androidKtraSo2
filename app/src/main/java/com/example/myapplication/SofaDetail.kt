package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SofaDetail : AppCompatActivity() {
    private lateinit var imgIcon: ImageView
    private lateinit var tvName: TextView
    private lateinit var tvDes: TextView
    private lateinit var tvPrice: TextView
    private lateinit var btnBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sofa_detail)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        imgIcon = findViewById(R.id.icon)
        tvName = findViewById(R.id.tvName)
        tvDes = findViewById(R.id.tvDes)
        tvPrice = findViewById(R.id.tvPrice)
        btnBack = findViewById(R.id.btnBack)

        val imgRes = intent.getIntExtra("IMG", R.drawable.img)
        val name = intent.getStringExtra("NAME")
        val des = intent.getStringExtra("DES")
        val price = intent.getStringExtra("PRICE")

        imgIcon.setImageResource(imgRes)
        tvName.text = name
        tvDes.text = des
        tvPrice.text = price

        btnBack.setOnClickListener {
            finish()
        }

    }
}