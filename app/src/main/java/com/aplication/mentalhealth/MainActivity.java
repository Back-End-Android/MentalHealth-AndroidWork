package com.aplication.mentalhealth;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Button btnStart = findViewById(R.id.startButton);
        EditText editName = findViewById(R.id.editName);

        btnStart.setOnClickListener(v -> {
            String nome = editName.getText().toString().trim();

            // Verifica se o nome não está vazio
            if (nome.isEmpty()) {
                Toast.makeText(this, "Por favor, digite seu nome", Toast.LENGTH_SHORT).show();
                return;
            }

            // Inicia o serviço (se necessário)
            Intent intentService = new Intent(this, MyService.class);
            intentService.putExtra("nome", nome);
            startService(intentService);

            // Inicia a próxima activity
            Intent intentActivity = new Intent(this, SecondActivity.class);
            intentActivity.putExtra("nome", nome); // Passa o nome para a próxima tela
            startActivity(intentActivity);
        });
    }
//    // Referência para o receiver que escutará quando o cálculo for finalizado
//    private BroadcastReceiver meuReceiver;
//
//    @Override
//    protected void onStart() {
//        super.onStart();
//
//        // Instancia o receiver e o registra para escutar o evento de "CALCULO_FINALIZADO"
//        meuReceiver = new MeuReceiver(btnConsultar);
//        registerReceiver(meuReceiver, new IntentFilter("CALCULO_FINALIZADO"), Context.RECEIVER_EXPORTED);
//    }
//
//    @Override
//    protected void onStop() {
//        super.onStop();
//
//        // Remove o receiver para evitar vazamento de memória quando a Activity não estiver visível
//        unregisterReceiver(meuReceiver);
//    }

}