/**
 * SYST 17796 Project - War Game implementation.
 * This class represents a player in the War card game.
 */
package ca.sheridancollege.project;

import java.util.ArrayList;

/**
 * A concrete Player for the War card game.
 */
public class WarPlayer extends Player {

    private ArrayList<Card> hand;  // cards the player currently holds
    private int score;             // points earned by winning rounds

    /**
     * Create a WarPlayer with a given name.
     *
     * @param name the player's name
     */
    public WarPlayer(String name) {
        super(name);
        hand = new ArrayList<Card>();
        score = 0;
    }

    /**
     * Give one card to this player's hand.
     *
     * @param card the card to add
     */
    public void giveCard(Card card) {
        hand.add(card);
    }

    /**
     * Play the top card from this player's hand.
     *
     * @return the card played, or null if no cards remain
     */
    public Card playTopCard() {
        if (hand.isEmpty()) {
            return null;
        }
        return hand.remove(0); // top of hand
    }

    /**
     * @return the player's score
     */
    public int getScore() {
        return score;
    }

    /**
     * Add one point to this player's score.
     */
    public void addPoint() {
        score++;
    }

    /**
     * @return number of cards left in hand
     */
    public int cardsLeft() {
        return hand.size();
    }

    /**
     * Required override from Player, but logic is handled in WarGame.
     */
    @Override
    public void play() {
        
    }
}
