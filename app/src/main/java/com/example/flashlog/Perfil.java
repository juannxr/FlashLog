package com.example.flashlog;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Perfil extends AppCompatActivity implements View.OnClickListener {


    private ImageView inicio;

    private ImageView add;

    private ImageView fav;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_perfil);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });
        inicio = findViewById(R.id.imageView8);
        inicio.setOnClickListener(this);

        add = findViewById(R.id.imageView10);
        add.setOnClickListener(this);


        fav = findViewById(R.id.imageView9);
        fav.setOnClickListener(this);


    }

    @Override
    public void onClick(View v) {


        if (v == inicio) {
            Intent i = new Intent(this, Login.class);
            startActivity(i);
        }
        if (v == add) {
            Intent i = new Intent(this, addproduct.class);
            startActivity(i);
        }
        if (v == fav) {
            Intent i = new Intent(this, Favoritos.class);
            startActivity(i);
        }
    }
}

