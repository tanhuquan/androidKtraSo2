package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class UpdateActivity : AppCompatActivity() {
    private lateinit var Icon : ImageView
    private lateinit var editName: EditText
    private lateinit var editDes : EditText
    private lateinit var editPrice : EditText
    private lateinit var btnBack: Button
    private lateinit var btnUpdate: Button
    lateinit var adapter: SofaAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_update)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        Icon = findViewById(R.id.icon)
        editName = findViewById(R.id.edtName)
        editDes = findViewById(R.id.edtDes)
        editPrice = findViewById(R.id.edtPrice)
        btnBack = findViewById(R.id.btnBack)
        btnUpdate = findViewById(R.id.btnUpdate)
        adapter = SofaAdapter(this)

        val icon_img = intent.getIntExtra("IMG", R.drawable.img)
        val name = intent.getStringExtra(
            "NAME")
        val des = intent.getStringExtra("DES")
        val price = intent.getStringExtra("PRICE")

        Icon.setImageResource(icon_img)
        editName.setText(name)
        editDes.setText(des)
        editPrice.setText(price)

        btnBack.setOnClickListener {
            finish()
        }
        btnUpdate.setOnClickListener {
            val updatedName = editName.text.toString()
            val updatedDes = editDes.text.toString()
            val updatedPrice = editPrice.text.toString()

            lifecycleScope.launch {
                withContext(Dispatchers.IO) {
                    val db = Room.databaseBuilder(applicationContext, SofaDB::class.java, "sofa").build()
                    if (updatedName == name) {
                        val sofa = Sofa(updatedName, updatedDes, updatedPrice, icon_img)
                        db.sofaDao().update(sofa)
                    } else {
                        val oldSofa = Sofa(name.toString(), des.toString(), price.toString(), icon_img)
                        val newSofa = Sofa(updatedName, updatedDes, updatedPrice, icon_img)
                        db.sofaDao().delete(oldSofa)
                        db.sofaDao().insert(newSofa)
                    }
                    db.close()
                }
                finish()
            }
        }
    }
}