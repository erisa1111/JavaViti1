package seminari;
//import javax.swing.*;
//import java.awt.*;

/*public class GameFrame  extends JFrame{
	private Deck_ theDeck;
    private Player me;
    private Player dealer;
    private JPanel cardPanel;

    public GameFrame() {
        // Set up the frame
        setTitle("Blackjack Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Create the deck, players, and card panel
        theDeck = new Deck_(1, true);
        me = new Player("Player");
        dealer = new Player("Dealer");
        cardPanel = new JPanel();

        // Add the card panel to the frame
        add(cardPanel, BorderLayout.CENTER);

        // Initialize the game
        initializeGame();

        // Display the frame
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void initializeGame() {
        // Deal initial cards
        me.addCard(theDeck.dealNextCard());
        dealer.addCard(theDeck.dealNextCard());
        me.addCard(theDeck.dealNextCard());
        dealer.addCard(theDeck.dealNextCard());

        // Set up the card panel
        cardPanel.setLayout(new FlowLayout());
        cardPanel.add(new JLabel("Player's Hand:"));
        for (int i = 0; i < me.getNumCards(); i++) {
            cardPanel.add(new JLabel(me.getCard(i).toString()));
        }
        cardPanel.add(new JLabel("Dealer's Hand:"));
        cardPanel.add(new JLabel(dealer.getCard(0).toString()));
        cardPanel.add(new JLabel("[hidden]"));

        // Add additional game logic here
    }

    // Other methods for game logic

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GameFrame::new);
    }

}*/
