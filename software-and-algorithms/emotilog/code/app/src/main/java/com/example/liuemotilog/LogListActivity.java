package com.example.liuemotilog;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.liuemotilog.model.LogRepo;
import com.example.liuemotilog.ui.LogEntryAdapter;

/**
 * Purpose: Shows the list of logged emoticon events with timestamps.
 * Design rationale: Reads session data from LogRepo singleton and displays using RecyclerView.
 * Outstanding issues: None known.
 */
public class LogListActivity extends AppCompatActivity {

    private LogRepo repo;
    private LogEntryAdapter adapter;
    private TextView tvLogCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_log_list);

        repo = LogRepo.getInstance();

        tvLogCount = findViewById(R.id.tvLogCount);
        RecyclerView rvLogs = findViewById(R.id.rvLogs);

        adapter = new LogEntryAdapter();
        rvLogs.setLayoutManager(new LinearLayoutManager(this));
        rvLogs.setAdapter(adapter);

        refresh();
    }

    @Override
    protected void onResume() {
        super.onResume();
        refresh();
    }

    private void refresh() {
        tvLogCount.setText("Total logs: " + repo.size());
        adapter.setItems(repo.getAll());
    }
}

