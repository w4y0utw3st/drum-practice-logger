package com.sebastianperez;

import java.util.Scanner;
import java.util.ArrayList;

public class App {

    private static Scanner scanner = new Scanner(System.in);
    private ArrayList<PracticeSession> history = new ArrayList<PracticeSession>();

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



            if ()
        }
    }


    //add methods for showing stats and getting history









    private static int readInt(String line, int min, int max) {
        while (true) {
            System.out.println(line);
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




        

        


}
