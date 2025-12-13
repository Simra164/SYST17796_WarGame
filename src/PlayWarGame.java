/**
 * SYST 17796 Project - War Game implementation.
 * Simple driver class to run the War game.
 */
package ca.sheridancollege.project;

public class PlayWarGame {

    public static void main(String[] args) {
        WarGame game = new WarGame("Two Player War Card Game");
        game.play();
    }
}
