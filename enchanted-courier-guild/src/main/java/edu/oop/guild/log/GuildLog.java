package edu.oop.guild.log;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class GuildLog {

    private static final GuildLog INSTANCE = new GuildLog();

    private final List<String> entries = new ArrayList<>();

    private GuildLog() {
    }

    public static GuildLog getInstance() { return INSTANCE; }

    public synchronized void record(String entry) { entries.add(Objects.requireNonNull(entry, "entry")); }

    public synchronized List<String> entries() { return List.copyOf(entries); }

    public synchronized int size() { return entries.size(); }

    public synchronized void clear() { entries.clear(); }
}