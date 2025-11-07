package seminari;

import java.util.ArrayList;

public class Hands {
	private ArrayList<Card1> cards;

    public Hands() {
        cards = new ArrayList<>();
    }

    public void addCard(Card1 card) {
        cards.add(card);
    }

    public int getHandValue() {
        int value = 0;
        int aces = 0;
        for (Card1 card : cards) {
            if (card.getValue() == 1) {
                aces++;
            } else if (card.getValue() > 10) {
                value += 10;
            } else {
                value += card.getValue();
            }
        }
        for (int i = 0; i < aces; i++) {
            if (value + 11 > 21) {
                value += 1;
            } else {
                value += 11;
            }
        }
        return value;
    }

    public void displayHand() {
        for (Card1 card : cards) {
            System.out.println(card.getName());
        }
        System.out.println("Total Value: " + getHandValue());
    }

    public void displayPartialHand() {
        System.out.println(cards.get(0).getName());
        System.out.println("Card Hidden");
    }


}
