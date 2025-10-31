// Archivo: DetallesActivity.java
package es.iescarrillo.ishoppinglist;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;       // Importar la clase View
import android.widget.Button;    // Importar la clase Button
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetallesActivity extends AppCompatActivity {

    // Declaramos las variables para los botones
    Button btnEditar, btnVolver;
    Producto productoRecibido; // Hacemos la variable accesible en toda la clase

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalles);

        Intent intent = getIntent();

        productoRecibido = (Producto) intent.getSerializableExtra("producto");

        TextView tvNombre = findViewById(R.id.txtNombre);
        TextView tvNota = findViewById(R.id.txtNota);
        TextView tvEstado = findViewById(R.id.txtEstado);
        btnEditar = findViewById(R.id.btnEditar);     // Enlazar el botón de editar
        btnVolver = findViewById(R.id.btnVolver);     // Enlazar el botón de volver

        if (productoRecibido != null) {
            tvNombre.setText(productoRecibido.getNombre());
            tvNota.setText(productoRecibido.getNota());
            tvEstado.setText(productoRecibido.isEstado() ? "Comprado" : "Pendiente");
        }

        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent volverIntent = new Intent(DetallesActivity.this, MainActivity.class);
                volverIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);

                startActivity(volverIntent);
            }
        });

        btnEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent editarIntent = new Intent(DetallesActivity.this, EditarProductoActivity.class);
                editarIntent.putExtra("producto_a_editar", productoRecibido);

                startActivity(editarIntent);
            }
        });
    }
}
