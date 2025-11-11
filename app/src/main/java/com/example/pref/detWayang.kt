package com.example.pref

import android.os.Build
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.squareup.picasso.Picasso

class detWayang : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_det_wayang)

        // (Langkah 57)
        val detFotoWayang = findViewById<ImageView>(R.id.detFotoWayang)
        val detNamaWayang = findViewById<TextView>(R.id.detNamaWayang)
        val detDetailWayang = findViewById<TextView>(R.id.detDetailWayang)

        // (Langkah 58)
        val dataIntent = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("kirimData", dcWayang::class.java)
        } else {
            intent.getParcelableExtra<dcWayang>("kirimData")
        }

        if (dataIntent != null) {
            Picasso.get()
                .load(dataIntent.foto)
                .into(detFotoWayang)

            detNamaWayang.setText(dataIntent.nama)
            detDetailWayang.setText(dataIntent.deskripsi)
        }
    }
}