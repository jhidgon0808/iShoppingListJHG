// Archivo: MainActivity.java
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
    ArrayList<Producto> listaDeProductos; // Usamos tu clase Producto

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // La importación de R.layout... ahora debe coincidir con el paquete de la app
        // Ejemplo: es.iescarrillo.ishoppinglist.R
        setContentView(R.layout.activity_main);

        // Enlazamos los elementos del layout
        spinner = findViewById(R.id.spinner);
        btnDetalles = findViewById(R.id.detalles);
        btnAddProducto = findViewById(R.id.aLista);
        btnAddPendiente = findViewById(R.id.aPendientes);

        // Creamos el ArrayList y lo llenamos con objetos Producto completos
        listaDeProductos = new ArrayList<>();
        listaDeProductos.add(new Producto(1, "Galletas", "Marca principe", false));
        listaDeProductos.add(new Producto(2, "Carne", "Filetes de ternera para la plancha", true));
        listaDeProductos.add(new Producto(3, "Pescado", "Merluza fresca", false));
        listaDeProductos.add(new Producto(4, "Queso", "Curado de oveja", true));

        // Creamos el adaptador para el Spinner.
        ArrayAdapter<Producto> adaptador = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listaDeProductos);
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adaptador);

        // Cuando seleccionamos algo del spinner
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                // Obtenemos el objeto Producto completo que ha sido seleccionado
                Producto productoSeleccionado = (Producto) parent.getItemAtPosition(position);

                // Mostramos el nombre del producto en el Toast
                Toast.makeText(MainActivity.this, "Seleccionaste: " + productoSeleccionado.getNombre(), Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                Toast.makeText(MainActivity.this, "No seleccionaste nada", Toast.LENGTH_SHORT).show();
            }
        });

        btnDetalles.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Obtenemos el objeto Producto completo del Spinner
                Producto productoSeleccionado = (Producto) spinner.getSelectedItem();

                Intent intent = new Intent(MainActivity.this, DetallesActivity.class);
                intent.putExtra("producto", productoSeleccionado);

                startActivity(intent);
            }
        });

        btnAddProducto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddProductoActivity.class);
                startActivity(intent);
            }
        });

        btnAddPendiente.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, PendientesActivity.class);
                startActivity(intent);
            }
        });
    }
}
