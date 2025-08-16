package com.example.practicaencasaapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText; // Importar EditText
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btnHolaMundo;
    EditText etCustomSaludo;
    Button btnRegistrarCustomSaludo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        btnHolaMundo = findViewById(R.id.btnHolaMundo);
        etCustomSaludo = findViewById(R.id.etCustomSaludo);
        btnRegistrarCustomSaludo = findViewById(R.id.btnRegistrarCustomSaludo);



        if (btnRegistrarCustomSaludo != null && etCustomSaludo != null) {
            btnRegistrarCustomSaludo.setOnClickListener(v -> {
                String saludoPersonalizado = etCustomSaludo.getText().toString();
                if (saludoPersonalizado.isEmpty()) {
                    Toast.makeText(this, "Por favor, ingresa un saludo", Toast.LENGTH_SHORT).show();
                } else {
                    // Aquí es donde normalmente guardarías el saludo, por ejemplo, en una base de datos o lista.
                    // Por ahora, solo mostramos el mensaje de éxito y limpiamos el campo.
                    Toast.makeText(this, "Se guardó con éxito", Toast.LENGTH_SHORT).show();
                    etCustomSaludo.setText(""); // Limpiar el EditText
                }
            });
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}