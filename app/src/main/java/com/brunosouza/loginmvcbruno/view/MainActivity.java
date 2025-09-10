package com.brunosouza.loginmvcbruno.view;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.brunosouza.loginmvcbruno.R;
import com.brunosouza.loginmvcbruno.controller.UsuarioController;
import com.brunosouza.loginmvcbruno.model.Usuario;

public class MainActivity extends AppCompatActivity {
    UsuarioController controller;
    Usuario usuario;
    EditText userName, password;
    Button signIn, signUp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initComponents();

        signIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean camposValidados = validaCampos();
                if(validaCampos() ) {
                    usuario = new Usuario();
                    controller = new UsuarioController(getApplicationContext);

                    Intent intent = new Intent(MainActivity.this, LoinActivity.class);
                    startActivity(intent);
                }else{

                }
            }


        });

    }
}