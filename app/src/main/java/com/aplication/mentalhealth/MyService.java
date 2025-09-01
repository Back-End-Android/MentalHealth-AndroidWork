package com.aplication.mentalhealth;

import android.app.Service;
import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.IBinder;
import android.util.Log;

public class MyService extends Service {

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {

        // Recupera o parametro da intent
        String nome = intent.getStringExtra("nome");

        final String nomeParaProcessar;
        if (nome == null) {
            nomeParaProcessar = "Usuário";
        } else {
            nomeParaProcessar = nome;
        }
        // Executa o processamento em uma nova thread para não travar a UI
        new Thread(() -> {
            try {
                Thread.sleep(2000); // Simula um delay de 2 segundos

                String resultadoProcessado = processarNome(nomeParaProcessar);

                // Grava o resultado no banco de dados SQLite
                gravarResultadoNoBanco(resultadoProcessado);

                // Envia um broadcast indicando que o cálculo foi finalizado
                Intent broadcastIntent = new Intent("PROCESSAMENTO_FINALIZADO");
                broadcastIntent.putExtra("resultado_processado", resultadoProcessado);
                sendBroadcast(broadcastIntent);

                // Registra no log
                Log.d("MentalHealth", "Nome Processado: " + resultadoProcessado);

                // Finaliza o serviço explicitamente
                stopSelf();

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }).start();

        // Indica que o serviço não deve ser recriado automaticamente se for finalizado pelo sistema
        return START_NOT_STICKY;
    }
    private String processarNome(String nome) {
        return "Olá, " + nome.toUpperCase() + "! Seu nome tem " + nome.length() + " letras.";
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    // Grava o Valor Processado no Banco de Dados Local
    private void gravarResultadoNoBanco(String resultado) {
        BankHelper helper = new BankHelper(this);
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nome", resultado);
        db.insert("nomes", null, values);
        db.close();
    }
}