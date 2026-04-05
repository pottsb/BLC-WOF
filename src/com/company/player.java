package com.company;

/**
 * This stores information about each player
 *
 * @author Peter Bedford
 * @version 1.0.1
 */
public class player {
    String name;
    int score = 0;
    int freeSpin;


    /**
     * Returns formatted string data ready to be used in the GUI.
     *
     * @return  A formatted string of how many free spins the player has.
     */
    public String freeSpinString(){
        return "Free Spins: " + freeSpin;
    }


    /**
     * Returns formatted string data ready to be used in the GUI.
     *
     * @return  A formatted string of the players score.
     */
    public String scoreString(){
        return "Score: " + score;
    }
}
