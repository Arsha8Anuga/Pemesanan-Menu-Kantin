package com.example.pemesananmenukantin

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.pemesananmenukantin.parcel.MenuParcel

class DetailMenu : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail_menu)

        val textNama = findViewById<TextView>(R.id.textNama)
        val textNim = findViewById<TextView>(R.id.textNim)
        val textMenu = findViewById<TextView>(R.id.textMenu)
        val textHarga = findViewById<TextView>(R.id.textHarga)
        val editJumlah = findViewById<EditText>(R.id.editJumlah)
        val btnHitung = findViewById<Button>(R.id.btnHitung)
        val textTotal = findViewById<TextView>(R.id.textTotal)


        val parcel = intent.getParcelableExtra<MenuParcel>("detail_data")
        if(parcel == null){
            Toast.makeText(this,"Data menu tidak tersedia", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        textNama.text = "Nama: ${parcel.nama}"
        textNim.text = "NIM: ${parcel.nim}"
        textMenu.text = "Menu: ${parcel.menu}"
        textHarga.text = "Harga: Rp. ${parcel.harga}"


        btnHitung.setOnClickListener {
            val jumlahText = editJumlah.text.toString()

            if (jumlahText.isEmpty()) {
                textTotal.visibility = TextView.GONE
                Toast.makeText(this, "Masukkan jumlah pesanan", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val jumlah = jumlahText.toInt()
            val total = parcel.harga * jumlah
            textTotal.text = "Total: $total"
            textTotal.visibility = TextView.VISIBLE
        }
    }
}