package com.example.saborbrasa;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

public class TelaCalculo extends AppCompatActivity {
    Intent it;
    EditText edtConsumo,edtCouvert,edtDividir;
    Button btnCalcular,btnVoltar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela_calculo);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        edtConsumo = findViewById(R.id.edtConsumo);
        edtCouvert = findViewById(R.id.edtCouvert);
        edtDividir = findViewById(R.id.edtDividir);

        btnCalcular = findViewById(R.id.btnCalcular);
        btnVoltar = findViewById(R.id.btnInicio);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String sConsumo = edtConsumo.getText().toString().trim();
                String sCouvert = edtCouvert.getText().toString().trim();
                String sDividir = edtDividir.getText().toString().trim();

                // 2. Verificar se estão vazias ANTES de converter
                if (sConsumo.isEmpty() || sCouvert.isEmpty() || sDividir.isEmpty()) {
                    mostrarSnackbar("Por favor, preencha todos os campos");
                    return; // Para a execução aqui
                }
                try {
                    // 3. Agora é seguro converter
                    double consumo = Double.parseDouble(sConsumo);
                    double couvert = Double.parseDouble(sCouvert);
                    int dividir = Integer.parseInt(sDividir);

                    // 4. Validar valores lógicos (ex: não dividir por zero)
                    if (dividir <= 0) {
                        mostrarSnackbar("A quantidade de pessoas deve ser maior que 0");
                    } else {
                       Double contatotal = consumo + couvert ;
                       String sconsumo =String.format("%.2f",consumo);
                        String scouvert =String.format("%.2f",couvert);
                        String scontatotal =String.format("%.2f",contatotal);
                        String scontatotalfx =String.format("%.2f",contatotal*0.10);
                        String sdivisao =String.format("%.2f",contatotal/dividir);
                       String Extrato= "";
                        String extrato =("-").repeat(90)+"\nExtrato:"+(" ").repeat(80)+"Total\n";
                        extrato += "Consumo:"+(" ").repeat(68)+"R$"+sconsumo+ "\n";
                        extrato += "Couvert Art:"+(" ").repeat(65)+"R$"+scouvert+ "\n";
                        extrato += "Numero de pessoas:"+(" ").repeat(58)+""+dividir+ "\n";
                        extrato += "\nValor total sem taxas:"+(" ").repeat(47)+"R$"+scontatotal+ "\n";
                        extrato += "Taxa de 10%:"+(" ").repeat(63)+"R$"+scontatotalfx+ "\n";
                        extrato += "Valor por pessoa:"+(" ").repeat(55)+"R$"+sdivisao+ "\n";
                        extrato +=("-").repeat(90)+"\n";



                        it = new Intent(getApplicationContext(), TelaResultado.class);
                        it.putExtra("extrato", extrato);
                        String totalFormatado = String.format("%.2f", contatotal*1.10);
                        it.putExtra("ValorTotal", "Valor da conta: "+(" ").repeat(33)+"R$"+totalFormatado);
                        startActivity(it);
                    }

                } catch (NumberFormatException e) {
                    mostrarSnackbar("Digite apenas números válidos");
                }

            }
        });
        btnVoltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                it = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(it);
            }
        });
    }
    private void mostrarSnackbar(String mensagem) {
        Snackbar.make(findViewById(android.R.id.content), mensagem, Snackbar.LENGTH_LONG)
                .setBackgroundTint(Color.parseColor("#B1E2B3"))
                .setTextColor(Color.WHITE)
                .show();
    }
}