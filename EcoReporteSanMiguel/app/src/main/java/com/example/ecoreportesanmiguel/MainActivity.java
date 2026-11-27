package com.example.ecoreportesanmiguel;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class MainActivity extends AppCompatActivity {

    EditText etCorreo, etPassword;
    Button btnLogin;
    TextView tvMensaje;

    String urlLogin = "http://10.0.2.2/eco-reporte-api/login.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etCorreo = findViewById(R.id.etCorreo);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvMensaje = findViewById(R.id.tvMensaje);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String correo = etCorreo.getText().toString().trim();
                String password = etPassword.getText().toString().trim();

                if (correo.isEmpty() || password.isEmpty()) {
                    tvMensaje.setText("Por favor completa todos los campos");
                    return;
                }

                new Thread(() -> {
                    try {
                        URL url = new URL(urlLogin);
                        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                        conn.setRequestMethod("POST");
                        conn.setDoOutput(true);

                        OutputStream os = conn.getOutputStream();
                        String data = "correo=" + correo + "&password=" + password;
                        os.write(data.getBytes());
                        os.flush();
                        os.close();

                        BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                        StringBuilder response = new StringBuilder();
                        String line;
                        while ((line = br.readLine()) != null) {
                            response.append(line);
                        }
                        br.close();

                        JSONObject json = new JSONObject(response.toString());
                        boolean success = json.getBoolean("success");
                        String message = json.getString("message");

                        runOnUiThread(() -> {
                            if (success) {
                                tvMensaje.setTextColor(0xFF2E7D32);
                                tvMensaje.setText("✅ " + message);
                                Toast.makeText(MainActivity.this, "Bienvenido a Eco Reporte", Toast.LENGTH_SHORT).show();

                                Intent intent = new Intent(MainActivity.this, ReportesActivity.class);
                                startActivity(intent);
                                finish();
                            } else {
                                tvMensaje.setTextColor(0xFFD32F2F);
                                tvMensaje.setText("❌ " + message);
                            }
                        });

                    } catch (Exception e) {
                        runOnUiThread(() -> {
                            tvMensaje.setTextColor(0xFFD32F2F);
                            tvMensaje.setText("Error de conexión: " + e.getMessage());
                        });
                    }
                }).start();
            }
        });
    }
}