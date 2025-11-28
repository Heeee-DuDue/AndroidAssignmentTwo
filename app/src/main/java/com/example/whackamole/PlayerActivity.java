package com.example.whackamole;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

/**
 * PlayerActivity - Handles player information input after game completion
 * Allows player to enter name and select avatar color before saving score
 *
 * UML State: Activated from GameActivity when game timer finishes
 * Transitions to LeaderboardActivity when "Submit" button is clicked
 */
public class PlayerActivity extends AppCompatActivity {

    private TextView tvPlayerScore;
    private EditText etPlayerName;
    private RadioGroup rgAvatar;
    private int finalScore;
    private Leaderboard leaderboard;

    /**
     * Called when the activity is starting
     * Retrieves final score from GameActivity and initializes UI components
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        // Initialize Leaderboard singleton
        leaderboard = Leaderboard.getInstance();

        // Get final score from GameActivity
        Intent intent = getIntent();
        finalScore = intent.getIntExtra("FINAL_SCORE", 0);

        // Initialize UI components
        initializeViews();

        // Display final score
        displayFinalScore();
    }

    /**
     * Initializes all View components from the layout
     */
    private void initializeViews() {
        tvPlayerScore = findViewById(R.id.tv_playerscore);
        etPlayerName = findViewById(R.id.et_playername);
        rgAvatar = findViewById(R.id.rg_avatar);

        // Set default avatar selection to Grey
        rgAvatar.check(R.id.rb_grey);
    }

    /**
     * Displays the final score in the TextView
     */
    private void displayFinalScore() {
        if (tvPlayerScore != null) {
            tvPlayerScore.setText("Score: " + finalScore);
        }
    }

    /**
     * Handles the "Submit" button click event
     * Creates Player object and updates leaderboard
     * @param view The button view that was clicked
     */
    public void onClickSubmit(View view) {
        // Get player name from EditText
        String playerName = etPlayerName.getText().toString().trim();

        // Use default name if no name entered
        if (playerName.isEmpty()) {
            playerName = "Anonymous";
        }

        // Get selected avatar color
        Drawable avatar = getSelectedAvatar();

        // Create new Player object
        Player player = new Player(playerName, avatar, finalScore);

        // Update leaderboard with new player score
        leaderboard.updateLeaderboard(player);

        // Transition to LeaderboardActivity
        Intent intent = new Intent(this, LeaderboardActivity.class);
        startActivity(intent);

        // Finish this activity to prevent going back
        finish();
    }

    /**
     * Retrieves the selected avatar drawable based on radio button selection
     * @return Drawable representing the selected avatar color
     */
    private Drawable getSelectedAvatar() {
        int selectedId = rgAvatar.getCheckedRadioButtonId();
        int colorResId;

        // Map radio button IDs to color resources
        if (selectedId == R.id.rb_grey) {
            colorResId = android.R.color.darker_gray;
        } else if (selectedId == R.id.rb_blue) {
            colorResId = android.R.color.holo_blue_light;
        } else if (selectedId == R.id.rb_orange) {
            colorResId = android.R.color.holo_orange_light;
        } else if (selectedId == R.id.rb_green) {
            colorResId = android.R.color.holo_green_light;
        } else if (selectedId == R.id.rb_purple) {
            colorResId = R.color.purple; // Use the purple color from resources
        } else {
            colorResId = android.R.color.darker_gray; // Default to grey
        }

        // Create a colored circle drawable (simplified avatar)
        return ContextCompat.getDrawable(this, colorResId);
    }
}