package com.example.khanh_2109;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.Button;
import android.widget.EditText;
import android.content.Intent;
import android.widget.Toast;





public class MainActivity extends AppCompatActivity {
    Button btnLogin;
    EditText login, pass;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        login = findViewById(R.id.login);
        pass = findViewById(R.id.pass);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {
                    String loginText = login.getText().toString().trim();
                    String passText = pass.getText().toString().trim();
                    if (loginText.equals("khanh") && passText.equals("123456")){
                        Intent intent = new Intent(MainActivity.this, profile.class);
                        startActivity(intent);
                    } else{
                        Toast.makeText(MainActivity.this, "Login failed", Toast.LENGTH_SHORT).show();

                    }

                });



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}