package com.example.whackamole; // Replace with your actual package name

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

/**
 * MainActivity - The main entry point of the Whack-a-Mole application
 * Provides navigation to GameActivity and LeaderboardActivity
 *
 * UML State: Initial activity when application launches
 * Transitions:
 * - "Play Game" button → GameActivity
 * - "Leaderboard" button → LeaderboardActivity
 */
public class MainActivity extends AppCompatActivity {

    /**
     * Called when the activity is starting
     * @param savedInstanceState If the activity is being re-initialized, this bundle contains the data it most recently supplied
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Set the user interface layout for this activity

        // Note: Button click handlers are defined in XML via onClick attributes
        // They will call onClickPlay() and onClickLeaderboard() methods
    }

    /**
     * Handles the "Play Game" button click event
     * Transitions from MainActivity to GameActivity
     * @param view The button view that was clicked
     */
    public void onClickPlay(View view) {
        // Create an intent to start GameActivity
        Intent intent = new Intent(this, GameActivity.class);
        startActivity(intent);

        // Note: According to UML state diagram, no finish() is called here
        // User can return to MainActivity via back button
    }

    /**
     * Handles the "Leaderboard" button click event
     * Transitions from MainActivity to LeaderboardActivity
     * @param view The button view that was clicked
     */
    public void onClickLeaderboard(View view) {
        // Create an intent to start LeaderboardActivity
        Intent intent = new Intent(this, LeaderboardActivity.class);
        startActivity(intent);
    }
}