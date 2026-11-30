package com.sebastianperez;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;



public class StatsTests {


    //tests to see if the adding of total time is accurate
    @Test 
    void testingTotalTime() {
        PracticeSession first = new PracticeSession();
        first.addEntry(new SessionEntry(new Exercise("Paradiddle"), 20, 90));
        PracticeSession second = new PracticeSession();
        second.addEntry(new SessionEntry(new Exercise("Double stroke roll"), 15, 80));


        ArrayList<PracticeSession> sessions = new ArrayList<PracticeSession>();
        sessions.add(first);
        sessions.add(second);

        assertEquals(35, Stats.totalTime(sessions));
    }



    //tests to see if when two of the same exercise with different casses are logged, the higher tempo is still adequately chosen for the exercise
    @Test 
    void testingCase() {
        PracticeSession first = new PracticeSession();
        first.addEntry(new SessionEntry(new Exercise("Paradiddle"), 20, 90));
        PracticeSession second = new PracticeSession();
        second.addEntry(new SessionEntry(new Exercise("paraDiddle"), 20, 200));


        ArrayList<PracticeSession> sessions = new ArrayList<PracticeSession>();
        sessions.add(first);
        sessions.add(second);

        assertEquals(200, Stats.bestTempo(sessions, "Paradiddle"));
    }


    //tests to see if a negative tempo entry will correctly throw
    @Test 
    void testingNegativeTempo() {
        PracticeSession first = new PracticeSession();
        Exercise exercise = new Exercise("Paradiddle");

        assertThrows(IllegalArgumentException.class, () -> first.addEntry(new SessionEntry(exercise, 10, -5)));
        assertEquals(0, first.getEntries().size());
    }
    
}
