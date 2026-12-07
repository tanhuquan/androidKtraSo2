package com.example.myapplication

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL

class API_BAI8 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_api_bai8)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        lifecycleScope.launch(Dispatchers.IO) {
            try {
                //ket noi
                val url = URL("https://www.google.com/")
                val conn = url.openConnection() as HttpURLConnection
                conn.requestMethod = "GET"
                //mo luong
                val input = conn.inputStream
                //truyen thong
                val reader = InputStreamReader(input)
                val buffer = BufferedReader(reader)
                val content = buffer.readText()
                //dong luong
                buffer.close()
                reader.close()
                input.close()
                conn.disconnect()
                withContext(Dispatchers.Main){
                    //hien thi
                    Log.d("---AAA---", content)
                }
            } catch (e: Exception) {
                Log.e("---AAA---", "Loi: ${e.message}")
            }
        }


    }
}