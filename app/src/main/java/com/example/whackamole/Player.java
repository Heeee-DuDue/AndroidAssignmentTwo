package com.example.whackamole;

import android.graphics.drawable.Drawable;

/**
 * Player - Represents a player in the Whack-a-Mole game
 * Contains player name, avatar, and score information
 *
 * UML Class: Contains player name, avatar drawable, and score
 * Follows the UML diagram specifications from Appendix D
 */
public class Player implements Comparable<Player> {

    private String playerName;
    private Drawable playerAvatar;
    private int playerScore;

    /**
     * Constructor - Creates a new Player instance
     * @param name The player's name
     * @param avatar The player's avatar drawable
     * @param score The player's score
     */
    public Player(String name, Drawable avatar, int score) {
        this.playerName = name;
        this.playerAvatar = avatar;
        this.playerScore = score;
    }

    /**
     * Gets the player's name
     * @return The player name as String
     */
    public String getPlayerName() {
        return playerName;
    }

    /**
     * Gets the player's avatar drawable
     * @return The avatar as Drawable
     */
    public Drawable getPlayerAvatar() {
        return playerAvatar;
    }

    /**
     * Gets the player's score
     * @return The score as integer
     */
    public int getPlayerScore() {
        return playerScore;
    }

    /**
     * Compares this player to another player for sorting by score (descending)
     * @param other The other player to compare to
     * @return Negative if this player has higher score, positive if lower, 0 if equal
     */
    @Override
    public int compareTo(Player other) {
        // Sort in descending order (higher scores first)
        return Integer.compare(other.playerScore, this.playerScore);
    }

    /**
     * Returns a string representation of the player
     * @return String in format "Name: score"
     */
    @Override
    public String toString() {
        return playerName + ": " + playerScore;
    }
}