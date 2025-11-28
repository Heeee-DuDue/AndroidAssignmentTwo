package com.example.whackamole;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Leaderboard - Singleton class that manages the game's high scores
 * Implements the Singleton design pattern to ensure only one instance exists
 * Maintains a list of top players and provides methods to update and retrieve scores
 *
 * UML Class: Singleton pattern with leaderboard management methods
 * Follows the UML diagram specifications from Appendix D
 */
public class Leaderboard {

    private static Leaderboard leaderboardInstance;
    private ArrayList<Player> leaderboard;
    private static final int MAX_LEADERBOARD_SIZE = 5;

    /**
     * Private constructor - Prevents instantiation from outside
     * Initializes the leaderboard ArrayList
     */
    private Leaderboard() {
        leaderboard = new ArrayList<>();
    }

    /**
     * Gets the singleton instance of Leaderboard
     * Creates a new instance if one doesn't exist (Lazy initialization)
     * @return The singleton Leaderboard instance
     */
    public static Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    /**
     * Updates the leaderboard with a new player score
     * Adds the player and maintains only the top MAX_LEADERBOARD_SIZE scores
     * @param newPlayer The player to add to the leaderboard
     */
    public void updateLeaderboard(Player newPlayer) {
        // Add the new player to the leaderboard
        leaderboard.add(newPlayer);

        // Sort the leaderboard in descending order by score
        Collections.sort(leaderboard);

        // Keep only the top scores
        if (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard = new ArrayList<>(leaderboard.subList(0, MAX_LEADERBOARD_SIZE));
        }
    }

    /**
     * Gets the current leaderboard containing top players
     * @return ArrayList of Player objects sorted by score (descending)
     */
    public ArrayList<Player> getLeaderboard() {
        // Return a copy to prevent external modification
        return new ArrayList<>(leaderboard);
    }

    /**
     * Clears the entire leaderboard (useful for testing)
     */
    public void clearLeaderboard() {
        leaderboard.clear();
    }

    /**
     * Gets the number of entries currently in the leaderboard
     * @return The current size of the leaderboard
     */
    public int getLeaderboardSize() {
        return leaderboard.size();
    }

    /**
     * Checks if a score would qualify for the leaderboard
     * @param score The score to check
     * @return true if the score would make it to the leaderboard, false otherwise
     */
    public boolean isHighScore(int score) {
        if (leaderboard.size() < MAX_LEADERBOARD_SIZE) {
            return true; // Always qualifies if leaderboard isn't full
        }

        // Check if score is higher than the lowest score in leaderboard
        return score > leaderboard.get(leaderboard.size() - 1).getPlayerScore();
    }
}