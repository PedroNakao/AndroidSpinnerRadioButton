package com.example.myapplication;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    /*
    @author: <Pedro Noboru Nakao Noronha>
    RA:1110482412047
     */

    private RadioButton rbqtd1;
    private RadioButton rbqtd2;
    private RadioButton rbqtd3;
    private TextView tvSaida;
    private Spinner spqtdface;
    private Button btnlancar;





    @SuppressLint("MissingInflatedId")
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

        rbqtd1 = findViewById(R.id.rbqtd1);
        rbqtd1.setChecked(true);
        rbqtd2 = findViewById(R.id.rbqtd2);
        rbqtd3 = findViewById(R.id.rbqtd3);
        spqtdface = findViewById(R.id.spqtdface);
        tvSaida = findViewById(R.id.tvSaida);
        btnlancar = findViewById(R.id.btnlancar);

        preencheSpinner();
        btnlancar.setOnClickListener(op -> lancar());


    }

    private void lancar() {
        StringBuffer buffer = new StringBuffer();
        Integer qtd = (Integer) spqtdface.getSelectedItem();
        qtd--;
        Random gerador = new Random();
        if (rbqtd1.isChecked()){
            int res = gerador.nextInt(qtd) + 1;
            buffer.append(res);
        } else if (rbqtd2.isChecked()){
            int res = gerador.nextInt(qtd) + 1;
            buffer.append(res);
            buffer.append(',');
            int res2 = gerador.nextInt(qtd) + 1 ;
            buffer.append(res2);
        } else if (rbqtd3.isChecked()){
            int res = gerador.nextInt(qtd) + 1;
            buffer.append(res);
            buffer.append(',');
            int res2 = gerador.nextInt(qtd) + 1;
            buffer.append(res2);
            buffer.append(',');
            int res3 = gerador.nextInt(qtd) + 1 ;
            buffer.append(res3);

        }

        tvSaida.setText(buffer.toString());
    }

    private void preencheSpinner() {
        List<Integer> lista = new ArrayList<>();
        lista.add(4);
        lista.add(6);
        lista.add(8);
        lista.add(10);
        lista.add(12);
        lista.add(20);
        lista.add(100);

        ArrayAdapter adapter = new ArrayAdapter(this, android.R.layout.simple_spinner_item, lista);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spqtdface.setAdapter(adapter);

    }
}