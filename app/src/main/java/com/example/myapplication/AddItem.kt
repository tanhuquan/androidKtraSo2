package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class AddItem : AppCompatActivity() {
    lateinit var edtName : EditText
    lateinit var edtDes : EditText
    lateinit var edtPrice : EditText
    lateinit var btnAdd : Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_item)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        edtName = findViewById<EditText>(R.id.edtName)
        edtDes = findViewById<EditText>(R.id.edtDes)
        edtPrice = findViewById<EditText>(R.id.edtPrice)
        btnAdd = findViewById<Button>(R.id.btnAdd)
        btnAdd.setOnClickListener {
            val name = edtName.text.toString()
            val Des = edtDes.text.toString()
            val Price = edtPrice.text.toString()
            if(name.isEmpty() || Price.isEmpty()){
                if(name.isEmpty()) edtName.error = "Vui long nhap ten sp"
                if(Price.isEmpty()) edtPrice.error = "Vui long nhap gia"
                return@setOnClickListener
            }
            val existingIndex = SofaList.indexOfFirst { it.Name.equals(name, ignoreCase = true) }
            val imageRes = if (existingIndex >= 0) SofaList[existingIndex].ImageRes else iconList.random()
            val sofa = Sofa(name, Des, Price, imageRes)

            lifecycleScope.launch {
                try {
                    val k = withContext(Dispatchers.IO){
                        val db = Room.databaseBuilder(applicationContext, SofaDB::class.java, "sofa").fallbackToDestructiveMigration(true).build()
                        val dao = db.sofaDao()
                        val rs = dao.insert(sofa)
                        db.close()
                        rs
                    }
                    if(k >= 0){
                        if(existingIndex >= 0){
                            SofaList[existingIndex] = SofaDic(name, Des, Price, imageRes)
                        }else{
                            SofaList.add(SofaDic(name, Des, Price, imageRes))
                        }
                        finish()
                    }else{
                        Toast.makeText(this@AddItem, "Them that bai", Toast.LENGTH_SHORT).show()
                    }
                }catch (e: Exception){
                    Toast.makeText(this@AddItem,"Loi: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }



        }

    }
}