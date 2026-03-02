package co.edu.unipiloto.constraintlayoutlab;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CombustibleActivity extends AppCompatActivity {

    EditText txtCantidad;
    EditText txtEmpleado;
    Spinner spinnerCombustible;
    Button btnRegistrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        txtEmpleado = findViewById(R.id.txtEmpleado);
        txtCantidad = findViewById(R.id.txtCantidad);
        spinnerCombustible = findViewById(R.id.spinnerCombustible);
        btnRegistrar = findViewById(R.id.btnRegistrar);

        String[] combustibles = {
                "Gasolina Corriente",
                "Gasolina Extra",
                "ACPM",
                "Diésel"
        };

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        combustibles
                );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerCombustible.setAdapter(adapter);

        btnRegistrar.setOnClickListener(v -> {

            String empleado =
                    txtEmpleado.getText().toString();

            String cantidad =
                    txtCantidad.getText().toString();

            String combustible =
                    spinnerCombustible
                            .getSelectedItem()
                            .toString();
            if(empleado.isEmpty() || cantidad.isEmpty()){
                Toast.makeText(this,
                        "Complete todos los campos",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(
                    this,
                    "Empleado: " + empleado +
                            "\nCantidad: " + cantidad +
                            "\nCombustible: " + combustible,
                    Toast.LENGTH_LONG
            ).show();
        });
    }
}