package com.example.pref

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class dcWayang (
    var foto: String,
    var nama: String,
    var karakter: String,
    var deskripsi: String
): Parcelable