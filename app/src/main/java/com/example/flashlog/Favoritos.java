package com.example.flashlog;

import android.content.Intent;
import android.os.Bundle;
import android.text.Layout;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Favoritos extends AppCompatActivity implements View.OnClickListener {

    private ImageView inicio;

    private LinearLayout favorito;
    private ImageView add;
    private ImageView cor;
    private boolean rosa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_favoritos);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        favorito = findViewById(R.id.layoutfav);

        inicio = findViewById(R.id.imageView8);
        inicio.setOnClickListener(this);

        add = findViewById(R.id.imageView10);
        add.setOnClickListener(this);

        cor = findViewById(R.id.imageView12);
        cor.setOnClickListener(this);

        rosa = false;
    }

    @Override
    public void onClick(View v) {
        if(v == cor){
            if(rosa == false) {
                rosa = true;
                cor.setImageResource(R.drawable.cora);
                favorito.setVisibility(View.GONE);
            }else{
                rosa = false;
                cor.setImageResource(R.drawable.coosa);
            }
        }
        if(v == inicio){
            Intent i = new Intent(this, Login.class);
            startActivity(i);
        }
        if(v == add){
            Intent i = new Intent(this, addproduct.class);
            startActivity(i);
        }
    }
}