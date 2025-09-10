package com.brunosouza.loginmvcbruno.datasource;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.brunosouza.loginmvcbruno.datamodel.UsuarioDataModel;

public class AppDataBase extends SQLiteOpenHelper {
    SQLiteDatabase sqLiteDataBase;
    public static final String DB_NAME = "app.sqlite";
    public static int version = 1;
    public AppDataBase(Context context) {
        super(context, DB_NAME, null, version);
        sqLiteDataBase = getWritableDatabase();
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL(UsuarioDataModel.criarTabela());
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }

    public boolean insert(String tabela, ContentValues dados) {
        sqLiteDataBase = getWritableDatabase();
        boolean retorno = false;
        try {
            retorno = sqLiteDataBase.insert(tabela, null, dados) > 0;

        } catch (Exception e) {
            e.getMessage();
        }
        return retorno;
    }

    public boolean checkUserPassword(String email, String senha) {
        sqLiteDataBase=getWritableDatabase();

        Cursor cursor = sqLiteDataBase.rawQuery("SELECT * FROM usuario WHERE email=? AND senha=?", new String[] {email, senha});
        return cursor.getCount() > 0;
    }

    public boolean checkUser(String email) {
        sqLiteDataBase=getWritableDatabase();

        Cursor cursor = sqLiteDataBase.rawQuery("SELECT * FROM usuario WHERE email=?", new String[] {email});
        return cursor.getCount() > 0;
    }

}
