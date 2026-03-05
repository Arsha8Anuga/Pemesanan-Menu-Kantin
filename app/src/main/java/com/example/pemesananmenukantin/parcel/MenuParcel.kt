package com.example.pemesananmenukantin.parcel

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class MenuParcel(
    val nama: String,
    val nim: String,
    val menu: String,
    val harga: Int
) : Parcelable
