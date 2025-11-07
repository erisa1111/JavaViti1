package seminari;
import java.util.*;

public class Deck_ {
	// the array of cards in the deck
	private card[] myCards;
	// the number of cards currently  in the deck
	private int numCards;
	
	public Deck_() {
		 //call the other constructor without a parameter, by default, without shuffling
		this(1,false);
	}
	
	public Deck_(int numDecks, boolean shuffle) {
		this.numCards = numDecks *52;
		this.myCards =new card[this.numCards];
		
		//initial card index
		int c = 0;
		
		// for each deck
		for(int d=0; d<numDecks; d++) {
			
			//for each suit
			for (int s=0; s<4; s++) {
				
				//for each number
				for (int n=1; n<=13; n++) {
					
					//add new card to my deck
					this.myCards[c]=new card(Suit.values()[s],n);
					c++;
				}
			}
		}
		if (shuffle) {
			this.shuffle();
		}
	}
		
	public void shuffle() {
		Random rng = new Random();
		card temp;
		int j;
		for(int i=0; i<this.numCards; i++) {
			j =rng.nextInt(this.numCards);
				
			// do swap
			temp = this.myCards[i];
			this.myCards[i]=this.myCards[j];
			this.myCards[j]= temp;
		/* Random rng = new Random();
	        card[] shuffledDeck = new card[this.numCards];
	        System.arraycopy(this.myCards, 0, shuffledDeck, 0, this.numCards);

	        for (int i = 0; i < this.numCards; i++) {
	            int j = rng.nextInt(this.numCards);

	            // do swap
	            card temp = shuffledDeck[i];
	            shuffledDeck[i] = shuffledDeck[j];
	            shuffledDeck[j] = temp;*/
			
		}
	}
    
	public card dealNextCard() {
		card top = this.myCards[0];
		// shift all subsequent cards  to the left by one  index
		for(int c=1; c<this.numCards; c++ ) {
			this.myCards[c-1]=	this.myCards[c];
		}
		this.myCards[this.numCards-1]=null;
		
		//decrement the number of the cards on our deck
		this.numCards--;
		return top;
	}
	public void printDeck(int numToPrint) {
		for(int c=0; c < numToPrint; c++) {
			System.out.printf("% 3d/ %d  %s\n",c+1,this.numCards, this.myCards[c].toString());
		}
		System.out.printf("\t[%d other]\n", this.numCards- numToPrint);
	}
}


	


