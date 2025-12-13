/**
 * SYST 17796 Project - War Game implementation.
 * This class controls the War game flow.
 */
package ca.sheridancollege.project;

import java.util.ArrayList;

/**
 * A concrete Game that implements the War card game rules.
 *
 * Two players receive 26 cards each from a shuffled deck.
 * In each round, both play the top card:
 *  - Higher rank gets 1 point.
 *  - If ranks are equal, a WAR occurs and each player plays one more card.
 *  - Higher WAR card gets 1 point.
 * At the end, the higher score wins, or it is a draw.
 */
public class WarGame extends Game {

    private WarPlayer player1;
    private WarPlayer player2;
    private WarDeck deck;

    /**
     * Create a WarGame with the given name.
     *
     * @param name the title of the game
     */
    public WarGame(String name) {
        super(name);

        // create War players
        player1 = new WarPlayer("Player 1");
        player2 = new WarPlayer("Player 2");

        // register players in the Game's players list
        ArrayList<Player> gamePlayers = getPlayers();
        gamePlayers.add(player1);
        gamePlayers.add(player2);

        // create and shuffle the deck
        deck = new WarDeck();
        deck.shuffle();

        // deal cards to both players
        dealCards();
    }

    /**
     * Deal cards alternately from the deck to both players.
     */
    private void dealCards() {
        ArrayList<Card> cards = deck.getCards();
        for (int i = 0; i < cards.size(); i++) {
            if (i % 2 == 0) {
                player1.giveCard(cards.get(i));
            } else {
                player2.giveCard(cards.get(i));
            }
        }
    }

    /**
     * Main game loop: plays rounds until one or both players run out of cards.
     */
    @Override
    public void play() {
        System.out.println("Starting game: " + getName());
        System.out.println("----------------------------------");

        int round = 1;

        // continue while both players still have cards
        while (player1.cardsLeft() > 0 && player2.cardsLeft() > 0) {
            System.out.println("Round " + round);

            Card c1 = player1.playTopCard();
            Card c2 = player2.playTopCard();

            if (c1 == null || c2 == null) {
                // safety check, should not normally happen
                break;
            }

            WarCard w1 = (WarCard) c1;
            WarCard w2 = (WarCard) c2;

            System.out.println(player1.getName() + " plays " + w1);
            System.out.println(player2.getName() + " plays " + w2);

            if (w1.getRank() > w2.getRank()) {
                System.out.println(player1.getName() + " wins the round.");
                player1.addPoint();
            } else if (w2.getRank() > w1.getRank()) {
                System.out.println(player2.getName() + " wins the round.");
                player2.addPoint();
            } else {
                // WAR scenario
                System.out.println("WAR! Both cards have the same rank.");
                handleWar();
            }

            System.out.println("Scores: "
                    + player1.getName() + " = " + player1.getScore()
                    + ", " + player2.getName() + " = " + player2.getScore());
            System.out.println();

            round++;
        }

        declareWinner();
    }

    /**
     * Handles the WAR scenario when both players play cards of equal rank.
     * Each player plays one additional card; the higher one wins 1 point.
     */
    private void handleWar() {
        // if either player has no cards left, we cannot continue the war
        if (player1.cardsLeft() == 0 || player2.cardsLeft() == 0) {
            System.out.println("Not enough cards left to continue the WAR.");
            return;
        }

        Card c1 = player1.playTopCard();
        Card c2 = player2.playTopCard();

        WarCard w1 = (WarCard) c1;
        WarCard w2 = (WarCard) c2;

        System.out.println("WAR cards:");
        System.out.println(player1.getName() + " plays " + w1);
        System.out.println(player2.getName() + " plays " + w2);

        if (w1.getRank() > w2.getRank()) {
            System.out.println(player1.getName() + " wins the WAR round.");
            player1.addPoint();
        } else if (w2.getRank() > w1.getRank()) {
            System.out.println(player2.getName() + " wins the WAR round.");
            player2.addPoint();
        } else {
            System.out.println("WAR also tied. No points awarded.");
        }
    }

    /**
     * Display the final winner or declare a draw.
     */
    @Override
    public void declareWinner() {
        System.out.println("----------------------------------");
        System.out.println("Final scores:");
        System.out.println(player1.getName() + ": " + player1.getScore());
        System.out.println(player2.getName() + ": " + player2.getScore());

        if (player1.getScore() > player2.getScore()) {
            System.out.println("Winner: " + player1.getName());
        } else if (player2.getScore() > player1.getScore()) {
            System.out.println("Winner: " + player2.getName());
        } else {
            System.out.println("The game is a DRAW.");
        }
    }
}
