// Represents a single playing card with a name, suit, and point value.
public class Card {
    final private String name;   // The card's name, e.g. "Ace", "King", "Two"
    private int value;           // The point value of the card. Can change for Aces.
    final private Suit suit;     // The suit of the card, e.g. Heart, Spade
    final private String symbol; // The display symbol, e.g. "A", "K", "10"

//    Constructor creates a card with the given name, suit, and value
//    Also determines the display symbol based on the card's value and name
    public Card(String name, Suit suit, int value) {
        this.name = name;
        this.suit = suit;
        this.value = value;
//        Face cards and Aces have value 10 or 11, so they need special symbols
        if (value >= 10) {
            if (name.equals("Ace")) {
                symbol = "A";
            } else if (name.equals("King")) {
                symbol = "K";
            }  else if (name.equals("Queen")) {
                symbol = "Q";
            }  else if (name.equals("Jack")) {
                symbol = "J";
            } else {
                symbol = "10";
            }
        } else {
//            Number cards use their numeric value as the symbol
            symbol = String.valueOf(value);
        }
    }

//    Return the card's value
    public int getValue() {
        return value;
    }

//    Allows the card's value to be changed, used for Aces which can be 11 or 1
    public void setValue(int value) {
        this.value = value;
    }

//    Return true is the card is an Ace
    public boolean isAce() {
        return name.equals("Ace");
    }

//    Returns a formatted string showing the card's suit symbol and value symbol
//    e.g. "♡A" for the Ace of Hearts
    public String show() {
        String cardSuit;
        if (suit == Suit.Heart) {
            cardSuit = "♡";
        }
        else if (suit == Suit.Diamond) {
            cardSuit = "♢";
        }
        else if (suit == Suit.Spade) {
            cardSuit = "♤";
        }
        else {
            cardSuit = "♧";
        }

        return cardSuit + symbol + " ";
    }
}
