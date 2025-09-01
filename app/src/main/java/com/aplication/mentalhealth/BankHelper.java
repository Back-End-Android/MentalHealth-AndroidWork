package com.aplication.mentalhealth;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class BankHelper extends SQLiteOpenHelper {
    private static final String NOME_DB = "mentalhealth.db";
    private static final int VERSAO_DB = 1;

    public BankHelper(Context context) {
        super(context, NOME_DB, null, VERSAO_DB);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE nomes (_id INTEGER PRIMARY KEY AUTOINCREMENT, nome VARCHAR(65))");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS nomes");
        onCreate(db); // Recria a estrutura após descartar a antiga
    }

}
