package com.sebastianperez;

import java.util.Scanner;
import java.util.ArrayList;

public class App {

    private static Scanner scanner = new Scanner(System.in);
    private static ArrayList<PracticeSession> history = new ArrayList<PracticeSession>();

    public static void main( String[] args) {

        boolean active = true;
        while (active) {
            System.out.println();
            System.out.println("1. Start Session");
            System.out.println("2. Check Stats");
            System.out.println("3. View Previous Sessions");
            System.out.println("4. Exit");
            int choice = readInt("Choose: ", 1, 4);

            if (choice == 1) {
                startSession();
            } else if (choice == 2) {
                showStats();
            } else if (choice == 3) {
                showHistory();
            } else {
                active = false;
            }
        }
        System.out.println("Goodbye!");
        scanner.close();
    }


    //starts a practice session
    public static void startSession() {
        PracticeSession session = new PracticeSession();
        System.out.println();
        System.out.println("Session started.");

        boolean active = true;
        while (active) {
            System.out.println();
            System.out.println("1. Add Entry");
            System.out.println("2. Remove Entry");
            System.out.println("3. Finish Session");
            int choice = readInt("Choose: ", 1, 3);



            if (choice == 1) {
                String name = readText("Exercise name: ");
                int time = readInt("Minutes: ", 1, 600);
                int tempo = readInt("BPM: ", 20, 400);

                Exercise exercise = new Exercise(name);
                SessionEntry entry = new SessionEntry(exercise, time, tempo);
                session.addEntry(entry);
                System.out.println("Entry added.");

            } else if (choice == 2) {
                if (session.getEntries().size() == 0) {
                    System.out.println("No entries to remove.");

                } else {
                    printEntries(session);
                    int number = readInt("Entry number to remove: ",1, session.getEntries().size());
                    session.removeEntry(number - 1);
                    System.out.println("Entry removed.");
                }
            } else {
                active = false;
            }
        }

        //only keep sessions that have at least one entry and show stats of the session otherwise
        if (session.getEntries().size() == 0) {
            System.out.println("Deleted empyt session");
        } else {
            history.add(session);
            System.out.println("Session added (" + session.getTime() + " min.");

        }
    }


    //shows the total sessions, total minutes, and best tempo for each exercise, maain function for stat display
    private static void showStats() {
        if (history.size() == 0) {
            System.out.println();
            System.out.println("No sessions yet.");
            return;
        }


        System.out.println();
        System.out.println("Sessions: " + history.size());
        System.out.println("Total minutes: " + Stats.totalTime(history));
        System.out.println("Best tempo per exercise:");

        ArrayList<String> names = Stats.getNames(history);
        for (int i = 0; i < names.size(); i++) {
            String name = names.get(i);
            int best = Stats.bestTempo(history, name);
            System.out.println("  " + name + ": " + best + " BPM");
        }


    }


    //displays all saved sessions and each ones entries
    private static void showHistory() {
        if (history.size() == 0) {
            System.out.println();
            System.out.println("No sessions yet.");
            return;
        }

        for (int i = 0; i < history.size(); i++) {
            PracticeSession session = history.get(i);
            System.out.println();
            System.out.println("Session " + (i + 1) + " - " + session.getDate() + " (" + session.getTime() + " min)");
            printEntries(session);
        }
    }

    //prints the entries for a given session enumerated
    private static void printEntries(PracticeSession session) {
        ArrayList<SessionEntry> entries = session.getEntries();
        for (int i = 0; i < entries.size(); i++) {
            SessionEntry entry = entries.get(i);
            System.out.println(" " + (i + 1) + ". " + entry.getExercise().getName() + " - " + entry.getTime() + "min at " + entry.getTempo() + "BPM");
        }
    }




    //method for asking the user for a valid number input for the given prompt
    private static int readInt(String line, int min, int max) {
        while (true) {
            System.out.print(line);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException e) {

            }
            System.out.println("Please enter a number from " + min + "to " + max + ".");
        }
    }


    //method for asking the user for a valid string input for the given prompt
    private static String readText(String line) {
        while (true) {
            System.out.print(line);
            String text = scanner.nextLine().trim();
            if (text.length() > 0) {
                return text;
            }
            System.out.println("Please enter something.");
        }
    }




        

        


}
