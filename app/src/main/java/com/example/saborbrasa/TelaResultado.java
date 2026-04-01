package com.example.saborbrasa;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TelaResultado extends AppCompatActivity {
    Intent it;
    Button btnInicio,btnComprar;
    TextView txtExtrato,txtConta;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela_resultado);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btnInicio = findViewById(R.id.btnInicio);
        btnComprar = findViewById(R.id.btnNovopedido);
        txtExtrato = findViewById(R.id.txtExtrato);
        txtConta = findViewById(R.id.txtValorConta);

         String resumo = getIntent().getStringExtra("extrato");
        String resultado = getIntent().getStringExtra("ValorTotal");

        txtConta.setText(resultado);
        txtExtrato.setText(resumo);

        btnInicio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                it = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(it);
            }

        });
        btnComprar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                it = new Intent(getApplicationContext(), TelaCalculo.class);
                startActivity(it);
            }
        });
    }
}