package com.example.liuemotilog.model;

import java.util.Calendar;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Purpose: Computes daily summary counts per Emotion for the current day.
 * Design rationale: Keeps business logic out of Activities (separation of concerns).
 * Outstanding issues: Today-only filtering; extendable to arbitrary ranges.
 */
public class SummaryS {

    public Map<Emotion, Integer> countForToday(List<Log_Entry> allEntries) {
        long[] range = todayRangeMillis();
        long start = range[0];
        long end = range[1];

        Map<Emotion, Integer> counts = new EnumMap<>(Emotion.class);

        for (Log_Entry e : allEntries) {
            long t = e.getTimestampMillis();
            if (t >= start && t < end) {
                Emotion emotion = e.getEmotion();
                Integer cur = counts.get(emotion);
                counts.put(emotion, (cur == null) ? 1 : (cur + 1));
            }
        }

        return counts;
    }

    private long[] todayRangeMillis() {
        Calendar cal = Calendar.getInstance();

        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        long start = cal.getTimeInMillis();

        cal.add(Calendar.DAY_OF_MONTH, 1);
        long end = cal.getTimeInMillis();

        return new long[]{start, end};
    }
}
