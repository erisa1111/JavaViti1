package seminari;
/**An implementation of a BlackJakck player*/
public class Player {
	private String name;
	private card[] hand= new card[10];
	
	private int numCards;
	
	public Player(String aName) {
		this.name = aName;
		this.emptyHand();
	}
	public void emptyHand() {
		for(int c=0; c<10;c++) {
			this.hand[c]=null;
		}
		this.numCards=0;
	}

	public boolean addCard(card aCard) {
		if (this.numCards==10){
				System.out.printf("%s's hand already has 10 cards: "+"cannot add another\n", this.name);
		}
		this.hand[this.numCards]= aCard;
		this.numCards++;
		return(this.getHandSum()<=21);
	}
	public int getHandSum() {
		int handSum=0;
		int cardNum;
		int numAces=0;
		//calc each card;s value to the handsum
		for (int c=0;c<this.numCards;c++) {
			// get the number for the current card
			cardNum= this.hand[c].getNumber();
			if (cardNum==1) {
				//Ace
				numAces++;
				handSum+=11;
			}
			else if(cardNum>10){
				//face card
				handSum+=10;
			}
			else {
				handSum+=cardNum;
			}
		}
		while(handSum>21 && numAces>0) {
			handSum-=10;
			numAces--;
		}
		return handSum;
	}
	public void printHand(boolean showFirstCard) {
		System.out.printf("%s's cards:\n", this.name);
		for (int c =0; c<this.numCards;c++) {
			if(c==0 && !showFirstCard) {
				System.out.println("[hidden]");
			}
			else {
				System.out.printf("  %s \n",this.hand[c].toString());
			}
		}
		
	}

}
