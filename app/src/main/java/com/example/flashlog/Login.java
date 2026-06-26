package com.example.flashlog;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Login extends AppCompatActivity implements View.OnClickListener {

    private ImageView btn;
    private ImageView btn3;
    private ImageView btn5;
    private ImageView btn7;

    private ImageView btn9;
    private ImageView btn10;
    private ImageView fav;

    private TextView btn2;
    private TextView btn4;
    private TextView btn6;
    private TextView btn8;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btn = findViewById(R.id.imageView5);
        btn.setOnClickListener(this);

        btn2 = findViewById(R.id.textView4);
        btn2.setOnClickListener(this);

        btn3 = findViewById(R.id.imageView7);
        btn3.setOnClickListener(this);

        btn4 = findViewById(R.id.textView7);
        btn4.setOnClickListener(this);

        btn5 = findViewById(R.id.imageView6);
        btn5.setOnClickListener(this);

        btn6 = findViewById(R.id.textView5);
        btn6.setOnClickListener(this);

        btn7 = findViewById(R.id.imageView4);
        btn7.setOnClickListener(this);

        btn8 = findViewById(R.id.textView2);
        btn8.setOnClickListener(this);

        btn9 = findViewById(R.id.imageView10);
        btn9.setOnClickListener(this);

        btn10 = findViewById(R.id.imageView2);
        btn10.setOnClickListener(this);

        fav = findViewById(R.id.imageView9);
        fav.setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {
        if(v == btn){
            Intent i = new Intent(this, CompraXbox.class);
            startActivity(i);
        }
        if(v == btn2){
            Intent i = new Intent(this, CompraXbox.class);
            startActivity(i);
        }
        if(v == btn3){
            Intent i = new Intent(this, CompraSkate.class);
            startActivity(i);
        }
        if(v == btn4){
            Intent i = new Intent(this, CompraSkate.class);
            startActivity(i);
        }
        if(v == btn5){
            Intent i = new Intent(this, CompraFunko.class);
            startActivity(i);
        }
        if(v == btn6){
            Intent i = new Intent(this, CompraFunko.class);
            startActivity(i);
        }
        if(v == btn7){
            Intent i = new Intent(this, CompraPS5.class);
            startActivity(i);
        }
        if(v == btn8){
            Intent i = new Intent(this, CompraPS5.class);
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
        if(v == fav){
            Intent i = new Intent(this, Favoritos.class);
            startActivity(i);
        }
    }
}