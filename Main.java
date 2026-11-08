import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.out.println("Welcome!!");
        //add initialisation stuff here
        Player player = new Player();
        player.setBalance(1000);
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Name: ");
        String name = input.next();
        player.setName(name);
        System.out.print("Enter age: ");
        try{
            int age = input.nextInt();
            if(age < 18){
                System.out.println("You are too young, I will see you in " + (18 - age) + " years.");
                input.close();
                return;
            }

        } catch(Exception e){
            System.out.println("Invalid input: Cannot validate age exiting...");
            input.close();
            return;
        }
        


        menu();
        System.out.print("Type the number of what you want to Do: ");
        input.nextLine();
        String in = input.next();

        while(!in.equals("6")){
            switch(in){
                case "1" -> infoPage();
                case "2" -> {
                    Blackjack bj = new Blackjack();
                    bj.play(player);
                }
                case "3" -> {}
                case "4" -> {
                    Slots slots = new Slots();
                    slots.play(player);
                }
                case "5" -> {
                    Derby derb = new Derby();
                    derb.play(player);
                }

                default -> {
                    System.out.println("Invalid input given: System Exiting"); 
                    in = "6"; 
                }

            }
            if(in.equals("6")){
                break;
            }
            menu();
            System.out.print("\nInput what you want to do next: ");
            input.nextLine();
            in = input.next();

        }
        System.out.println("");
        input.close();
    }


    public static void menu(){
        System.out.println("=".repeat(50));
        System.out.println("1: Info Page");
        System.out.println("2: Black Jack");
        System.out.println("3: Roulette");
        System.out.println("4: Slots");
        System.out.println("5: Derby Bets");
        System.out.println("6: Exit");
        System.out.println("=".repeat(50));
    }

    public static void infoPage(){
        System.out.println("\n\n\nHere we gamble: ");
        System.out.println("*No real money is involved");
        System.out.println("*Gambling addiction is a real problem; use program with caution");
        System.out.println("*For Gambling addiction issues call: 1-800-MY-RESET (1-800-697-3738) or 1-800-522-4700");

    }
}