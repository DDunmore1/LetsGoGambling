import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        System.out.println("Welcome!!");
        //add initialisation stuff here

        Scanner input = new Scanner(System.in);
        menu();
        System.out.print("Type the number of what you want to Do: ");
        String in = input.next();

        while(!in.equals("7")){
            switch(in){
                case "1" -> infoPage();
                case "2" -> {}

                default -> {
                    System.out.println("Invalid input given System Exiting"); 
                    in = "7"; 
                }

            }
            if(in.equals("7")){
                break;
            }
            System.out.print("\nInput what you want to do next: ");
            in = input.next();

        }
        System.out.println("Bye!");
        input.close();
    }


    public static void menu(){
        System.out.println("=".repeat(50));
        System.out.println("1: Info Page");
        System.out.println("2: Black Jack");
        System.out.println("3: Roulette");
        System.out.println("4: Slots");
        System.out.println("5: Derby Bets");
        System.out.println("6: Craps");
        System.out.println("7: Exit");
        System.out.println("=".repeat(50));
    }

    public static void infoPage(){
        System.out.println("Here we gamble: ");
        System.out.println("*No real money is involved");
    }
}