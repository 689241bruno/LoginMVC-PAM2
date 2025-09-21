package com.brunosouza.loginmvcbruno.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.brunosouza.loginmvcbruno.R;
import com.brunosouza.loginmvcbruno.controller.UsuarioController;
import com.brunosouza.loginmvcbruno.model.Usuario;

public class CadastroActivity extends AppCompatActivity {

    private EditText nomeUsuario, emailUsuario, senhaUsuario;
    private Button btnCadastrar, btnVoltar;

    private UsuarioController controller;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro);

        controller = new UsuarioController(getApplicationContext());
        initComponents();

        btnCadastrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validaCampos()) {
                    String nome = nomeUsuario.getText().toString();
                    String email = emailUsuario.getText().toString();
                    String senha = senhaUsuario.getText().toString();

                    if (controller.usuarioExiste(email)) {
                        Toast.makeText(CadastroActivity.this, "E-mail já cadastrado!", Toast.LENGTH_SHORT).show();
                    } else {
                        Usuario novoUsuario = new Usuario();
                        novoUsuario.setNome(nome);
                        novoUsuario.setEmail(email);
                        novoUsuario.setSenha(senha);

                        if (controller.incluir(novoUsuario)) {
                            Toast.makeText(CadastroActivity.this, "Usuário cadastrado com sucesso!", Toast.LENGTH_SHORT).show();
                            // Redirecionar de volta para a tela de login
                            Intent intent = new Intent(CadastroActivity.this, MainActivity.class);
                            startActivity(intent);
                            finish();
                        } else {
                            Toast.makeText(CadastroActivity.this, "Erro ao cadastrar usuário.", Toast.LENGTH_SHORT).show();
                        }
                    }
                } else {
                    Toast.makeText(CadastroActivity.this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnVoltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CadastroActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void initComponents() {
        nomeUsuario = findViewById(R.id.edt_nome);
        emailUsuario = findViewById(R.id.edt_email);
        senhaUsuario = findViewById(R.id.edt_senha);
        btnCadastrar = findViewById(R.id.btn_cadastrar_novo);
        btnVoltar = findViewById(R.id.btn_voltar);
    }

    private boolean validaCampos() {
        String nome = nomeUsuario.getText().toString();
        String email = emailUsuario.getText().toString();
        String senha = senhaUsuario.getText().toString();
        return !nome.isEmpty() && !email.isEmpty() && !senha.isEmpty();
    }
}