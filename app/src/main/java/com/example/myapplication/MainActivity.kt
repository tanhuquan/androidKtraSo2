package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.room.Room
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {
    lateinit var rcv : RecyclerView
    lateinit var btnAdd: Button
    lateinit var adapter: SofaAdapter
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        rcv = findViewById<RecyclerView>(R.id.rcv)
        btnAdd = findViewById<Button>(R.id.btnAdd)
        adapter = SofaAdapter(this)
        rcv.layoutManager = LinearLayoutManager(this)
        rcv.adapter = adapter

        btnAdd.setOnClickListener {
            val intent = Intent(this, AddItem::class.java)
            startActivity(intent)
        }
        loadDataFromDB()
    }

    override fun onResume() {
        super.onResume()
        loadDataFromDB()
    }

    private fun loadDataFromDB() {
        lifecycleScope.launch {
            val list = withContext(Dispatchers.IO) {
                val db = Room.databaseBuilder(applicationContext, SofaDB::class.java, "sofa").fallbackToDestructiveMigration(true).build()
                val data = db.sofaDao().getAll()
                db.close()
                data
            }
            if (list.isNotEmpty()) {
                SofaList.clear()
                for (item in list) {
                    SofaList.add(SofaDic(item.Name, item.Des, item.Price, item.ImageRes))
                }
                adapter.notifyDataSetChanged()
            }
        }
    }


}