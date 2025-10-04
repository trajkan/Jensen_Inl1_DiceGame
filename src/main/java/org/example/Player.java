package org.example;

public class Player {
    private String firstName;
    private String lastName;
    private int score;

    public Player(){
        this("", "");
    }
    public Player(String firstName, String lastName){
        this.firstName = firstName;
        this.lastName = lastName;
        this.score = 0;
    }

    public String getFullName(){
        return firstName + " " + lastName;
    }

    public int getScore(){
        return score;
    }

    public void addToScore(int score){
        this.score += score;
    }

    public void setFirstName(String firstName){
        String input = firstName == null ? "" : firstName.trim();
        if (input.isEmpty()) {
            throw new IllegalArgumentException("First name cannot be empty!");
        }
        this.firstName = firstName;
    }
    public void setLastName(String lastName){
        String input = lastName == null ? "" : lastName.trim();
        if (input.isEmpty())
            throw new IllegalArgumentException("Last name cannot be empty!");
        this.lastName = lastName;
    }

}
