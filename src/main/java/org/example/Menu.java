package org.example;

import java.util.Scanner;

public class Menu {
    private final Scanner in = new Scanner(System.in);

    public void start(){
        while (true){
            clear();
            System.out.println("\n*** Dice Game ***");
            System.out.println("1) Play a round");
            System.out.println("2) Quit Game");
            System.out.println("Choose: ");

            String choice = in.nextLine().trim().toLowerCase();
            switch (choice){
                case "1":
                    clear();
                    new Game().run(in);
                    pause(in);
                    break;
                case "2":
                    clear();
                    System.out.println("Bye!");
                    return;
                default:
                    clear();
                    System.out.println("Invalid choice, please try again");
                    pause(in);
            }
        }
    }
    private static void clear() {
        System.out.print("\n".repeat(60));
    }
    private void pause(Scanner in) {
        System.out.println("\nPress Enter to continue...");
        in.nextLine();
    }
}
