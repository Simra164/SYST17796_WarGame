/**
 * SYST 17796 Project - War Game implementation.
 * This class represents the deck used in the War game.
 */
package ca.sheridancollege.project;

import java.util.ArrayList;
import java.util.Collections;

/**
 * A concrete deck for the War game, built from 52 WarCard objects.
 */
public class WarDeck extends GroupOfCards {

    // The cards that belong to this deck
    private ArrayList<Card> cards;

    /**
     * Create and populate a standard 52-card deck.
     */
    public WarDeck() {
        super(52); // maximum size of the deck
        cards = new ArrayList<Card>();

        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};

        // ranks 2–14 (Ace high)
        for (int rank = 2; rank <= 14; rank++) {
            for (int i = 0; i < suits.length; i++) {
                cards.add(new WarCard(rank, suits[i]));
            }
        }
    }

    /**
     * Get all cards in this deck.
     *
     * @return the list of cards
     */
    @Override
    public ArrayList<Card> getCards() {
        return cards;
    }

    /**
     * Shuffle the deck randomly.
     */
    @Override
    public void shuffle() {
        Collections.shuffle(cards);
    }
}
