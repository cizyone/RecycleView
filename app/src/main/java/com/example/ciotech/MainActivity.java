package com.example.ciotech; // GANTI dengan nama package Anda

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ProdukAdapter adapter;
    List<Produk> listProduk;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerViewProduk);

        // Menggunakan LinearLayoutManager untuk tampilan List vertikal
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Inisialisasi Data Produk (10 Produk Cio Tech)
        listProduk = new ArrayList<>();
        listProduk.add(new Produk("Laptop Asus ROG", "Rp 15.000.000", "Laptop gaming performa tinggi dengan prosesor i7.", R.drawable.laptop)); // Sesuaikan nama file gambar
        listProduk.add(new Produk("Mouse Logitech G502", "Rp 750.000", "Mouse gaming akurasi tinggi dengan sensor hero.", R.drawable.mouse));
        listProduk.add(new Produk("Keyboard Keychron K2", "Rp 1.200.000", "Keyboard mekanikal wireless compact layout.", R.drawable.keyboard));
        listProduk.add(new Produk("Headset HyperX Cloud", "Rp 900.000", "Headset gaming dengan noise cancellation.", R.drawable.headset));
        listProduk.add(new Produk("Smartphone Samsung S24", "Rp 13.500.000", "Smartphone flagship dengan fitur Galaxy AI.", R.drawable.smartphone));
        listProduk.add(new Produk("Monitor LG 24 Inch", "Rp 1.500.000", "Monitor IPS Full HD 75Hz untuk produktivitas.", R.drawable.monitor));
        listProduk.add(new Produk("Speaker Edifier", "Rp 850.000", "Speaker bluetooth desktop dengan bass mantap.", R.drawable.speaker));
            listProduk.add(new Produk("Flashdisk SanDisk 64GB", "Rp 100.000", "Flashdisk USB 3.0 transfer rate cepat.", R.drawable.flashdisk));
        listProduk.add(new Produk("Printer Epson L3110", "Rp 2.100.000", "Printer ink tank hemat tinta untuk tugas kuliah.", R.drawable.printer));
        listProduk.add(new Produk("Webcam Logitech C920", "Rp 1.100.000", "Webcam 1080p jernih untuk zoom dan streaming.", R.drawable.webcam));

        // Set Adapter
        adapter = new ProdukAdapter(listProduk);
        recyclerView.setAdapter(adapter);
    }
}