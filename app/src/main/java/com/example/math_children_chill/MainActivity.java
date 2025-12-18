package com.example.math_children_chill;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

public class MainActivity extends AppCompatActivity {
    ImageView wood_sword, gold_sword, stone_sword, iron_sword, dimond_sword;
    Button run;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.actitvity_main);
        wood_sword = findViewById(R.id.wood_sword);
        gold_sword = findViewById(R.id.gold_sword);
        stone_sword = findViewById(R.id.stone_sword);
        iron_sword = findViewById(R.id.iron_sword);
        dimond_sword = findViewById(R.id.diamond_sword);
        run = findViewById(R.id.run);
        wood_sword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startFighting(1);
            }
        });

        gold_sword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startFighting(2);
            }
        });


        stone_sword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startFighting(3);
            }
        });

      iron_sword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startFighting(4);
            }
        });

//      dimond_sword.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                startFighting(5);
//            }
//        });

        run.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finishAffinity();
            }
        });
    }

    public void startFighting(int level)
    {
        Intent intent = new Intent(MainActivity.this, Fighting.class);
        intent.putExtra("level", level);
        startActivity(intent);
    }
}
//        Bundle bundle = new Bundle();
//        bundle.putInt("level",level);
//        bundle.putString("level_name",level_name);
//        intent.putExtras(bundle);
