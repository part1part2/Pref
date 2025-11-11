package com.example.pref

import android.content.Intent
import android.content.SharedPreferences // <-- Import SharedPreferences
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit // <-- Import untuk sp.edit
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson // <-- Import GSON
import com.google.gson.reflect.TypeToken // <-- Import GSON TypeToken

class MainActivity : AppCompatActivity() {

    // (Langkah 7) Ubah lateinit menjadi inisialisasi kosong
    private var _nama: MutableList<String> = emptyList<String>().toMutableList()
    private var _karakter: MutableList<String> = emptyList<String>().toMutableList()
    private var _deskripsi: MutableList<String> = emptyList<String>().toMutableList()
    private var _gambar: MutableList<String> = emptyList<String>().toMutableList()

    private var arWayang = arrayListOf<dcWayang>()
    private lateinit var rvWayang: RecyclerView

    // (Langkah 8) Tambahkan variabel global SharedPreferences
    private lateinit var sp: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvWayang = findViewById<RecyclerView>(R.id.rvWayang)

        // (Langkah 9) Inisialisasi SharedPreferences [cite: 26, 27]
        sp = getSharedPreferences("dataSP", MODE_PRIVATE)

        // (Langkah 10) Baca data dari SharedPreferences menggunakan GSON [cite: 33-38]
        val gson = Gson()
        val isiSP = sp.getString("spWayang", null)
        if (isiSP != null) {
            val type = object : TypeToken<ArrayList<dcWayang>>() {}.type
            arWayang = gson.fromJson(isiSP, type)
        }

        // (Langkah 13) Logika baru untuk memuat data [cite: 71, 74-83]
        if (arWayang.size == 0) {
            // Jika SP kosong (app pertama kali jalan), panggil SiapkanData
            SiapkanData()
        } else {
            // Jika SP ada isi, muat data dari arWayang ke MutableList
            arWayang.forEach {
                _nama.add(it.nama)
                _gambar.add(it.foto)
                _deskripsi.add(it.deskripsi)
                _karakter.add(it.karakter)
            }
            // Kosongkan arWayang sementara, TambahData() akan mengisinya kembali
            arWayang.clear()
        }

        // Panggil TambahData dan TampilkanData (urutan tetap)
        TambahData()
        TampilkanData()
    }

    fun SiapkanData() {
        // (Langkah 11) Fungsi ini sudah benar dari project sebelumnya [cite: 39-43]
        _nama = resources.getStringArray(R.array.namaWayang).toMutableList()
        _deskripsi = resources.getStringArray(R.array.deskripsiWayang).toMutableList()
        _karakter = resources.getStringArray(R.array.karakterUtamaWayang).toMutableList()
        _gambar = resources.getStringArray(R.array.gambarWayang).toMutableList()
    }

    // (Langkah 12) Modifikasi TambahData untuk MENYIMPAN ke SharedPreferences
    fun TambahData() {
        val gson = Gson()
        arWayang.clear()

        // Loop ini (dari project lama) mengisi arWayang dari _nama, _gambar, dll. [cite: 53-61]
        for (position in _nama.indices) {
            val data = dcWayang(
                _gambar[position],
                _nama[position],
                _karakter[position],
                _deskripsi[position]
            )
            arWayang.add(data)
        }

        // Ubah arWayang menjadi JSON dan simpan ke SharedPreferences [cite: 63]
        val json = gson.toJson(arWayang)
        sp.edit {
            putString("spWayang", json)
        }
    }

    // Fungsi TampilkanData TIDAK PERLU DIUBAH
    // Fungsi ini (dari project lama) sudah memanggil 'delData'
    // dan 'delData' memanggil 'TambahData()', yang mana
    // 'TambahData' sekarang sudah otomatis menyimpan
    fun TampilkanData() {
        rvWayang.layoutManager = LinearLayoutManager(this)
        val adapterWayang = adapterRecView(arWayang)
        rvWayang.adapter = adapterWayang

        adapterWayang.setOnItemClickCallback(object :
            adapterRecView.OnItemClickCallback {

            override fun onItemClicked(data: dcWayang) {
                val intent = Intent(this@MainActivity, detWayang::class.java)
                intent.putExtra("kirimData", data)
                startActivity(intent)
            }

            override fun delData(pos: Int) {
                AlertDialog.Builder(this@MainActivity)
                    .setTitle("HAPUS DATA")
                    .setMessage("Apakah Benar Data " + _nama[pos] + " akan dihapus ?")
                    .setPositiveButton("HAPUS") { dialog, which ->
                        _gambar.removeAt(pos)
                        _nama.removeAt(pos)
                        _deskripsi.removeAt(pos)
                        _karakter.removeAt(pos)

                        // Memanggil fungsi ini sekarang akan otomatis MENYIMPAN data baru
                        TambahData()
                        // TampilkanData() akan me-refresh tampilan RecyclerView
                        TampilkanData()
                    }
                    .setNegativeButton("BATAL") { dialog, which ->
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