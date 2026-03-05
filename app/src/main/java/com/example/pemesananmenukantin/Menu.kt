package com.example.pemesananmenukantin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.pemesananmenukantin.parcel.MenuParcel
import com.example.pemesananmenukantin.parcel.UserParcel

class Menu : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu)

        val priceList : List<Pair<String,Int>> = listOf(
            Pair("Nasi goreng", 15000),
            Pair("Mie Ayam", 12000),
            Pair("Ayam Geprek", 18000)
        )


        val parcel = intent.getParcelableExtra<UserParcel>("user_data")

        if(parcel == null){
            Toast.makeText(this,"Data User tidak tersedia", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        val btn1 = findViewById<Button>(R.id.button1)
        val btn2 = findViewById<Button>(R.id.button2)
        val btn3 = findViewById<Button>(R.id.button3)



        btn1.setOnClickListener { toDetailMenu(parcel, priceList[0]) }
        btn2.setOnClickListener { toDetailMenu(parcel, priceList[1]) }
        btn3.setOnClickListener { toDetailMenu(parcel, priceList[2]) }

    }

    fun toDetailMenu(userParcel: UserParcel?, pair: Pair<String, Int>){
        val (menuName, menuPrice) = pair
        val menuParcel = MenuParcel(
            userParcel?.nama ?: "",
            userParcel?.nim ?: "",
            menuName,
            menuPrice
        )
        val intent = Intent(this, DetailMenu::class.java)
        intent.putExtra("detail_data", menuParcel)
        startActivity(intent)
    }
}