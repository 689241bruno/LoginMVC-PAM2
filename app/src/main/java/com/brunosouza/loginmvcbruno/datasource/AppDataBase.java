package com.brunosouza.loginmvcbruno.datasource;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.brunosouza.loginmvcbruno.datamodel.UsuarioDataModel;

public class AppDataBase extends SQLiteOpenHelper {

    public static final String DB_NAME = "MVC.sqlite";
    public static int version = 1;
    SQLiteDatabase db;

    public AppDataBase(Context context) {
        super(context, DB_NAME, null, version);
        db = getWritableDatabase();
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(UsuarioDataModel.criarTabela());
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Lógica para atualizar o banco de dados em futuras versões
    }

    public boolean insert(String tabela, ContentValues dados) {
        boolean retorno = false;
        try {
            retorno = db.insert(tabela, null, dados) > 0;
        } catch (Exception e) {
            e.getMessage();
        }
        return retorno;
    }

    public Boolean checkUser(String userEmail) {
        db = getWritableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + UsuarioDataModel.TABELA + " WHERE " + UsuarioDataModel.EMAIL + " = ?", new String[]{userEmail});
        return cursor.getCount() > 0;
    }

    public Boolean checkUserPassword(String username, String password) {
        db = getWritableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + UsuarioDataModel.TABELA + " WHERE " + UsuarioDataModel.EMAIL + " = ? AND " + UsuarioDataModel.SENHA + " = ?", new String[]{username, password});
        return cursor.getCount() > 0;
    }
}