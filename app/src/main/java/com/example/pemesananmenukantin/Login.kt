package com.example.pemesananmenukantin

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.pemesananmenukantin.parcel.UserParcel

class Login : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        val spinner = findViewById<Spinner>(R.id.spinner)
        val nama = findViewById<EditText>(R.id.nama)
        val nim = findViewById<EditText>(R.id.nim)
        val btnLogin =  findViewById<Button>(R.id.btn_login)


        val adapter = ArrayAdapter.createFromResource(
            this,
            R.array.options,
            androidx.appcompat.R.layout.support_simple_spinner_dropdown_item
        )

        spinner.adapter = adapter

        btnLogin.setOnClickListener {

            val selected = spinner.selectedItem.toString()
            val namaText = nama.text.toString()
            val nimText = nim.text.toString()

            if (!namaText.isEmpty() && !selected.isEmpty() && !nimText.isEmpty()) {
                val parcel = UserParcel(namaText, nimText, selected)
                val intent = Intent(this, Menu::class.java)
                intent.putExtra("user_data", parcel)
                startActivity(intent)
            }else{
                Toast.makeText(this, "Kolom jangan sampai kosong", Toast.LENGTH_SHORT).show()
            }

        }

    }
}