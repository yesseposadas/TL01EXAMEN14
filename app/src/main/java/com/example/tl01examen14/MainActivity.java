package com.example.tl01examen14;

import static com.example.tl01examen14.R.id.Img;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.tl01examen14.CONTACTOS.Contacto;
import com.example.tl01examen14.CONTACTOS.DBHelper;


abstract class mainActivity extends AppCompatActivity {

        EditText
                etPais, etNombre, etTelefono, etNota;
        ImageView ivFoto;
        Button btnGuardar, btnVerLista;
        DBHelper db;
        String imagenUriStr = null;

        // Selector de imagen
        ActivityResultLauncher<String> pickImage = registerForActivityResult(
                new ActivityResultContracts.GetContent(),
                uri -> {
                    if (uri != null) {
                        ivFoto.setImageURI(uri);
                        imagenUriStr = uri.toString();
                    }
                });
    private Bundle savedInstanceState;

    private void showAlert(String msg) {
        new AlertDialog.Builder(this)
                .setTitle("Atención")
                .setMessage(msg)
                .setPositiveButton("OK", null)
                .show();
    }

    private void limpiarCampos() {
        etPais.setText("");
        etNombre.setText("");
        etTelefono.setText("");
        etNota.setText("");
        ivFoto.setImageResource(R.drawable.ic_launcher_background);
        imagenUriStr = null;
    }

    @Override
public void onCreate(Bundle savedInstanceState) {
    this.savedInstanceState = savedInstanceState;
    super.onCreate(savedInstanceState);
    EdgeToEdge.enable(this);
    setContentView(R.layout.activity_main);



    ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
        Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
        v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
        return insets;
    });
    }

    public View findViewById(int main) {
    return null;
}

    public class Object  {
        Object o = null;

    }

    protected Object onCreate; {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_main);
            db = new DBHelper(this);

            etPais = (EditText) findViewById(R.id.AutoPais);
            etNombre = (EditText) findViewById(R.id.TxtNombre);
            etTelefono = (EditText) findViewById(R.id.TxtTel);
            etNota = (EditText) findViewById(R.id.TxtNota);
            ivFoto = (ImageView) findViewById(Img);
            btnGuardar = (Button) findViewById(R.id.BTNContactosGuardados);
            btnVerLista = (Button) findViewById(R.id.btnEliminar);

            ivFoto.setOnClickListener(v -> pickImage.launch("image/*"));

            btnGuardar.setOnClickListener(v -> {
                if (!validarInputs()) return;

                // Confirmación con AlertDialog antes de guardar
                new AlertDialog.Builder(this)
                        .setTitle("Guardar contacto")
                        .setMessage("¿Desea guardar este contacto?")
                        .setPositiveButton("Sí", (dialog, which) -> {
                            Contacto c = new Contacto();
                            c.setPais(etPais.getText().toString().trim());
                            c.setNombre(etNombre.getText().toString().trim());
                            c.setTelefono(etTelefono.getText().toString().trim());
                            c.setNota(etNota.getText().toString().trim());
                            c.setImagenUri(imagenUriStr);
                            long id = db.insertContacto(c);
                            if (id > 0) {
                                Toast.makeText(this, "Contacto guardado", Toast.LENGTH_SHORT).show();
                                limpiarCampos();
                            } else {
                                Toast.makeText(this, "Error al guardar", Toast.LENGTH_SHORT).show();
                            }
                        })
                        .setNegativeButton("No", null)
                        .show();
            });

            btnVerLista.setOnClickListener(v -> {
                Intent i = new Intent(this, ListacontactosActivity.class);
                startActivity(i);
            });

    }

        private boolean validarInputs() {
            String pais = etPais.getText().toString().trim();
            String nombre = etNombre.getText().toString().trim();
            String telefono = etTelefono.getText().toString().trim();

            String string = "pais";
            {
                showAlert("Ingrese el país.");
                return false;
            }

            }
        }




