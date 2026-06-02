package com.example.apkjuna;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class HomeActivity extends AppCompatActivity {

    ListView ListBreakingNews;
    ArrayList<String>listjudul;
    ArrayAdapter<String>adapter;
    Button btntambah;
    ArrayList<String>listisi;
    ArrayList<String>listlink;
    ArrayList<String>listvideo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btntambah=findViewById(R.id.btntambah);
        ListBreakingNews=findViewById(R.id.ListBreakingNews);
        listjudul=new ArrayList<>();
        listisi=new ArrayList<>();
        listlink=new ArrayList<>();
        listvideo=new ArrayList<>();

        listjudul.add("Harapan Pupus, Negosiasi Iran-AS Gagal Capai Kesepakatan");
        listisi.add("Amerika Serikat dan Iran gagal kesepakatan dalam perundingan damai.  Wakil Presiden AS J.D. Vance mengatakan kegagalan mencapai kesepakatan antara AS dan Iran dinilai lebih merugikan Teheran dibandingkan Washington.");
        listlink.add("https://m.jpnn.com/news/amerika-serikat-iran-gagal-capai-kesepakatan");
        listvideo.add("https://youtu.be/A6Ut9SKFROg?si=jc0cacHH_fn56pxo");

        listjudul.add("Pramono Anung Izinkan Parpol Beli Hak Nama Halte-Stasiun: Skema Transparan dan Murni Bisnis");
        listisi.add("Pemprov DKI Jakarta memastikan skema naming right untuk halte hingga stasiun transportasi publik bagi paratai politik (parpol) dilakukan secara terbuka dan murni berbasis kerja sama bisnis.");
        listlink.add("https://jakarta.tribunnews.com/jakarta/433450/pramono-anung-izinkan-parpol-beli-hak-nama-halte-stasiun-skema-transparan-dan-murni-bisnis");
        listvideo.add("https://youtu.be/d1McaRJ76jE?si=h_qNOmOfipkgwzxu");

        adapter=new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_1,listjudul
        );

        ListBreakingNews.setAdapter(adapter);
        ListBreakingNews.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(HomeActivity.this, DetailActivity.class);
            intent.putExtra("judul", listjudul.get(position));
            intent.putExtra("isi", listisi.get(position));
            intent.putExtra("link", listlink.get(position));
            intent.putExtra("video", listvideo.get(position));
            startActivity(intent);
        });
        btntambah.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, TambahBeritaActivity.class);
            startActivityForResult(intent,1);
        });
    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data){
        super.onActivityResult(requestCode, requestCode, data);

        if (requestCode==1 && resultCode==RESULT_OK && data != null) {
            String judul = data.getStringExtra("judul");
            String isi = data.getStringExtra("isi");
            String link = data.getStringExtra("link");
            String video = data.getStringExtra("video");

            if (judul == null || judul.trim().isEmpty()){
                judul = "Judul tidak tersedia";
            }

            if (isi == null) isi = "";
            if (link == null) link = "";
            if (video == null) video = "";

            listjudul.add(judul);
            listisi.add(isi);
            listlink.add(link);
            listvideo.add(video);

            adapter.notifyDataSetChanged();
        }
    }
}