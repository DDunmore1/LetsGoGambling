

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Random;
import java.util.Scanner;


public class Slots {
    private double betSize; //in dollars
    

    public Slots(){
        this.betSize = 5.0;
    }
    public void play(Player player){
        Scanner input = new Scanner(System.in);
        System.out.println("\n\n\n\nWelcome To Slots!");
        rMenu();
        System.out.print("Input the number of what you want to do: ");
        String in = input.next();

        while(!in.equals("3")){
            switch(in){
                case "1" -> {
                    spin();
                }
                case "2" -> {
                    System.out.println("\n\n\nNew bet size must be between $2 and $20");
                    System.out.print("Input new bet size: ");
                    try {
                        double bet = input.nextDouble();
                        if(bet < 2 || bet > 20){
                            throw new Exception();
                        }
                        this.betSize = bet;
                    } catch (Exception e) {
                        System.out.println("Invalid bet size: bet size not changed");
                    }

                }
                case "3" -> {}

                default -> {
                    System.out.println("Invalid input given Exiting slots..."); 
                    in = "3"; 
                }

            }
            if(in.equals("3")){
                break;
            }
            rMenu();
            System.out.print("\nInput what you want to do next: ");
            input.nextLine();
            in = input.next();

        }

    }

    public void rMenu(){
        System.out.println("[]".repeat(30));
        System.out.println("1: SPIN");
        System.out.println("2: Set Bet Size");
        System.out.println("3: Quit (Not Recommended)");
        System.out.println("Current bet size: $" + this.betSize);
        System.out.println("[]".repeat(30));
    }

    public void spin(){
        String[] possibilities = {"Win", "nah", "nah", "nah", "nah"};
        String[] finals = new String[3];
        Random rand = new Random();
        int count = 0;
        for (int i = 0; i < finals.length; i++) {
            finals[i] = possibilities[rand.nextInt(0, possibilities.length)]; 
            if(finals[i].equals("Win")) count++;
        }


        try {
            System.out.println("Spinning...");
            Thread.sleep(1000);
            System.out.print("[" + finals[0] + "]");
            Thread.sleep(1000);
            System.out.print("[" + finals[1] + "]");
            Thread.sleep(1000);
            System.out.print("[" + finals[2] + "]");
            
            switch(count){
                case 0 -> {
                    System.out.println(" Ohh better luck next time...");
                }
                case 1 -> {
                    BigDecimal bd = BigDecimal.valueOf(betSize / 3);
                    bd = bd.setScale(2, RoundingMode.HALF_UP);
                    System.out.println(" Not too shabby: you win $" + bd);
                }
                case 2 -> {
                    BigDecimal bd = BigDecimal.valueOf(betSize * 2);
                    bd = bd.setScale(2, RoundingMode.HALF_UP);
                    System.out.println(" Not too shabby: you win $" + bd);
                }
                case 3 -> {
                    BigDecimal bd = BigDecimal.valueOf(betSize * 10);
                    bd = bd.setScale(2, RoundingMode.HALF_UP);
                    System.out.println(" Not too shabby: you win $" + bd);
                }


            }
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

        }
    }
}
