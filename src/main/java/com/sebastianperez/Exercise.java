package com.sebastianperez;

public class Exercise {
    private String name;

    


    //constructor
    public Exercise(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Exercise name cannot be blank.");
        }
        this.name = name.trim();
        
    }

    //getter and setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


}
