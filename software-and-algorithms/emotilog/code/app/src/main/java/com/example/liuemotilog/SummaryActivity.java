package com.example.liuemotilog;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.liuemotilog.model.Emotion;
import com.example.liuemotilog.model.LogRepo;
import com.example.liuemotilog.model.SummaryS;
import com.example.liuemotilog.ui.SummaryA;

import java.util.Map;

/**
 * Purpose: Shows daily summary counts for logged emoticons (today).
 * Design rationale: Summary logic is in SummaryS; UI handles display only.
 * Outstanding issues: Today-only; no date selection.
 */
public class SummaryActivity extends AppCompatActivity {

    private LogRepo repo;
    private SummaryS summaryService;
    private SummaryA adapter;
    private TextView tvSummaryTotal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        repo = LogRepo.getInstance();
        summaryService = new SummaryS();

        tvSummaryTotal = findViewById(R.id.tvSummaryTotal);

        RecyclerView rvSummary = findViewById(R.id.rvSummary);
        rvSummary.setLayoutManager(new LinearLayoutManager(this));
        adapter = new SummaryA();
        rvSummary.setAdapter(adapter);

        refresh();
    }

    @Override
    protected void onResume() {
        super.onResume();
        refresh();
    }

    private void refresh() {
        Map<Emotion, Integer> counts = summaryService.countForToday(repo.getAll());

        int total = 0;
        for (Integer c : counts.values()) {
            total += (c == null ? 0 : c);
        }

        tvSummaryTotal.setText("Total today: " + total);
        adapter.setData(counts);
    }
}

