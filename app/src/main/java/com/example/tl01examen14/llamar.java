package com.example.tl01examen14;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class LlamarActivity extends AppCompatActivity {
    TextView tvNumero;
    Button btnLlamar;
    String telefono;
    static final int REQ_CALL = 100;

    public LlamarActivity() {
        btnLlamar = findViewById(R.id."btnLlamar");
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.id."activityllamar");
        tvNumero = findViewById(R.id."tvNumero");

        telefono = getIntent().getStringExtra("telefono");
        String nombre = getIntent().getStringExtra("nombre");
        tvNumero.setText(nombre + "\n" + telefono);

        btnLlamar.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Confirmar llamada")
                    .setMessage("¿Desea llamar a " + telefono + "?")
                    .setPositiveButton("Sí", (d, w) -> comprobarPermisoYLlamar())
                    .setNegativeButton("No", null)
                    .show();
        });

    }

    private void comprobarPermisoYLlamar() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CALL_PHONE}, REQ_CALL);
        } else {
            hacerLlamada();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        if (requestCode == REQ_CALL) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                hacerLlamada();
            } else {
                Toast.makeText(this, "Permiso DENEGADO", Toast.LENGTH_SHORT).show();
            }
        }
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    private void hacerLlamada() {
        try {
            Intent callIntent = new Intent(Intent.ACTION_CALL);
            callIntent.setData(Uri.parse("tel:" + telefono));
            startActivity(callIntent);
        } catch (SecurityException e) {
            e.printStackTrace();
            Toast.makeText(this, "Error al realizar llamada", Toast.LENGTH_SHORT).show();
        }
    }
}
