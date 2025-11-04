package com.example.tl01examen14;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.Toast;

import com.example.tl01examen14.CONTACTOS.Contacto;
import com.example.tl01examen14.CONTACTOS.DBHelper;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ListacontactosActivity extends AppCompatActivity {

    ListView lvContactos;
    SearchView svBuscar;
    DBHelper db;
    List<Contacto> contactos;
    ArrayAdapter<String> adapter;
    ArrayList<String> nombres;
    Contacto seleccionado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lvContactos = findViewById(R.id.BTNContactosGuardados);
        svBuscar = findViewById(R.id.buscador);
        db = new DBHelper(this);

        cargoList();

        registerForContextMenu(lvContactos);

        lvContactos.setOnItemClickListener((parent, view, position, id) -> {
            // Al pulsar mostramos opciones rápidas (context menu abrirá con longClick)
            String nombre = adapter.getItem(position);
            selectedByName(nombre);
        });

        svBuscar.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String q) { return false; }
            @Override
            public boolean onQueryTextChange(String q) {
                adapter.getFilter().filter(q);
                return false;
            }
        });

    }

    private void cargoList() {
        contactos = db.getAllContactos();
        nombres = new ArrayList<>();
        for (Contacto c : contactos) {
            nombres.add(Arrays.toString(c.getNombre()) + " — " + Arrays.toString(c.getTelefono()));
        }
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, nombres);
        lvContactos.setAdapter(adapter);
    }

    private void selectedByName(String display) {
        // buscar por combinación nombre - teléfono
        for (Contacto c : contactos) {
            String d = c.getNombre() + " — " + c.getTelefono();
            if (d.equals(display)) {
                seleccionado = c;
                break;
            }
        }
        if (seleccionado != null) showOpciones();
    }

    private void showOpciones() {
        String[] ops = {"Llamar", "Editar", "Eliminar", "Compartir", "Ver imagen"};
        new AlertDialog.Builder(this)
                .setTitle("Opciones para " + seleccionado.getNombre())
                .setItems(ops, (dialog, which) -> {
                    switch (which) {
                        case 0: realizarLlamada(); break;
                        case 1: editarContacto(); break;
                        case 2: eliminarContacto(); break;
                        case 3: compartirContacto(); break;
                        case 4: verImagen(); break;
                    }
                }).show();
    }

    private void realizarLlamada() {
        Intent i = new Intent(this, LlamarActivity.class);
        i.putExtra("telefono", seleccionado.getTelefono());
        i.putExtra("nombre", seleccionado.getNombre());
        startActivity(i);
    }

    private void editarContacto() {
        // Abrir MainActivity en modo edición (simplificamos usando Intent extras)
        Intent i = new Intent(this, mainActivity.class);
        i.putExtra("editarId", seleccionado.getId());
        startActivity(i);
    }

    private void eliminarContacto() {
        new AlertDialog.Builder(this)
                .setTitle("Eliminar")
                .setMessage("¿Eliminar contacto " + seleccionado.getNombre() + "?")
                .setPositiveButton("Sí", (d, w) -> {
                    db.deleteContacto(seleccionado.getId());
                    Toast.makeText(this, "Eliminado", Toast.LENGTH_SHORT).show();
                    cargoList();
                }).setNegativeButton("No", null).show();
    }

    private void compartirContacto() {
        String texto = "Contacto: " + seleccionado.getNombre() + "\nTel: " + seleccionado.getTelefono()
                + "\nPais: " + seleccionado.getPais() + "\nNota: " + seleccionado.getNota();
        Intent send = new Intent(Intent.ACTION_SEND);
        send.setType("text/plain");
        send.putExtra(Intent.EXTRA_TEXT, texto);
        startActivity(Intent.createChooser(send, "Compartir contacto"));
    }

    private void verImagen() {
        String u = Arrays.toString(seleccionado.getImagenUri());
        if (u == null || u.isEmpty()) {
            Toast.makeText(this, "No hay imagen guardada", Toast.LENGTH_SHORT).show();
            return;
        }
        Intent i = new Intent(Intent.ACTION_VIEW);
        i.setData(Uri.parse(u));
        startActivity(i);
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargoList();
    }
}
