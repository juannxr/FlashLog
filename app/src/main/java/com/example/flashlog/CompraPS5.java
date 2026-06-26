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

public class CompraPS5 extends AppCompatActivity implements View.OnClickListener {

    private ImageView cor;
    private ImageView inicio;

    private ImageView btn9;
    private ImageView btn10;
    private ImageView fav;
    private boolean rosa;

    private int favoritos;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_compraps5);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });
        inicio = findViewById(R.id.imageView8);
        inicio.setOnClickListener(this);

        cor = findViewById(R.id.imageView11);
        cor.setOnClickListener(this);

        fav = findViewById(R.id.imageView9);
        fav.setOnClickListener(this);

        btn9 = findViewById(R.id.imageView10);
        btn9.setOnClickListener(this);

        btn10 = findViewById(R.id.imageView2);
        btn10.setOnClickListener(this);

        rosa = false;
    }

    @Override
    public void onClick(View v) {
        if(v == cor){
            if(rosa == false) {
                rosa = true;
                cor.setImageResource(R.drawable.coosa);
            }else{
                rosa = false;
                cor.setImageResource(R.drawable.cora);
            }
        }
        if(v == inicio){
            Intent i = new Intent(this, Login.class);
            startActivity(i);
        }
        if(v == fav){
            Intent i = new Intent(this, Favoritos.class);
            startActivity(i);
        }
        if(v == btn9){
            Intent i = new Intent(this, addproduct.class);
            startActivity(i);
        }
        if(v == btn10){
            Intent i = new Intent(this, Perfil.class);
            startActivity(i);
        }

    }
}
