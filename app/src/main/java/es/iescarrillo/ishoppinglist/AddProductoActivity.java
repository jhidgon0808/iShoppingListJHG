package es.iescarrillo.ishoppinglist;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class AddProductoActivity extends AppCompatActivity {

    private EditText etNombreProducto, etNotaProducto;
    private CheckBox cbComprado;
    private Button btnGuardar, btnCancelar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_producto);

        etNombreProducto = findViewById(R.id.etNombreProducto);
        etNotaProducto = findViewById(R.id.etNotaProducto);
        cbComprado = findViewById(R.id.cbComprado);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnCancelar = findViewById(R.id.btnCancelar);

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = etNombreProducto.getText().toString();
                String nota = etNotaProducto.getText().toString();
                boolean comprado = cbComprado.isChecked();

                int id = MainActivity.listaDeProductos.size() + 1;
                Producto nuevoProducto = new Producto(id, nombre, nota, comprado);

                MainActivity.listaDeProductos.add(nuevoProducto);

                finish();
            }
        });

        btnCancelar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
