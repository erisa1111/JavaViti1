package seminari;
import java.util.*;


public class GameRunner {
	private Suit mysuit;

	public static void main(String[] args) {
		/* public static void main(String[] args) {
        SwingUtilities.invokeLater(GameFrame::new);*/
		
		// TODO Auto-generated method stub
		/*Deck_ myDeck = new Deck_(1, true);
		myDeck.printDeck(24);*/
		//Scanner sc1 = new Scanner(System.in);
		//String name=(sc1).toString();
		System.out.println();
		Scanner sc=new Scanner(System.in);
		Deck_ theDeck = new Deck_(1, true);
		//String name = "erisa";
		
		System.out.print("enter your name: ");
		String name= sc.next();
		Player me= new Player(name);
		Player dealer= new Player("dealer");
		
		me.addCard(theDeck.dealNextCard());
		dealer.addCard(theDeck.dealNextCard());
		me.addCard(theDeck.dealNextCard());
		dealer.addCard(theDeck.dealNextCard());
        
		System.out.println("Cards are dealt\n");
		me.printHand(true);
		dealer.printHand(false);
		System.out.println("\n");
		
		boolean medone=false;
		boolean dealerdone=false;
		String ans;
		
		while(!medone || !dealerdone) {
			if(!medone) {
				System.out.print("hit or stay? enter H or S:");
				ans= sc.next();
				System.out.println();
				
				if(ans.compareToIgnoreCase("H")==0) {
					medone=!me.addCard(theDeck.dealNextCard());
					me.printHand(true);
				}
				else {
					medone=true;
				}
				if(!dealerdone) {
					if(dealer.getHandSum()<17) {
						System.out.println("the dealer hits\n");
						dealerdone=!dealer.addCard(theDeck.dealNextCard());
						dealer.printHand(false);
					}
					else {
						System.out.println("the dealer stays\n");
						dealerdone=true;
					}
				}
				System.out.println();	
			}
			
		}
		sc.close();
		
		me.printHand(true);
		dealer.printHand(true);
		
		int mysum =me.getHandSum();
		int dealersum=dealer.getHandSum();
		if(mysum > dealersum && mysum <= 21 || dealersum>21) {
				System.out.println(	"your win!");
		}
		else {
			System.out.println("dealer wins!");
		}
	}

}
