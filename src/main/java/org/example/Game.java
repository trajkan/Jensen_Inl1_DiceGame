package org.example;

import java.util.Scanner;

public class Game {

    public void run(Scanner in){
        Player p1 = readPlayer(in, "Player 1");
        Player p2 = readPlayer(in, "Player 2");

        Dice dice = new Dice();
        rollTwo(p1, dice);
        rollTwo(p2, dice);

        int score_p1 = p1.getScore();
        int score_p2 = p2.getScore();

        System.out.println(p1.getFullName() + " scored " + score_p1);
        System.out.println(p2.getFullName() + " scored " + score_p2);

        if (score_p1 > score_p2)
            System.out.println(p1.getFullName() + " won with score " + p1.getScore());
        else if (score_p2 > score_p1)
            System.out.println(p2.getFullName() + " won with score " + p2.getScore());
        else
            System.out.println("It't a tie at " + score_p1);
    }

    private Player readPlayer(Scanner in, String label){
        Player p = new Player();

        while(true){
            System.out.println(label + ", first name: ");
            try{
                p.setFirstName(in.nextLine());
                break;
            } catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }
        while(true){
            System.out.println(label + ", last name: ");
            try{
                p.setLastName(in.nextLine());
                break;
            } catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }
        return p;
    }

    private void rollTwo(Player player, Dice dice){
        player.addToScore(dice.roll() + dice.roll());
    }
}
