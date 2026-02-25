import java.util.ArrayList;
// Represents a player in the Blackjack game.
public class Player {
    public ArrayList<Card> hand;       // The cards currently in the player's hand
    final private String playerName;   // The player's name
    public int score;                  // The player's current hand total
    private int gamesPlayed;           // Total number of rounds played
    private int gamesWon;              // Total number of rounds won
    private int gamesLost;             // Total number of rounds lost
    private int gamesPush;             // Total number of rounds tied (pushed)
    private boolean busted;            // True if the player's score exceeded 21
    private boolean stand;             // True if the player has chosen to stand

//    Constructor sets up a new player with a name and zeroed stats
    public Player(String playerName) {
        this.playerName = playerName;
        hand = new ArrayList<>();
        gamesPlayed = 0;
        gamesWon = 0;
        gamesLost = 0;
        gamesPush = 0;
        score = 0;
        busted = false;
        stand = false;
    }

//    Returns true if a player has chosen to stand
    public boolean isDone() {
        return stand;
    }

//    Sets whether the player has chosen to stand
    public void setDone(boolean stand) {
        this.stand = stand;
    }

//    Returns player's name
    public String getPlayerName() {
        return playerName;
    }

//    Returns the number of games played
    public int getGamesPlayed() {
        return gamesPlayed;
    }

//    Sets the number of games played
    public void setGamesPlayed(int gamesPlayed) {
        this.gamesPlayed = gamesPlayed;
    }

//    Returns the number of games won
    public int getGamesWon() {
        return gamesWon;
    }

//    Sets the number of games won
    public void setGamesWon(int gamesWon) {
        this.gamesWon = gamesWon;
    }

//    Returns the number of games lost
    public int getGamesLost() {
        return gamesLost;
    }

//    Sets the number of games lost
    public void setGamesLost(int gamesLost) {
        this.gamesLost = gamesLost;
    }

//    Returns the number of games pushed
    public int getGamesPush() {
        return gamesPush;
    }

//    Sets the number of games pushed
    public void setGamesPush(int gamesPush) {
        this.gamesPush = gamesPush;
    }

//    Returns player's hand
    public ArrayList<Card> getHand() {
        return hand;
    }

//    Adds a card to the player's hand and updates the score.
    public void addCardToHand(Card card) {
        if (card.isAce()) {
//            If the current score is above 10, an Ace would bust so the value is set to 1
            if (score > 10) {
                card.setValue(1);
            }
        }
        hand.add(card);
        score += card.getValue();
//        Check if the player has gone over 21
        if (score > 21) {
            busted = true;
        }
    }

//    Returns the player's score
    public int getScore() {
        return score;
    }

//    Returns true if the player is busted
    public boolean isBusted() {
        return busted;
    }

//    Prints the player's name, current score, and all cards in their hand
    public void showHand() {
        System.out.println(playerName + " Shows: " + score);
        if (hand.isEmpty()) {
            System.out.println("No cards in hand");
        } else {
            for (Card card : hand) {
                System.out.print(card.show());
            }
        }
        System.out.println(" ");
    }

//    Prints the player's overall game statistics
    public void showStats() {
        System.out.println("Games played: " + gamesPlayed);
        System.out.println("Games won: " + gamesWon);
        System.out.println("Games lost: " + gamesLost);
        System.out.println("Games pushed: " + gamesPush);
    }

//    Resets the player's hand and round state for a new game.
    public void reset() {
        hand.clear();
        score = 0;
        busted = false;
        stand = false;
    }

}
