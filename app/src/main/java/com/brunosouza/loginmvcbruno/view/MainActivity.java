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

public class MainActivity extends AppCompatActivity {

    private EditText nomeUsuario, emailUsuario, senhaUsuario;
    private Button cadastrar, entrar;

    private UsuarioController controller;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        controller = new UsuarioController(getApplicationContext());
        initComponents();

        cadastrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, CadastroActivity.class);
                startActivity(intent);
            }
        });

        entrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validaCampos()) {
                    String email = emailUsuario.getText().toString();
                    String senha = senhaUsuario.getText().toString();

                    if (controller.usuarioESenhaExistem(email, senha)) {
                        Toast.makeText(MainActivity.this, "Login realizado com sucesso", Toast.LENGTH_SHORT).show();
                        // Redirecionar para a HomeActivity
                        Intent intent = new Intent(MainActivity.this, HomeActivity.class);
                        startActivity(intent);
                    } else {
                        Toast.makeText(MainActivity.this, "E-mail ou senha incorretos", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(MainActivity.this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void initComponents() {
        // Inicializa os elementos de layout
        emailUsuario = findViewById(R.id.edt_email);
        senhaUsuario = findViewById(R.id.edt_senha);
        cadastrar = findViewById(R.id.btn_cadastrar);
        entrar = findViewById(R.id.btn_entrar);
    }

    private boolean validaCampos() {
        String email = emailUsuario.getText().toString();
        String senha = senhaUsuario.getText().toString();
        return !email.isEmpty() && !senha.isEmpty();
    }
}