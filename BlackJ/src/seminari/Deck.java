package seminari;

import java.util.ArrayList;
import java.util.Collections;

public class Deck {
	private ArrayList<Card1> cards;

    public Deck() {
        cards = new ArrayList<Card1>();
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        String[] names = {"Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King"};

        for (String suit : suits) {
            for (int i = 0; i < names.length; i++) {
                Card1 card = new Card1(i+1, names[i] + " of " + suit);
                cards.add(card);
            }
        }

    }
    public void shuffle() {
        Collections.shuffle(cards);
    }

    public Card1 dealCard() {
        return cards.remove(0);
    }
  }

