package com.my.p4

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.my.p4.adapter.DaftarWargaAdapter
import com.my.p4.data.Warga
import com.my.p4.databinding.ActivityMainBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: DaftarWargaAdapter
    private lateinit var database: WargaDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        database = WargaDatabase.getInstance(this)
        adapter = DaftarWargaAdapter()
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        loadWarga()

        binding.btnSimpan.setOnClickListener { simpanData() }
        binding.btnReset.setOnClickListener { resetForm() }

        adapter.onDeleteClick = { warga ->
            AlertDialog.Builder(this)
                .setTitle("Hapus Data")
                .setMessage("Yakin ingin menghapus data ${warga.nama}?")
                .setPositiveButton("Ya") { _, _ ->
                    CoroutineScope(Dispatchers.IO).launch {
                        database.wargaDao().deleteWarga(warga.id)
                        withContext(Dispatchers.Main) {
                            loadWarga()
                            Toast.makeText(this@MainActivity, "Data berhasil dihapus", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
                .setNegativeButton("Batal", null)
                .show()
        }
    }

    private fun simpanData() {
        val nama = binding.edtNama.text.toString()
        val nik = binding.edtNik.text.toString()
        val kabupaten = binding.edtKabupaten.text.toString()
        val kecamatan = binding.edtKecamatan.text.toString()
        val desa = binding.edtDesa.text.toString()
        val rt = binding.edtRt.text.toString()
        val rw = binding.edtRw.text.toString()
        val jenisKelamin = if (binding.radioLaki.isChecked) "Laki-Laki" else "Perempuan"
        val status = binding.spinnerStatus.selectedItem.toString()

        if (nama.isEmpty() || nik.isEmpty()) {
            Toast.makeText(this, "Data wajib diisi!", Toast.LENGTH_SHORT).show()
            return
        }

        val warga = Warga(
            nama = nama,
            nik = nik,
            kabupaten = kabupaten,
            kecamatan = kecamatan,
            desa = desa,
            rt = rt,
            rw = rw,
            jenisKelamin = jenisKelamin,
            statusPernikahan = status
        )

        CoroutineScope(Dispatchers.IO).launch {
            database.wargaDao().insertWarga(warga)
            withContext(Dispatchers.Main) {
                loadWarga()
                resetForm()
                Toast.makeText(this@MainActivity, "Data berhasil disimpan", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun loadWarga() {
        CoroutineScope(Dispatchers.IO).launch {
            val list = database.wargaDao().getAllWarga()
            withContext(Dispatchers.Main) {
                adapter.setData(list)
            }
        }
    }

    private fun resetForm() {
        binding.edtNama.setText("")
        binding.edtNik.setText("")
        binding.edtKabupaten.setText("")
        binding.edtKecamatan.setText("")
        binding.edtDesa.setText("")
        binding.edtRt.setText("")
        binding.edtRw.setText("")
        binding.radioGroupJK.clearCheck()
        binding.spinnerStatus.setSelection(0)
    }
}
