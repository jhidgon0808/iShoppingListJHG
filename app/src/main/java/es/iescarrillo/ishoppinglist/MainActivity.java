package es.iescarrillo.ishoppinglist;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    Spinner spinner;
    Button btnDetalles, btnAddProducto, btnAddPendiente;

    public static ArrayList<Producto> listaDeProductos;

    ArrayAdapter<Producto> adaptador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinner = findViewById(R.id.spinner);
        btnDetalles = findViewById(R.id.aDetalles); // ID Correcto del XML
        btnAddProducto = findViewById(R.id.aLista);
        btnAddPendiente = findViewById(R.id.aPendientes);

        if (listaDeProductos == null) {
            listaDeProductos = new ArrayList<>();
            listaDeProductos.add(new Producto(1, "Galletas", "Marca principe", false));
            listaDeProductos.add(new Producto(2, "Carne", "Filetes de ternera para la plancha", true));
            listaDeProductos.add(new Producto(3, "Pescado", "Merluza fresca", false));
            listaDeProductos.add(new Producto(4, "Queso", "Curado de oveja", true));
        }

        adaptador = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listaDeProductos);
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adaptador);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Producto productoSeleccionado = (Producto) parent.getItemAtPosition(position);
                Toast.makeText(MainActivity.this, "Seleccionaste: " + productoSeleccionado.getNombre(), Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                Toast.makeText(MainActivity.this, "No seleccionaste nada", Toast.LENGTH_SHORT).show();
            }
        });

        btnDetalles.setOnClickListener(v -> {
            Producto productoSeleccionado = (Producto) spinner.getSelectedItem();
            if (productoSeleccionado != null) {
                Intent intent = new Intent(MainActivity.this, DetallesActivity.class);
                intent.putExtra("producto", productoSeleccionado);
                startActivity(intent);
            } else {
                Toast.makeText(this, "No hay ningún producto seleccionado", Toast.LENGTH_SHORT).show();
            }
        });

        btnAddProducto.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddProductoActivity.class);
            startActivity(intent);
        });

        btnAddPendiente.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, PendientesActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adaptador != null) {
            adaptador.notifyDataSetChanged();
        }
    }
}
