import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Blackjack{
    private Deck deck;
    private List<Card> playerHand;
    private List<Card> dealerHand;
    private Scanner scanner;
    double betSize = 0;


    public Blackjack(){
        deck = new Deck();
        scanner = new Scanner(System.in);
    }

    public void play(Player player){
        System.out.println("********* Welcome to Blackjack *********");

        if(player.getBalance() <= 0){
            System.out.println("\nYOURE BROKE GET OUT OF HERE!");
            return;
        }

        while(true) {
            System.out.println("\nYour Current Balance is: " + player.getBalance() + "\n");
            System.out.println("Enter Your Bet Amount: $");
            try {
                betSize = Double.parseDouble(scanner.nextLine());
                if (betSize <= 0) {
                    System.out.println("Bet Size Must Be Larger Than 0. \n");
                } else if (betSize > player.getBalance()) {
                    System.out.println("Amount Must Be Less Than You Own.\n");
                } else {
                    break;
                }
            } catch (java.lang.Exception e) {
                throw new RuntimeException(e);
            }
        }

            deck.shuffle();
            playerHand = new ArrayList<>();
            dealerHand = new ArrayList<>();

            playerHand.add(deck.draw());
            dealerHand.add(deck.draw());
            playerHand.add(deck.draw());
            dealerHand.add(deck.draw());

            int playerTotal = calculateHand(playerHand);
            if(playerTotal == 21){
                table(true);
                System.out.println("Winner!! Natural Blackjack!\n");
                double win = betSize * 1.5;
                player.addBalance(win);
                System.out.println("You WON: $" + win + "Your New Balance is: " + player.getBalance());
                return;
            }

            boolean playerBusted = false;
            while(true){
                if(playerTotal > 21){
                    table(true);
                    System.out.println("You Loose! You Busted!\n");
                    player.addBalance(-betSize);
                    System.out.println("Your new balance is: " + player.getBalance() + ". You lost " + betSize);
                    playerBusted = true;
                    break;
                }
                table(false);

                System.out.println("\nWould You Like To Hit (h) or Stand (s): ");
                String hitStand = scanner.nextLine().toLowerCase();

                if(hitStand.equals("h")){
                    playerHand.add(deck.draw());
                    playerTotal = calculateHand(playerHand);
                }else if(hitStand.equals("s")){
                    break;
                }else{
                    System.out.println("\nMust Enter h or s!");
                }


            }

            if(!playerBusted){
                System.out.println("\nDealers Turn!");
                table(true);
                while(calculateHand(dealerHand) < 17){
                    dealerHand.add(deck.draw());
                    table(true);
                }
            }
            int dealerTotal = calculateHand(dealerHand);
            if(!playerBusted) {
                System.out.println("\n" + "*".repeat(50));
            System.out.println(" $$ RESULTS $$\n");
                if (dealerTotal > 21) {
                    System.out.println("Dealer BUSTED You WIN: $" + betSize + " With hand size of " + playerTotal);
                    player.addBalance(betSize);
                } else if (playerTotal > dealerTotal) {
                    System.out.println("You WIN: $" + betSize + " With hand size of " + playerTotal);
                    player.addBalance(betSize);
                } else if (playerTotal < dealerTotal) {
                    System.out.println("Dealer wins with hand size of " + dealerTotal);
                    player.addBalance(-betSize);
                    System.out.println("Your new balance is: " + player.getBalance() + ". You lost " + betSize);
                } else {
                    System.out.println("PUSH both have hand size " + playerTotal);
                }
            }
            System.out.println("*".repeat(50));


    }


    private int calculateHand(List<Card> hand) {
        int total = 0;
        int aceCount = 0;

        for (Card card : hand) {
            int val = card.getId(); // Assumes 1 for Ace, 10 for J/Q/K
            if (val == 1) {
                aceCount++;
                total += 11;
            } else if (val >= 10) {
                total += 10;
            } else {
                total += val;
            }
        }

        while (total > 21 && aceCount > 0) {
            total -= 10;
            aceCount--;
        }

        return total;
    }

    private void table(boolean showDown) {
        System.out.println("\n" + "*".repeat(50));
        if (showDown) {
            System.out.println("Dealer's Hand: " + dealerHand + " Total: " + calculateHand(dealerHand));
        } else {
            System.out.println("Dealer's Hand: [" + dealerHand.get(0) + ", DOWN CARD]");
        }
        System.out.println("Your Hand: " + playerHand + " Total: " + calculateHand(playerHand));
        System.out.println("*".repeat(50));
    }


}