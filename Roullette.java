import java.util.Scanner;
import java.io.File;
import java.util.Random;

class Segment {
    protected int number;
    protected String color;

    public Segment(int number, String color) {
        this.number = number;
        this.color = color;
    }

    @Override
    public String toString() {
        return number + ", " + color;
    }
}

public class Roullette {
    protected Segment[] segments;
    private Scanner scanner = new Scanner(System.in);

    public Roullette() {
        segments = new Segment[37];

        try {
            Scanner sc = new Scanner(new File("segments.txt"));

            int i = 0;
            while (sc.hasNextLine()) {

                // Read wheel segments attributes from txt
                String[] attributes = sc.nextLine().split(",");
                int number = Integer.parseInt(attributes[0].trim());
                String color = attributes[1].trim();

                // Create and add wheel segments
                segments[i] = new Segment(number, color);
                i++;
            }
            sc.close();

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }

    }

    // START GAME
    public void play(Player player) {
        Random random = new Random();

        while (true) {

            // Menu of bet options
            System.out.println("========================================");
            System.out.println("          Welcome to Roulette!          ");
            System.out.println("========================================");

            System.out.println("----------------------------");
            System.out.println("|Bet              | Payout |");
            System.out.println("----------------------------");

            System.out.println("1. Single Number:   35/1");
            System.out.println("2. Two Numbers:     17/1");
            System.out.println("3. Three Numbers:   11/1");
            System.out.println("4. Twelve Numbers:  2/1");
            System.out.println("5. Red or Black:    1/1");
            System.out.println("6. Odd or Even:    1/1");
            System.out.println("7. Low or High:    1/1");
            System.out.println("8. Exit Game");
            System.out.println("========================================");

            // Prompt input
            System.out.print("Choose bet option: ");

            // Read input for type of bet
            int betOption = handleInputRange(1, 8);

            if (betOption == 8) {
                break;
            }

            // Check for insufficient funds
            if (player.getBalance() < 1) {
                System.out.println("Insufficient balance! You're kicked out!");
                break;
            }

            double balance = player.getBalance();
            int betAmount = -1;

            // Read input for bet amount
            while (betAmount < 1 || betAmount > balance) {
                System.out.print("Enter bet amount (Whole bills only!): ");
                betAmount = handleInputRange(1, (int) balance);
            }

            int userInput = -1; // User choice after picking type of bet
            Segment result; // Where the ball lands

            // Case for each type of bet
            switch (betOption) {
                // Single number 35/1
                case 1:

                    // User inputs a number to bet on
                    System.out.print("Choose a number 0-36: ");
                    userInput = handleInputRange(0, 36);

                    result = segments[random.nextInt(37)];
                    System.out.println("\nBall landed on: " + result.toString());

                    // Pay 35 * the bet amount if the ball lands on the picked segment
                    if (result.number == userInput) {
                        System.out.println("YOU WIN!!!");
                        player.addBalance(betAmount * 35.0);
                    } else {
                        System.out.println("YOU LOST!!!");
                        player.addBalance(betAmount * -1.0);
                    }
                    break;
                // Two numbers 17/1
                case 2:

                    // User picks two adjacent numbers by picking the first number in the sequence
                    System.out.println("2 Adjacent numbers.");
                    System.out.print("Choose the first number (1-35): ");
                    userInput = handleInputRange(1, 35);

                    result = segments[random.nextInt(37)];
                    System.out.println("\nBall landed on: " + result.toString());

                    // Pay 17 * bet amount if ball lands on one of the two segments
                    if (result.number == userInput || result.number == userInput + 1) {
                        System.out.println("YOU WIN!!!");
                        player.addBalance(betAmount * 17.0);
                    } else {
                        System.out.println("YOU LOST!!!");
                        player.addBalance(betAmount * -1.0);
                    }

                    break;
                // Three numbers 11/1
                case 3:

                    // User picks 3 adjacent numbers by picking the first number in sequence
                    System.out.println("3 Adjacent numbers.");
                    System.out.print("choose the first number (1-34): ");
                    userInput = handleInputRange(1, 34);

                    result = segments[random.nextInt(37)];
                    System.out.println("\nBall landed on: " + result.toString());

                    // Pay out 11 * bet amount if ball lands on one of the three segments
                    if (result.number == userInput || result.number == userInput + 1
                            || result.number == userInput + 2) {
                        System.out.println("YOU WIN!!!");
                        player.addBalance(betAmount * 11.0);
                    } else {
                        System.out.println("YOU LOST!!!");
                        player.addBalance(betAmount * -1.0);
                    }

                    break;
                // Twelve numbers 2/1
                case 4:

                    // User picks a sequence of 12 numbers
                    System.out.println("12 Consecutive numbers:");
                    System.out.println("1. 1-12");
                    System.out.println("2. 13-24");
                    System.out.println("3. 25-36");
                    System.out.print("Choice: ");
                    userInput = handleInputRange(1, 3);

                    result = segments[random.nextInt(37)];
                    System.out.println("\nBall landed on: " + result.toString());

                    switch (userInput) {
                        // User bet on 1-12 2/1
                        case 1:
                            if (result.number >= 1 && result.number <= 12) {
                                System.out.println("YOU WIN!!!");
                                player.addBalance(betAmount * 2.0);
                            } else {
                                System.out.println("YOU LOST!!!");
                                player.addBalance(betAmount * -1.0);
                            }
                            break;
                        // User bet on 13-24
                        case 2:
                            if (result.number >= 13 && result.number <= 24) {
                                System.out.println("YOU WIN!!!");
                                player.addBalance(betAmount * 2.0);
                            } else {
                                System.out.println("YOU LOST!!!");
                                player.addBalance(betAmount * -1.0);
                            }
                            break;
                        // User bet on 25-36
                        case 3:
                            if (result.number >= 25 && result.number <= 36) {
                                System.out.println("YOU WIN!!!");
                                player.addBalance(betAmount * 2.0);
                            } else {
                                System.out.println("YOU LOST!!!");
                                player.addBalance(betAmount * -1.0);
                            }
                            break;

                    }

                    break;
                // Red or Black 1/1
                case 5:
                    // User picks between red or black
                    System.out.println("Choose red or black:");
                    System.out.println("1. Red");
                    System.out.println("2. Black");
                    System.out.print("Choice: ");
                    userInput = handleInputRange(1, 2);

                    result = segments[random.nextInt(37)];
                    System.out.println("\nBall landed on: " + result.toString());

                    if (userInput == 1 && result.color.equals("RED")) { // Bet on red and won
                        System.out.println("YOU WIN!!!");
                        player.addBalance(betAmount);
                    } else if (userInput == 2 && result.color.equals("BLACK")) { // Bet on black and won
                        System.out.println("YOU WIN!!!");
                        player.addBalance(betAmount);
                    } else { // Neither win condition is met
                        System.out.println("YOU LOST!!!");
                        player.addBalance(betAmount * -1.0);

                    }

                    break;
                // Odd or Even 1/1
                case 6:
                    // User picks odd or even
                    System.out.println("Choose odd or even:");
                    System.out.println("1. Odd");
                    System.out.println("2. Even");
                    System.out.print("Choice: ");
                    userInput = handleInputRange(1, 2);

                    result = segments[random.nextInt(37)];
                    System.out.println("\nBall landed on: " + result.toString());

                    if (result.number == 0) { // Ball landed on 0
                        System.out.println("YOU LOST!!!");
                        player.addBalance(betAmount * -1.0);
                    } else if (userInput == 1 && result.number % 2 != 0) { // Bet on odd and ball landed on odd
                        System.out.println("YOU WIN!!!");
                        player.addBalance(betAmount);
                    } else if (userInput == 2 && result.number % 2 == 0) { // Bet on even and ball landed on even
                        System.out.println("YOU WIN!!!");
                        player.addBalance(betAmount);
                    } else { // Neither win condition met
                        System.out.println("YOU LOST!!!");
                        player.addBalance(betAmount * -1.0);
                    }
                    break;

                // Low or High 1/1
                case 7:
                    System.out.println("Choose low or high:");
                    System.out.println("1. Low  (1-18)");
                    System.out.println("2. High (19-36)");
                    System.out.print("Choice: ");
                    userInput = handleInputRange(1, 2);

                    result = segments[random.nextInt(37)];
                    System.out.println("\nBall landed on: " + result.toString());

                    // Bet on low and ball landed on 1-18
                    if (userInput == 1 && result.number >= 1 && result.number <= 18) {
                        System.out.println("YOU WIN!!!");
                        player.addBalance(betAmount);

                        // Bet on high and ball landed on 19-36
                    } else if (userInput == 2 && result.number >= 19 && result.number <= 36) {
                        System.out.println("YOU WIN!!!");
                        player.addBalance(betAmount);
                    } else {
                        System.out.println("YOU LOST!!!");
                        player.addBalance(betAmount * -1.0);
                    }
                    break;

                default:
                    break;
            }

            System.out.println("\nCurrent Balance: " + player.getBalance());
            System.out.println();
        }

    }

    // Handles user input for options with an expected range
    public int handleInputRange(int left, int right) {
        int result = -1;

        while (result < left || result > right) {
            try {
                result = scanner.nextInt();

                if (result < left || result > right) {
                    System.out.println("Expected input: integer " + left + "-" + right);
                    System.out.print("Try new input: ");
                }
            } catch (Exception e) {
                System.out.println("\nError: " + e);
                System.out.println("Expected input: integer " + left + "-" + right);
                scanner.nextLine();
                System.out.print("Try new input: ");
            }
        }

        return result;
    }

}