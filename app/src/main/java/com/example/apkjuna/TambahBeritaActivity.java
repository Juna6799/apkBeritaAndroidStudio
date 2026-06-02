package com.example.apkjuna;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TambahBeritaActivity extends AppCompatActivity {

    EditText editjudul, editisi,editlink,editvideo;

    Button btnsimpan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tambah_berita);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editjudul=findViewById(R.id.editjudul);
        editisi=findViewById(R.id.editisi);
        editlink=findViewById(R.id.editlink);
        editvideo=findViewById(R.id.editvideo);
        btnsimpan=findViewById(R.id.btnsimpan);

        btnsimpan.setOnClickListener(v -> {

            String judul = editjudul.getText().toString().trim();

            if (judul.isEmpty()){
                editjudul.setError("Judul Wajib Diisi!");
                return;
            }

            Intent intent = new Intent();
            intent.putExtra("judul", judul);
            intent.putExtra("isi",editisi.getText().toString());
            intent.putExtra("link",editlink.getText().toString());
            intent.putExtra("video",editvideo.getText().toString());

            setResult(RESULT_OK,intent);
            finish();
        });
    }
}