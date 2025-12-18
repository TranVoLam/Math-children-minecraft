package com.example.math_children_chill;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;


public class option_end_game extends AppCompatActivity {


    Button again, stop, next;

    TextView comment;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.option_end_game);

        again = findViewById(R.id.again);
        stop = findViewById(R.id.stop);
        next = findViewById(R.id.next);

        comment = findViewById(R.id.comment);

        Intent option_again = getIntent();
        int level_number = option_again.getIntExtra("level", 0);
        boolean win = option_again.getBooleanExtra("win", false);

        if (win)
        {
            if (level_number == 5)
            {
                comment.setText(R.string.end);
            } else {
                comment.setText(R.string.win);
                next.setVisibility(View.VISIBLE);
            }
        }

        again.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent again = new Intent(option_end_game.this, Fighting.class);
                again.putExtra("level", level_number);
                startActivity(again);
            }
        });
        stop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent stop_now = new Intent(option_end_game.this, MainActivity.class);
                stop_now.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP|Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(stop_now);
            }
        });

        next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent next = new Intent(option_end_game.this, Fighting.class);
                next.putExtra("level", level_number + 1);
                next.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(next);
            }
        });
    }
}
