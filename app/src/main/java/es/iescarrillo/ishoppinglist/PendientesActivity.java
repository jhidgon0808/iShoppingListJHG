package es.iescarrillo.ishoppinglist;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class PendientesActivity extends AppCompatActivity {

    Spinner spinnerPendientes;
    Button btnGuardarPendiente, btnCancelarPendiente;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pendientes);

        spinnerPendientes = findViewById(R.id.spinnerPendientes);
        btnGuardarPendiente = findViewById(R.id.btnGuardarPendiente);
        btnCancelarPendiente = findViewById(R.id.btnCancelarPendiente);

        ArrayList<Producto> productosNoPendientes = new ArrayList<>();
        for (Producto p : MainActivity.listaDeProductos) {
            if (p.isEstado()) { // isEstado() == true significa que está comprado
                productosNoPendientes.add(p);
            }
        }

        ArrayAdapter<Producto> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, productosNoPendientes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPendientes.setAdapter(adapter);

        btnGuardarPendiente.setOnClickListener(v -> {

            Producto productoSeleccionado = (Producto) spinnerPendientes.getSelectedItem();


            if (productoSeleccionado == null) {
                Toast.makeText(this, "No hay productos para añadir a pendientes", Toast.LENGTH_SHORT).show();
                return;
            }

            productoSeleccionado.setEstado(false);

            Toast.makeText(this, productoSeleccionado.getNombre() + " añadido a pendientes", Toast.LENGTH_SHORT).show();

            finish();
        });

        btnCancelarPendiente.setOnClickListener(v -> {
            finish();
        });
    }
}
