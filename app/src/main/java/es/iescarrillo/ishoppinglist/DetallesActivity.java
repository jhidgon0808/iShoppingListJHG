package es.iescarrillo.ishoppinglist;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetallesActivity extends AppCompatActivity {

    Button btnEditar, btnVolver;
    Producto productoRecibido;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalles);

        Intent intent = getIntent();

        productoRecibido = (Producto) intent.getSerializableExtra("producto");

        TextView tvNombre = findViewById(R.id.txtNombre);
        TextView tvNota = findViewById(R.id.txtNota);
        TextView tvEstado = findViewById(R.id.txtEstado);
        btnEditar = findViewById(R.id.btnEditar);
        btnVolver = findViewById(R.id.btnVolver);

        if (productoRecibido != null) {
            tvNombre.setText(productoRecibido.getNombre());
            tvNota.setText(productoRecibido.getNota());
            tvEstado.setText(productoRecibido.isEstado() ? "Comprado" : "Pendiente");
        }

        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentVolver = new Intent(DetallesActivity.this, MainActivity.class);
                intentVolver.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);

                startActivity(intentVolver);
            }
        });

        btnEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentEditar = new Intent(DetallesActivity.this, EditarProductoActivity.class);
                intentEditar.putExtra("producto_a_editar", productoRecibido);

                startActivity(intentEditar);
            }
        });
    }
}
