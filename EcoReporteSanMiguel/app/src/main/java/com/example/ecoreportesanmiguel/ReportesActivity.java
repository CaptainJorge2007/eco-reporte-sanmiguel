package com.example.ecoreportesanmiguel;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReportesActivity extends AppCompatActivity {

    RecyclerView recyclerReportes;
    Button btnCerrarSesion;
    List<Map<String, String>> listaReportes;

    String urlReportes = "http://10.0.2.2/eco-reporte-api/get_reportes.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reportes);

        recyclerReportes = findViewById(R.id.recyclerReportes);
        btnCerrarSesion = findViewById(R.id.btnCerrarSesion);
        listaReportes = new ArrayList<>();

        recyclerReportes.setLayoutManager(new LinearLayoutManager(this));

        cargarReportes();

        btnCerrarSesion.setOnClickListener(v -> {
            Intent intent = new Intent(ReportesActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }

    private void cargarReportes() {
        new Thread(() -> {
            try {
                URL url = new URL(urlReportes);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");

                BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) {
                    response.append(line);
                }
                br.close();

                JSONObject json = new JSONObject(response.toString());
                JSONArray data = json.getJSONArray("data");

                listaReportes.clear();
                for (int i = 0; i < data.length(); i++) {
                    JSONObject reporte = data.getJSONObject(i);
                    Map<String, String> map = new HashMap<>();
                    map.put("descripcion", reporte.getString("descripcion"));
                    map.put("latitud", reporte.getString("latitud"));
                    map.put("longitud", reporte.getString("longitud"));
                    map.put("estado", reporte.getString("estado"));
                    map.put("fecha", reporte.getString("fecha_reporte"));
                    map.put("nombre", reporte.getString("nombre"));
                    listaReportes.add(map);
                }

                runOnUiThread(() -> {
                    ReportesAdapter adapter = new ReportesAdapter(listaReportes);
                    recyclerReportes.setAdapter(adapter);
                });

            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    class ReportesAdapter extends RecyclerView.Adapter<ReportesAdapter.ViewHolder> {
        List<Map<String, String>> reportes;

        ReportesAdapter(List<Map<String, String>> reportes) {
            this.reportes = reportes;
        }

        @Override
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_reporte, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(ViewHolder holder, int position) {
            Map<String, String> reporte = reportes.get(position);
            holder.tvDescripcion.setText(reporte.get("descripcion"));
            holder.tvUbicacion.setText("📍 Lat: " + reporte.get("latitud") + ", Lon: " + reporte.get("longitud"));
            holder.tvEstado.setText(reporte.get("estado").replace("_", " ").toUpperCase());
            holder.tvFecha.setText(reporte.get("fecha"));
            holder.tvReportadoPor.setText("Reportado por: " + reporte.get("nombre"));

            String estado = reporte.get("estado");
            if (estado.equals("pendiente")) {
                holder.tvEstado.setBackgroundColor(0xFFFFF3E0);
                holder.tvEstado.setTextColor(0xFFE65100);
            } else if (estado.equals("en_proceso")) {
                holder.tvEstado.setBackgroundColor(0xFFE3F2FD);
                holder.tvEstado.setTextColor(0xFF1565C0);
            } else {
                holder.tvEstado.setBackgroundColor(0xFFE8F5E9);
                holder.tvEstado.setTextColor(0xFF2E7D32);
            }
        }

        @Override
        public int getItemCount() {
            return reportes.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView tvDescripcion, tvUbicacion, tvEstado, tvFecha, tvReportadoPor;

            ViewHolder(View itemView) {
                super(itemView);
                tvDescripcion = itemView.findViewById(R.id.tvDescripcion);
                tvUbicacion = itemView.findViewById(R.id.tvUbicacion);
                tvEstado = itemView.findViewById(R.id.tvEstado);
                tvFecha = itemView.findViewById(R.id.tvFecha);
                tvReportadoPor = itemView.findViewById(R.id.tvReportadoPor);
            }
        }
    }
}