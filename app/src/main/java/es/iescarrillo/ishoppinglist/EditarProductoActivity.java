package es.iescarrillo.ishoppinglist;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EditarProductoActivity extends AppCompatActivity {
    private EditText etEditarNombreProducto, etEditarNotaProducto;
    private CheckBox cbEditarComprado;
    private Button btnActualizar, btnCancelarActualizacion;
    private Producto productoAEditar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar_producto);

        Intent intent = getIntent();
        productoAEditar = (Producto) intent.getSerializableExtra("producto_a_editar");

        etEditarNombreProducto = findViewById(R.id.etEditarNombreProducto);
        etEditarNotaProducto = findViewById(R.id.etEditarNotaProducto);
        cbEditarComprado = findViewById(R.id.cbEditarComprado);
        btnActualizar = findViewById(R.id.btnActualizar);
        btnCancelarActualizacion = findViewById(R.id.btnCancelarActualizacion);

        if (productoAEditar != null) {
            etEditarNombreProducto.setText(productoAEditar.getNombre());
            etEditarNotaProducto.setText(productoAEditar.getNota());
            cbEditarComprado.setChecked(productoAEditar.isEstado());
        } else {
            Toast.makeText(this, "No se pudo cargar el producto", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        btnActualizar.setOnClickListener(v -> {
            String nuevoNombre = etEditarNombreProducto.getText().toString();
            String nuevaNota = etEditarNotaProducto.getText().toString();
            boolean nuevoEstado = cbEditarComprado.isChecked();

            for (Producto p : MainActivity.listaDeProductos) {
                if (p.getId() == productoAEditar.getId()) {
                    p.setNombre(nuevoNombre);
                    p.setNota(nuevaNota);
                    p.setEstado(nuevoEstado);
                    break;
                }
            }

            Toast.makeText(this, "Producto actualizado", Toast.LENGTH_SHORT).show();

            Intent intentPrincipal = new Intent(EditarProductoActivity.this, MainActivity.class);
            intentPrincipal.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intentPrincipal);
            finish();
        });

        btnCancelarActualizacion.setOnClickListener(v -> finish());
    }
}
