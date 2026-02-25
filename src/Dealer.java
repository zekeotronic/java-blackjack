// The Dealer extends Player, inheriting all hand and score tracking functionality.
// The Dealer also owns the deck and is responsible for dealing cards.
public class Dealer extends Player {
    final private Deck deck;  // The deck of cards the dealer draws from

//    Constructor creates a dealer with a deck
    public Dealer(Deck deck) {
        super("Dealer");
        this.deck = deck;
    }

//    Deals the top card from the deck and returns it
    public Card dealCard() {
        return deck.deal();
    }

//    Displays only the dealer's first card during the player's turn.
//    The dealer's other cards remain hidden until the player stands or busts.
    public void showFirst() {
        if (hand.isEmpty()) {
            System.out.println("No cards in hand");
        } else {
            System.out.println("Dealer Shows: " + hand.getFirst().getValue());
            System.out.println(hand.getFirst().show());
        }
        System.out.println(" ");
    }
}
