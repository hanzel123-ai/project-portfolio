package com.example.liuemotilog.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Purpose: In-memory repository for Log_Entry records (session persistence only).
 * Design rationale: Singleton so all Activities share the same list without a database.
 * Outstanding issues: No persistence across app restarts by design.
 */
public class LogRepo {

    private static LogRepo instance;
    private final List<Log_Entry> entries = new ArrayList<>();

    private LogRepo() { }

    public static synchronized LogRepo getInstance() {
        if (instance == null) {
            instance = new LogRepo();
        }
        return instance;
    }

    public synchronized void addEntry(Emotion emotion) {
        entries.add(new Log_Entry(emotion, System.currentTimeMillis()));
    }

    public synchronized List<Log_Entry> getAll() {
        return Collections.unmodifiableList(new ArrayList<>(entries));
    }

    public synchronized int size() {
        return entries.size();
    }

    // Optional helper for debugging/testing (not required)
    public synchronized void clear() {
        entries.clear();
    }
}
