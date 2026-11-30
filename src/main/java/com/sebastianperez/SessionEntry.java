package com.sebastianperez;

public class SessionEntry {
    private Exercise exercise;
    private int time;
    private int tempo;


    //constructor
    public SessionEntry(Exercise exercise, int time, int tempo) {
        if (time <= 0 || tempo <= 0) {
            throw new IllegalArgumentException("Minutes and tempo must be positve.");
        }
        this.exercise = exercise;
        this.time = time;
        this.tempo = tempo;
    }

    //getters and setters
    public Exercise getExercise() {
        return exercise;
    }

    public void setExercise(Exercise exercise) {
        this.exercise = exercise;
    }

    public int getTime() {
        return time;
    }

    public void setTime(int time) {
        this.time = time;
    }

    public int getTempo() {
        return tempo;
    }

    public void setTempo(int tempo) {
        this.tempo = tempo;
    }


}
