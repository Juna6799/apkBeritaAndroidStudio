package com.example.apkjuna;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetailActivity extends AppCompatActivity {

    TextView txtjudul, txtisi;
    Button btnbaca, btnyoutobe;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtjudul=findViewById(R.id.txtjudul);
        txtisi=findViewById(R.id.txtisi);
        btnbaca=findViewById(R.id.btnbaca);
        btnyoutobe=findViewById(R.id.btnyoutobe);

        String judul =getIntent().getStringExtra("judul");
        String isi =getIntent().getStringExtra("isi");
        String link =getIntent().getStringExtra("link");
        String video =getIntent().getStringExtra("video");

        txtjudul.setText(judul);
        txtisi.setText(isi);

        btnbaca.setOnClickListener(view ->{
            Intent intent=new Intent(Intent.ACTION_VIEW, Uri.parse(link));
            startActivity(intent);
        });

        btnyoutobe.setOnClickListener(view -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(video));
            startActivity(intent);
        });
    }
}