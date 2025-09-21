package com.brunosouza.loginmvcbruno.controller;

import android.content.ContentValues;
import android.content.Context;
import com.brunosouza.loginmvcbruno.datamodel.UsuarioDataModel;
import com.brunosouza.loginmvcbruno.datasource.AppDataBase;
import com.brunosouza.loginmvcbruno.model.Usuario;
import java.util.List;

public class UsuarioController extends AppDataBase implements iCrud<Usuario> {

    ContentValues dadosDoObjeto;

    public UsuarioController(Context context) {
        super(context);
    }

    @Override
    public boolean incluir(Usuario obj) {
        dadosDoObjeto = new ContentValues();
        dadosDoObjeto.put(UsuarioDataModel.NOME, obj.getNome());
        dadosDoObjeto.put(UsuarioDataModel.EMAIL, obj.getEmail());
        dadosDoObjeto.put(UsuarioDataModel.SENHA, obj.getSenha());
        return insert(UsuarioDataModel.TABELA, dadosDoObjeto);
    }

    @Override
    public boolean alterar(Usuario obj) {
        // Implementar a lógica para alterar
        return false;
    }

    @Override
    public boolean deletar(Usuario obj) {
        // Implementar a lógica para deletar
        return false;
    }

    @Override
    public List<Usuario> listar() {
        // Implementar a lógica para listar
        return null;
    }

    public boolean usuarioExiste(String email) {
        return checkUser(email);
    }

    public boolean usuarioESenhaExistem(String email, String senha) {
        return checkUserPassword(email, senha);
    }
}