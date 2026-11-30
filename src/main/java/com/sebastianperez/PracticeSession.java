package com.sebastianperez;

import java.util.ArrayList;
import java.time.LocalDate;

public class PracticeSession {
    private ArrayList<SessionEntry> entries;
    private String date;
    


    //constructor
    public PracticeSession() {
        entries = new ArrayList<SessionEntry>();
        date = LocalDate.now().toString();

    }

    //adds an exercise
    public void addEntry(SessionEntry entry) {
        entries.add(entry);
    }

    //removes an exercise based on index
    public boolean removeEntry(int index) {
        if (index < 0 || index >= entries.size()) {
            return false;
        }
        entries.remove(index);
        return true;
    }

    //returns amount of exercises in array currently
    public int getSize() {
        return entries.size();
    }

    public int getTime() {
        int total = 0;
        for (int i = 0; i < entries.size(); i++) {
            SessionEntry entry = entries.get(i);
            total = total + entry.getTime();
        }
        return total;
    }

    //gets date
    public String getDate() {
        return date;
    }

    //sets date
    public void setDate(String date) {
        this.date = date;
    }

    //gets entries
    public ArrayList<SessionEntry> getEntries() {
        return entries;
    }


}
