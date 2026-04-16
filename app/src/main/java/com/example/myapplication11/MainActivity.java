package com.example.myapplication11;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.graphics.Insets;

public class MainActivity extends AppCompatActivity {

    public static final String dataUserCache = "";
    private static final int modo_private = Context.MODE_PRIVATE;

    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;

    EditText edtNombre, edtEdad;
    Spinner spCategoria;
    Button btnGuardar;

    String[] categorias = {"Deportes","Música","Cine"};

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

        edtNombre = findViewById(R.id.edtNombre);
        edtEdad = findViewById(R.id.edtEdad);
        spCategoria = findViewById(R.id.spCategoria);
        btnGuardar = findViewById(R.id.btnGuardar);

        sharedPreferences = getSharedPreferences(dataUserCache,modo_private);
        editor = sharedPreferences.edit();

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categorias);
        spCategoria.setAdapter(adapter);

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(edtNombre.getText().toString().isEmpty() || edtEdad.getText().toString().isEmpty()){
                    Toast.makeText(MainActivity.this,"Campos vacios",Toast.LENGTH_LONG).show();
                }else{

                    String nombre = edtNombre.getText().toString();
                    String edad = edtEdad.getText().toString();
                    String categoria = spCategoria.getSelectedItem().toString();

                    editor.putString("nombre",nombre);
                    editor.putString("edad",edad);
                    editor.putString("categoria",categoria);
                    editor.commit();

                    redireccionar(categoria);
                }
            }
        });
    }

    private void redireccionar(String categoria) {

        if(categoria.equals("Deportes")){
            Intent i = new Intent(MainActivity.this,DeportesActivity.class);
            startActivity(i);
            finish();
        }else if(categoria.equals("Música")){
            Intent i = new Intent(MainActivity.this,MusicaActivity.class);
            startActivity(i);
            finish();
        }else if(categoria.equals("Cine")){
            Intent i = new Intent(MainActivity.this,CineActivity.class);
            startActivity(i);
            finish();
        }
    }
}