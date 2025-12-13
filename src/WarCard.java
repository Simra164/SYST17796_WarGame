/**
 * SYST 17796 Project - War Game implementation.
 * This class represents a single playing card for the War game.
 */
package ca.sheridancollege.project;

/**
 * A concrete Card used in the War card game.
 *
 * @author Arshdeep Singh
 * @author Rajandeep Singh
 * @author Simranpreet Kaur
 * @author Harjass Kaur
 */
public class WarCard extends Card {

    // numeric value of the card (2–14)
    private int rank;
    // suit of the card
    private String suit;

    /**
     * Constructs a WarCard with a given rank and suit.
     *
     * @param rank 2–10 = numbers, 11 = Jack, 12 = Queen, 13 = King, 14 = Ace
     * @param suit Hearts, Diamonds, Clubs, Spades
     */
    public WarCard(int rank, String suit) {
        this.rank = rank;
        this.suit = suit;
    }

    public int getRank() {
        return rank;
    }

    public String getSuit() {
        return suit;
    }

    /**
     * Converts the card to a readable String (e.g., "Ace of Hearts").
     */
    @Override
    public String toString() {
        String rankText;

        switch (rank) {
            case 11:
                rankText = "Jack";
                break;
            case 12:
                rankText = "Queen";
                break;
            case 13:
                rankText = "King";
                break;
            case 14:
                rankText = "Ace";
                break;
            default:
                rankText = String.valueOf(rank);
        }

        return rankText + " of " + suit;
    }
}
