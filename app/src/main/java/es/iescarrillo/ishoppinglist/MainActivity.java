package es.iescarrillo.ishoppinglist;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //CREAMOS EL SPINNER
        Spinner spinner= findViewById(R.id.spinner);
        Button btnDetalles= findViewById(R.id.detalles);
        Button btnaLista=findViewById(R.id.aLista);
        Button btnaPendiente=findViewById(R.id.aPendientes);

        //ACCION AL BOTON
        btnDetalles.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                public void onClick(View v) {
                    // 1. Crea un Intent, pero ¿hacia dónde va?
                    Intent intent = new Intent(Detalles.this);
                    // 2. Intenta añadir datos, pero de forma incorrecta.
                    intent.putExtra(spinner.getSelectedItem());
                    // 3. Inicia una nueva actividad.
                     startActivity(intent);
                }
            }
        });


        //ACCION AL SPINNER
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener(){
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                //Obtener el elemento seleccionado del Spinner
                String seleccion = parent.getItemAtPosition(position).toString();

                //Mostrar mensaje
                Toast.makeText(MainActivity.this, "Seleccionaste:", Toast.LENGTH_SHORT).show();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                //Mostrar mensaje
                Toast.makeText(MainActivity.this,"No seleccionaste nada: ", Toast.LENGTH_SHORT).show();
            }
        });


    }
}