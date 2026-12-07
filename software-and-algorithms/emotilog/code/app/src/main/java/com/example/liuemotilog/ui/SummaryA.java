/**
 * RecyclerView adapter to display per-emoticon counts for daily summary.
 */
package com.example.liuemotilog.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.liuemotilog.R;
import com.example.liuemotilog.model.Emotion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/**
 * Purpose: RecyclerView adapter that renders per-emotion counts on the summary screen.
 * Design rationale: Keeps mapping and row binding outside SummaryActivity for cleaner UI code.
 * Outstanding issues: None known.
 */
public class SummaryA extends RecyclerView.Adapter<SummaryA.VH> {

    private final List<Emotion> emotions = new ArrayList<>();
    private Map<Emotion, Integer> counts;

    public void setData(Map<Emotion, Integer> counts) {
        this.counts = counts;
        emotions.clear();
        if (counts != null) {
            emotions.addAll(counts.keySet());
            // Optional: stable order for display
            Collections.sort(emotions, Comparator.comparing(Enum::name));
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.row_summary_item, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Emotion emotion = emotions.get(position);
        holder.tvSummaryType.setText(emotion.getDisplayText());

        int c = 0;
        if (counts != null && counts.get(emotion) != null) {
            c = counts.get(emotion);
        }
        holder.tvSummaryCount.setText(String.valueOf(c));
    }

    @Override
    public int getItemCount() {
        return emotions.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        final TextView tvSummaryType;
        final TextView tvSummaryCount;

        VH(@NonNull View itemView) {
            super(itemView);
            tvSummaryType = itemView.findViewById(R.id.tvSummaryType);
            tvSummaryCount = itemView.findViewById(R.id.tvSummaryCount);
        }
    }
}


