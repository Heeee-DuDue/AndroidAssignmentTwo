package com.example.whackamole;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/**
 * LeaderboardActivity - Displays the top 5 high scores with player names and avatars
 *
 * UML State: Activated from PlayerActivity via "Submit" button or from MainActivity
 * Transitions back to MainActivity when back button is clicked
 */
public class LeaderboardActivity extends AppCompatActivity {

    private Leaderboard leaderboard;

    /**
     * Called when the activity is starting
     * Retrieves leaderboard data and displays top 5 scores
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        // Get Leaderboard singleton instance
        leaderboard = Leaderboard.getInstance();

        // Initialize UI and display leaderboard data
        initializeViews();
        displayLeaderboard();
    }

    /**
     * Initializes all View components from the layout
     */
    private void initializeViews() {
        // Views are initialized in displayLeaderboard method
    }

    /**
     * Populates the leaderboard with top 5 scores
     * If fewer than 5 scores exist, displays available ones
     */
    private void displayLeaderboard() {
        // Get top scores from leaderboard
        ArrayList<Player> topPlayers = leaderboard.getLeaderboard();

        // Display each top player in the corresponding layout
        for (int i = 0; i < 5; i++) {
            displayPlayerInRank(i, topPlayers);
        }
    }

    /**
     * Displays a player in a specific rank position
     * @param rank The rank position (0-4 for top 5)
     * @param players List of top players from leaderboard
     */
    private void displayPlayerInRank(int rank, ArrayList<Player> players) {
        // Get resource IDs for this rank position
        int avatarId = getResources().getIdentifier(
                "iv_leaderboard_avatar" + (rank + 1), "id", getPackageName());
        int nameId = getResources().getIdentifier(
                "tv_leaderboard_name" + (rank + 1), "id", getPackageName());
        int scoreId = getResources().getIdentifier(
                "tv_leaderboard_score" + (rank + 1), "id", getPackageName());

        ImageView avatarView = findViewById(avatarId);
        TextView nameView = findViewById(nameId);
        TextView scoreView = findViewById(scoreId);

        if (rank < players.size()) {
            // Display actual player data
            Player player = players.get(rank);
            avatarView.setImageDrawable(player.getPlayerAvatar());
            nameView.setText(player.getPlayerName());
            scoreView.setText(String.valueOf(player.getPlayerScore()));
        } else {
            // Display empty slot
            avatarView.setImageResource(android.R.color.transparent);
            nameView.setText("---");
            scoreView.setText("---");
        }
    }
}