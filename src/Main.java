import java.util.Scanner;

//  Handles the game loop, player input, and round outcomes.
public class Main {
    public static void main(String[] args){
        print("What is your name? ");
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        Player player = new Player(name);
        println("Hi " + player.getPlayerName() + ". ");

//        Keep playing rounds until the player chooses to quit
        boolean playing = true;
        while(playing){
//            Create a fresh dealer and deck for each round
            playGame(player, new Dealer(new Deck()), input);
            print("Play again? (Y/N) ");
            String answer = input.nextLine();
            if(answer.equalsIgnoreCase("N")){
                playing = false;
//                Game session stats are shown on console
                player.showStats();
                println("Thanks for playing " + player.getPlayerName() + "!");
            }

        }
    }

//    Contains game logic for a round of Blackjack
    public static void playGame(Player player, Dealer dealer, Scanner input){
//        Resets player and dealer hands, score, busted and stand values
        player.reset();
        dealer.reset();
//        Adds one to players games played tally
        player.setGamesPlayed(player.getGamesPlayed() + 1);
//        Deal first two cards to player and dealer
        player.addCardToHand(dealer.dealCard());
        dealer.addCardToHand(dealer.dealCard());
        player.addCardToHand(dealer.dealCard());
        dealer.addCardToHand(dealer.dealCard());

//        Print results of initial deal to console
        showHandsPlaying(player, dealer);

//        Check if the player and dealer have Blackjack
        boolean playerBlackjack = isBlackjack(player);
        boolean dealerBlackjack = isBlackjack(dealer);
//        If player has Blackjack, show both complete hands
        if (playerBlackjack) {
            showHandsEnd(player, dealer);
            if (dealerBlackjack) {
//                Both the player and dealer have a Blackjack, it's a tie
                println("Both have Blackjack! It's a push!");
                player.setGamesPush(player.getGamesPush() + 1);
            } else {
//                Only player has Blackjack, player wins
                println("Blackjack! " + player.getPlayerName() + " wins!");
                player.setGamesWon(player.getGamesWon() + 1);
            }
            return; // End round
        }

//        Ask player if they want to hit (deal another card) or stand (No more cards)
        while (!player.isBusted() && !player.isDone()) {
            print("Hit or stand? (H/S) ");
            String choice = input.nextLine();
            if (choice.equalsIgnoreCase("H")) {
//                Deal another card to player, if score goes over 21, player is busted
                player.addCardToHand(dealer.dealCard());
                println(player.getPlayerName() + " hits.");
                showHandsPlaying(player, dealer);
            } else if (choice.equalsIgnoreCase("S")) {
//                Player chooses no more cards
                player.setDone(true);
                println(player.getPlayerName() + " stands.");
                showHandsPlaying(player, dealer);
            } else {
                println("Not a valid choice.");
            }
        }

//        After player's turn, resolve the round
        if (player.isBusted()) {
//            Player busted, round is over and dealer does not draw cards
            showHandsEnd(player, dealer);
            player.setGamesLost(player.getGamesLost() + 1);
            println("You busted!");
        } else {
            // Player stood, checks if dealer has Blackjack before drawing cards
            if (dealerBlackjack) {
                showHandsEnd(player, dealer);
                println("Dealer has Blackjack! Dealer wins!");
                player.setGamesLost(player.getGamesLost() + 1);
                return;
            }
//            Dealer draws cards until their score is 17 or greater
            while (dealer.getScore() < 17) {
                dealer.addCardToHand(dealer.dealCard());
            }
//            Compare scores and declare a winner
            getWinner(player, dealer);
        }

    }
//    Helper method that prints text to console
   public static void println(String text) {
        System.out.println(text);
   }

//   Helper method that prints text to console with line break
   public static void print(String text) {
        System.out.print(text);
   }

//   Displays the player's full hand and only the dealer's first card
   public static void showHandsPlaying(Player player, Dealer dealer) {
       player.showHand();
       dealer.showFirst();
   }

//   Displays the both the player's and dealer's full hand
   public static void showHandsEnd(Player player, Dealer dealer) {
       player.showHand();
       dealer.showHand();
   }

//   Returns true if the given player has a Blackjack:
   public static boolean isBlackjack(Player player) {
        return player.getScore() == 21 && player.getHand().size() == 2;
    }

//    Compares the player's and dealer's scores and declares a winner.
//    Also updates the player's win, loss, or push count accordingly.
   public static void getWinner(Player player, Dealer dealer) {
        showHandsEnd(player, dealer);
        if (dealer.isBusted()) {
            println("Dealer busted " + player.getPlayerName() + " wins!");
            player.setGamesWon(player.getGamesWon() + 1);
        } else if (player.isDone()) {
            int dealerScore = dealer.getScore();
            int playerScore = player.getScore();
            if (dealerScore > playerScore) {
                println("Dealer wins!");
                player.setGamesLost(player.getGamesLost() + 1);
            } else if (playerScore > dealerScore) {
                println(player.getPlayerName() + " wins!");
                player.setGamesWon(player.getGamesWon() + 1);
            } else {
                println("It's a push!");
                player.setGamesPush(player.getGamesPush() + 1);
            }
        }
   }
}
