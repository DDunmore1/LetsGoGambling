import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.Scanner;

public class Derby {
    private double betSize; //in dollars
    private String betName;
    private String[] horses;
    private int trackLength;
    

    public Derby(){
        this.betSize = 0.0;
        this.horses = new String[3];
        horses[0] = "Bob";
        horses[1] = "Steve";
        horses[2] = "Jared";
    }
    public void play(Player player){
        
        Scanner input = new Scanner(System.in);
        System.out.println("\n\n\n");
        System.out.println(">".repeat(50));
        System.out.println("\nWelcome To Derby Horse Racing!\n");
        System.out.println(">".repeat(50));
        System.out.println("What horse do you want to bet on?");
        System.out.println("1: Bob, 2: Steve, 3: Jared");
        System.out.print("Input number of horse (1-3): ");
        try {
            int num = input.nextInt();
            if(num < 1 || num > 3){
                throw new ArrayIndexOutOfBoundsException();
            }
            num--; //for 0 based indexing
            System.out.println("Current balance: " + player.getBalance());
            System.out.print("How much do you want to bet on " + horses[num] + ": ");
            double bet = input.nextDouble();
            if(bet > player.getBalance()){
                System.out.println("You don't have enough money for this: exiting Derby");
                return;
            }
            this.betSize = bet;
            player.addBalance(-betSize);

            this.betName = horses[num];
        } catch (ArrayIndexOutOfBoundsException err) {
            System.out.println("Invalid horse number: bet not placed");
            return;
        } catch (Exception e){
            System.out.println("Invalid input given: bet not placed");
            return;
        }
        player.addBalance(race());
        
    }


    public double race() {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        Random rand = new Random();
        trackLength = 50;
        int[] dist = {0, 0, 0};
        String winner = "";
        while(dist[0] < trackLength && dist[1] < trackLength && dist[2] < trackLength){
            dist[0] += rand.nextInt(8);
            if(dist[0] >= trackLength){ dist[0] = trackLength; winner = horses[0];}
            dist[1] += rand.nextInt(8);
            if(dist[1] >= trackLength) {dist[1] = trackLength; winner = horses[1];}
            dist[2] += rand.nextInt(8);
            if(dist[2] >= trackLength) {dist[2] = trackLength; winner = horses[2];}
            System.out.print("Bob  ");
            printTrack(dist[0]);
            System.out.print("Steve");
            printTrack(dist[1]);
            System.out.print("Jared");
            printTrack(dist[2]);
            try{

                Thread.sleep(500);
            } catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
            if(dist[0] < trackLength && dist[1] < trackLength && dist[2] < trackLength) System.out.print("\033[3A");

        }
        System.out.print("\033[3B");
        System.out.println("Wow " + winner + " is the Winner!");
        if(winner.equals(betName)){
            System.out.println("YOU WIN");
            return betSize * 2;
        }
        return 0;
    }

    public void printTrack(int dist){
        String s = "";
        for(int i = 0; i <= trackLength; i++){
            if(dist == i){
                s += ">>'>";
            }
            else{
                s += "_";
            }
        }
        s += ":FINISH";
        System.out.println(s);
    }
}
