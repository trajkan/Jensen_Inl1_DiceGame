package org.example;

import java.util.Random;

public class Dice {
    Random random = new Random();// behöver bara skapas en gång

    public int roll(){
        return random.nextInt(1, 7);//
    }
}
