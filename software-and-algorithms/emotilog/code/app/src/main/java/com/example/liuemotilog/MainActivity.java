package com.example.liuemotilog;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.liuemotilog.model.Emotion;
import com.example.liuemotilog.model.LogRepo;

/**
 * Purpose: Displays the main screen with preset emoticon buttons for quick logging.
 * Design rationale: Keeps UI interaction (button clicks + navigation) here; delegates data storage to LogRepo.
 * Outstanding issues: None known.
 */
public class MainActivity extends AppCompatActivity {

    private LogRepo repo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        repo = LogRepo.getInstance();

        Button btnHappy = findViewById(R.id.btnHappy);
        Button btnSad = findViewById(R.id.btnSad);
        Button btnGrateful = findViewById(R.id.btnGrateful);
        Button btnAngry = findViewById(R.id.btnAngry);
        Button btnExcited = findViewById(R.id.btnExcited);
        Button btnTired = findViewById(R.id.btnTired);

        btnHappy.setOnClickListener(v -> log(Emotion.Happy));
        btnSad.setOnClickListener(v -> log(Emotion.Sad));
        btnGrateful.setOnClickListener(v -> log(Emotion.Grateful));
        btnAngry.setOnClickListener(v -> log(Emotion.Angry));
        btnExcited.setOnClickListener(v -> log(Emotion.Excited));
        btnTired.setOnClickListener(v -> log(Emotion.Tired));

        findViewById(R.id.btnViewLogs).setOnClickListener(v ->
                startActivity(new Intent(this, LogListActivity.class)));

        findViewById(R.id.btnSummary).setOnClickListener(v ->
                startActivity(new Intent(this, SummaryActivity.class)));
    }

    private void log(Emotion emotion) {
        repo.addEntry(emotion);
        Toast.makeText(
                this,
                "Logged " + emotion.getDisplayText() + " (total: " + repo.size() + ")",
                Toast.LENGTH_SHORT
        ).show();
    }
}
