package com.sebastianperez;

import java.util.ArrayList;
public class Stats {

    // adds up the time of every session
    public static int totalTime(ArrayList<PracticeSession> sessions) {
        int total = 0;
        for (int i = 0; i < sessions.size(); i++) {
            PracticeSession session = sessions.get(i);
            total = total + session.getTime();
        }
        return total;
    }
    
    
    // returns each exercise name once, in lowercase, in the order respective order
    public static ArrayList<String> getNames(ArrayList<PracticeSession> sessions) {
        ArrayList<String> names = new ArrayList<String>();
        for (int i = 0; i < sessions.size(); i++) {
            ArrayList<SessionEntry> entries = sessions.get(i).getEntries();
            for (int b = 0; b< entries.size(); b++) {
                String name = entries.get(b).getExercise().getName().toLowerCase();
                if (!names.contains(name)) {
                    names.add(name);
                }
            }

        }
        return names;
    }


    //returns the best tempo for an exercise out of all sessions
    public static int bestTempo(ArrayList<PracticeSession> sessions, String exerciseName) {
        int best = 0;
        for (int i = 0; i < sessions.size(); i++) {
            ArrayList<SessionEntry> entries = sessions.get(i).getEntries();
            for (int b = 0; b < entries.size(); b++) {
                SessionEntry entry = entries.get(b);
                String name = entry.getExercise().getName();
                if (name.equalsIgnoreCase(exerciseName) && entry.getTempo() > best) {
                    best = entry.getTempo();
                }
            }
        }
        return best;
    }


}
