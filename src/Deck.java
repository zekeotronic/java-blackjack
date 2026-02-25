import java.util.ArrayList;
import java.util.Collections;

//Represents a standard 52-card playing deck.
public class Deck {
    private ArrayList<Card> cards;         // The cards remaining in the deck
    private ArrayList<Card> discardedPile; // The cards dealt from the deck

//    Constructor: builds and shuffles a fresh deck
    public Deck() {
        shuffle();
    }

//    Creates all 52 cards and shuffles them randomly.
//    Also resets the discard pile. Called at the start and when the deck runs out
    public void shuffle() {
        cards = new ArrayList<>();
        discardedPile = new ArrayList<>();
        cards.add(new Card("Two",   Suit.Spade, 2));
        cards.add(new Card("Three", Suit.Spade, 3));
        cards.add(new Card("Four",  Suit.Spade, 4));
        cards.add(new Card("Five",  Suit.Spade, 5));
        cards.add(new Card("Six",   Suit.Spade, 6));
        cards.add(new Card("Seven", Suit.Spade, 7));
        cards.add(new Card("Eight", Suit.Spade, 8));
        cards.add(new Card("Nine",  Suit.Spade, 9));
        cards.add(new Card("Ten",   Suit.Spade, 10));
        cards.add(new Card("Jack",  Suit.Spade, 10));
        cards.add(new Card("Queen", Suit.Spade, 10));
        cards.add(new Card("King",  Suit.Spade, 10));
        cards.add(new Card("Ace",   Suit.Spade, 11));
        cards.add(new Card("Two",   Suit.Heart, 2));
        cards.add(new Card("Three", Suit.Heart, 3));
        cards.add(new Card("Four",  Suit.Heart, 4));
        cards.add(new Card("Five",  Suit.Heart, 5));
        cards.add(new Card("Six",   Suit.Heart, 6));
        cards.add(new Card("Seven", Suit.Heart, 7));
        cards.add(new Card("Eight", Suit.Heart, 8));
        cards.add(new Card("Nine",  Suit.Heart, 9));
        cards.add(new Card("Ten",   Suit.Heart, 10));
        cards.add(new Card("Jack",  Suit.Heart, 10));
        cards.add(new Card("Queen", Suit.Heart, 10));
        cards.add(new Card("King",  Suit.Heart, 10));
        cards.add(new Card("Ace",   Suit.Heart, 11));
        cards.add(new Card("Two",   Suit.Diamond, 2));
        cards.add(new Card("Three", Suit.Diamond, 3));
        cards.add(new Card("Four",  Suit.Diamond, 4));
        cards.add(new Card("Five",  Suit.Diamond, 5));
        cards.add(new Card("Six",   Suit.Diamond, 6));
        cards.add(new Card("Seven", Suit.Diamond, 7));
        cards.add(new Card("Eight", Suit.Diamond, 8));
        cards.add(new Card("Nine",  Suit.Diamond, 9));
        cards.add(new Card("Ten",   Suit.Diamond, 10));
        cards.add(new Card("Jack",  Suit.Diamond, 10));
        cards.add(new Card("Queen", Suit.Diamond, 10));
        cards.add(new Card("King",  Suit.Diamond, 10));
        cards.add(new Card("Ace",   Suit.Diamond, 11));
        cards.add(new Card("Two",   Suit.Club, 2));
        cards.add(new Card("Three", Suit.Club, 3));
        cards.add(new Card("Four",  Suit.Club, 4));
        cards.add(new Card("Five",  Suit.Club, 5));
        cards.add(new Card("Six",   Suit.Club, 6));
        cards.add(new Card("Seven", Suit.Club, 7));
        cards.add(new Card("Eight", Suit.Club, 8));
        cards.add(new Card("Nine",  Suit.Club, 9));
        cards.add(new Card("Ten",   Suit.Club, 10));
        cards.add(new Card("Jack",  Suit.Club, 10));
        cards.add(new Card("Queen", Suit.Club, 10));
        cards.add(new Card("King",  Suit.Club, 10));
        cards.add(new Card("Ace",   Suit.Club, 11));
//        Randomly shuffle the order of all cards in the deck
        Collections.shuffle(cards);
    }

//    Removes and returns the top card from the deck.
//    If the deck is empty, it reshuffles before dealing.
    public Card deal() {
        if (cards.isEmpty()) {
            shuffle();
        }
        Card card = cards.getFirst();
        discardedPile.add(cards.removeFirst());
        return card;
    }

}
