package com.example.apkjuna;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
EditText username, password;
Button btnLogin;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                    Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                    v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                    return insets;
                });
            username = findViewById(R.id.username);
            password = findViewById(R.id.password);
            btnLogin = findViewById(R.id.btnLogin);

           btnLogin.setOnClickListener(new View.OnClickListener() {
               @Override
               public void onClick(View v) {
                   String userInput= username.getText().toString().trim();
                   String passInput= password.getText().toString().trim();

                   if (userInput.isEmpty() || passInput.isEmpty()){
                       Toast.makeText(MainActivity.this, "Harus diisi semuanya",
                               Toast.LENGTH_SHORT).show();
                   } else if (userInput.equals("Valen") && passInput.equals("123")) {
                       Toast.makeText(MainActivity.this, "Login Sukses",
                               Toast.LENGTH_SHORT).show();
                       Intent intent = new Intent(MainActivity.this, HomeActivity.class);
                       startActivity(intent);
                   } else {
                       Toast.makeText(MainActivity.this, "Login Gagal",
                               Toast.LENGTH_SHORT).show();
                   }
               }
           });

    }
}