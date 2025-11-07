package seminari;
/** An implementation of a card type.*/

public class card {
	//one of the four valid suits for this card
	private Suit mySuit;
	
	//the number of this card, where Ace: 1, Jack-King: 11-13
	private int myNumber;
	
	// card constructor
	public card(Suit aSuit, int aNumber) {
		 this.mySuit = aSuit;
		 if (aNumber >=1 && aNumber<=13) {
		 this.myNumber = aNumber;
		 }else {
			 System.out.println(aNumber+"is not a valid Card number");
		 }
		 
		 
	 }
	public int getNumber() {
		return myNumber;
	}
	public String toString() {
		String numStr= "";
		
		switch(this.myNumber) {
		
		case 2:
			numStr ="Two";
		    break;
		case 3:
			numStr ="Three";
			break;
	    case 4:
			numStr ="Four";
			break;
		case 5:
			numStr ="Five";
			break;
		case 6:
			numStr ="Six";
			break;
		case 7:
			numStr ="Seven";
			break;
		case 8:
			numStr ="Eight";
			break;
		case 9:
			numStr ="Nine";
			break;
		case 10:
			numStr ="Ten";
			break;
		case 11:
			numStr ="Jack";
			break;
		case 12:
			numStr ="Queen";
			break;
		case 13:
			numStr ="King";
			break;
		case 1:
			numStr ="Ace";
			break;
			
		}
		return numStr + " of " +mySuit.toString();  

	}

}
