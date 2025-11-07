package seminari;
//import java.util.ArrayList;
//import java.util.Collections;
import java.util.Scanner;

public class BlackJack {
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Deck deck = new Deck();
        deck.shuffle();

        System.out.println("Welcome to Blackjack!");

        Hands dealerHand = new Hands();
        Hands playerHand = new Hands();

        dealerHand.addCard(deck.dealCard());
        dealerHand.addCard(deck.dealCard());
        playerHand.addCard(deck.dealCard());
        playerHand.addCard(deck.dealCard());

        System.out.println("Dealer's Hand: ");
        dealerHand.displayPartialHand();
        System.out.println("\nYour Hand: ");
        playerHand.displayHand();

        while (true) {
            System.out.println("Do you want to hit or stand? (h/s): ");
            char choice = scanner.next().charAt(0);

            if (choice == 'h') {
                playerHand.addCard(deck.dealCard());
                System.out.println("Your Hand: ");
                playerHand.displayHand();
                if (playerHand.getHandValue() > 21) {
                    System.out.println("Bust! You lose.");
                    break;
                }
            } else {
                break;
            }
        }

        if (playerHand.getHandValue() <= 21) {
            System.out.println("\nDealer's turn: ");
            dealerHand.displayHand();
            while (dealerHand.getHandValue() < 17) {
                System.out.println("\nDealer hits: ");
                dealerHand.addCard(deck.dealCard());
                dealerHand.displayHand();
            }

            if (dealerHand.getHandValue() > 21) {
                System.out.println("\nDealer busts! You win.");
            } else if (dealerHand.getHandValue() == playerHand.getHandValue()) {
                System.out.println("\nPush!");
            } else if (dealerHand.getHandValue() > playerHand.getHandValue()) {
                System.out.println("\nDealer wins!");
            } else {
                System.out.println("\nYou win!");
            }
        }

        scanner.close();
    }
}


