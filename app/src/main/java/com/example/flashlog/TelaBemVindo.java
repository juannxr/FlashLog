package com.example.flashlog;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TelaBemVindo extends AppCompatActivity implements View.OnClickListener{

    private LinearLayout btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_telabemvindo);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btn = findViewById(R.id.main);
        btn.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
       if(v == btn){
           Intent i = new Intent(this, Login.class);
           startActivity(i);
       }
    }
}