package com.example.pref

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    // (Langkah 19, 20, 65)
    private lateinit var _nama: MutableList<String>
    private lateinit var _karakter: MutableList<String>
    private lateinit var _deskripsi: MutableList<String>
    private lateinit var _gambar: MutableList<String>
    private var arWayang = arrayListOf<dcWayang>()
    private lateinit var rvWayang: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // (Langkah 21)
        rvWayang = findViewById<RecyclerView>(R.id.rvWayang)

        // (Langkah 26)
        SiapkanData()
        TambahData()
        TampilkanData()
    }

    // (Langkah 23, 66)
    fun SiapkanData() {
        _nama = resources.getStringArray(R.array.namaWayang).toMutableList()
        _deskripsi = resources.getStringArray(R.array.deskripsiWayang).toMutableList()
        _karakter = resources.getStringArray(R.array.karakterUtamaWayang).toMutableList()
        _gambar = resources.getStringArray(R.array.gambarWayang).toMutableList()
    }

    // (Langkah 24, 68)
    fun TambahData() {
        arWayang.clear() // (Langkah 68)
        for (position in _nama.indices) {
            val data = dcWayang(
                _gambar[position],
                _nama[position],
                _karakter[position],
                _deskripsi[position]
            )
            arWayang.add(data)
        }
    }

    // (Langkah 25, 46, 47, 56, 67)
    fun TampilkanData() {
        // (Langkah 25)
        rvWayang.layoutManager = LinearLayoutManager(this)

        // --- OPSI LAIN (Langkah 33 & 35) ---
        // rvWayang.layoutManager = GridLayoutManager(this, 2) [cite: 365]
        // rvWayang.layoutManager = StaggeredGridLayoutManager(2, LinearLayoutManager.VERTICAL) [cite: 435-436]

        // (Langkah 46)
        val adapterWayang = adapterRecView(arWayang)
        rvWayang.adapter = adapterWayang

        // (Langkah 47, 56, 67)
        adapterWayang.setOnItemClickCallback(object :
            adapterRecView.OnItemClickCallback {

            // (Langkah 56)
            override fun onItemClicked(data: dcWayang) {
                val intent = Intent(this@MainActivity, detWayang::class.java)
                intent.putExtra("kirimData", data)
                startActivity(intent)
            }

            // (Langkah 67)
            override fun delData(pos: Int) {
                AlertDialog.Builder(this@MainActivity)
                    .setTitle("HAPUS DATA")
                    .setMessage("Apakah Benar Data " + _nama[pos] + " akan dihapus ?")
                    .setPositiveButton(
                        "HAPUS"
                    ) { dialog, which ->
                        _gambar.removeAt(pos)
                        _nama.removeAt(pos)
                        _deskripsi.removeAt(pos)
                        _karakter.removeAt(pos)
                        TambahData()
                        TampilkanData()
                    }
                    .setNegativeButton(
                        "BATAL"
                    ) { dialog, which ->
                        Toast.makeText(
                            this@MainActivity,
                            "Data Batal Dihapus",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                    .show()
            }
        })
    }
}