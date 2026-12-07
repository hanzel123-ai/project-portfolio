package com.example.liuemotilog.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.liuemotilog.R;
import com.example.liuemotilog.model.Log_Entry;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Purpose: RecyclerView adapter that renders Log_Entry items in the log list screen.
 * Design rationale: Isolates list-item binding and timestamp formatting from Activity.
 * Outstanding issues: None known.
 */
public class LogEntryAdapter extends RecyclerView.Adapter<LogEntryAdapter.VH> {

    private final List<Log_Entry> items = new ArrayList<>();
    private final SimpleDateFormat fmt =
            new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());

    public void setItems(List<Log_Entry> newItems) {
        items.clear();
        items.addAll(newItems);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.row_log_entry, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Log_Entry entry = items.get(position);
        holder.tvType.setText(entry.getEmotion().getDisplayText());
        holder.tvTime.setText(fmt.format(entry.getTimestampMillis()));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        final TextView tvType;
        final TextView tvTime;

        VH(@NonNull View itemView) {
            super(itemView);
            tvType = itemView.findViewById(R.id.tvType);
            tvTime = itemView.findViewById(R.id.tvTime);
        }
    }
}


