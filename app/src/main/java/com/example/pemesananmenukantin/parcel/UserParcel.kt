package com.example.pemesananmenukantin.parcel

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class UserParcel(
    val nama: String,
    val nim: String,
    val kelas : String
): Parcelable