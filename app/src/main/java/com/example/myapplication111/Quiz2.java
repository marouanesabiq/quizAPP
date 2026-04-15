package com.example.myapplication111;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Quiz2 extends AppCompatActivity {
    RadioGroup rg;
    RadioButton rb;
    Button bNext;
    int score;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz2);

        rg = findViewById(R.id.rg);
        bNext = findViewById(R.id.bNext);

        score = getIntent().getIntExtra("score", 0);
        
        final String repCorrect = getString(R.string.right);

        bNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int checkedId = rg.getCheckedRadioButtonId();
                if (checkedId == -1) {
                    Toast.makeText(getApplicationContext(), R.string.choose_answer, Toast.LENGTH_SHORT).show();
                } else {
                    rb = findViewById(checkedId);
                    if (rb.getText().toString().equals(repCorrect)) {
                        score += 1;
                    }
                    Intent intent = new Intent(Quiz2.this, Quiz3.class);
                    intent.putExtra("score", score);
                    startActivity(intent);
                    overridePendingTransition(R.anim.exit, R.anim.entry);
                    finish();
                }
            }
        });
    }
}
