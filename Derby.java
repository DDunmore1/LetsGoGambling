import java.util.Scanner;

public class Derby {
    private double betSize; //in dollars
    private String betName;
    private String[] horses;
    

    public Derby(){
        this.betSize = 5.0;
    }
    public void play(Player player){
        horses[0] = "Bob";
        horses[1] = "Steve";
        horses[2] = "Jared";
        Scanner input = new Scanner(System.in);
        System.out.println("\n\n\n\nWelcome To Derby Horse Racing!");
        rMenu();
        System.out.print("Input the number of what you want to do: ");
        String in = input.next();

        while(!in.equals("3")){
            switch(in){
                case "1" -> {
                    race();
                }
                case "2" -> {
                    System.out.println("\n\n\nWhat horse do you want to bet on?");
                    System.out.println("1: Bob, 2: Steve, 3: Jared");
                    System.out.print("Input number of horse (1-3): ");
                    try {
                        int num = input.nextInt();
                        if(num < 1 || num > 3){
                            throw new ArrayIndexOutOfBoundsException();
                        }
                        System.out.print("How much do you want to bet on " + horses[num] + ": ");
                        double bet = input.nextDouble();

                        this.betName = horses[num];
                    } catch (ArrayIndexOutOfBoundsException err) {
                        System.out.println("Invalid horse number: bet not placed");
                    } catch (Exception e){

                    }

                }
                case "3" -> {}

                default -> {
                    System.out.println("Invalid input given Exiting Derby..."); 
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
        System.out.println(">".repeat(50));
        System.out.println("1: Racing Time!");
        System.out.println("2: Place Bets");
        System.out.println("3: Quit (Not Recommended)");
        System.out.println("Here are the Racing Horses:");
        System.out.println("1: " + horses[0] + ", 2: " + horses[1] + ", 3: " + horses[2]);
        System.out.println("Current Bet: $" + betSize + " on " + betName);
        System.out.println(">".repeat(50));
    }

    public void race(){
        
    }
}
