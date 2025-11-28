package com.example.whackamole;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Random;

/**
 * GameActivity - The main game screen where the Whack-a-Mole gameplay occurs
 * Displays a 3x3 grid of mole holes and handles game timing and scoring
 *
 * UML State: Activated from MainActivity via "Play Game" button
 * Transitions to PlayerActivity when game timer finishes
 */
public class GameActivity extends AppCompatActivity {

    private GameLogic gameLogic;
    private TextView tvTimeText;
    private TextView tvScoreText;
    private ArrayList<ImageView> moleViews;

    /**
     * Called when the activity is starting
     * Initializes game UI components and starts the game logic
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        // Initialize UI components
        initializeViews();

        // Create and start game logic
        gameLogic = new GameLogic(this, moleViews, tvScoreText, tvTimeText);
        gameLogic.startGame();
    }

    /**
     * Initializes all the View components from the layout
     * Sets up the 3x3 grid of mole ImageViews
     */
    private void initializeViews() {
        tvTimeText = findViewById(R.id.tv_time_text);
        tvScoreText = findViewById(R.id.tv_score_text);

        // Initialize the list of mole ImageViews (3x3 grid)
        moleViews = new ArrayList<>();
        moleViews.add(findViewById(R.id.iv_mole_01));
        moleViews.add(findViewById(R.id.iv_mole_02));
        moleViews.add(findViewById(R.id.iv_mole_03));
        moleViews.add(findViewById(R.id.iv_mole_04));
        moleViews.add(findViewById(R.id.iv_mole_05));
        moleViews.add(findViewById(R.id.iv_mole_06));
        moleViews.add(findViewById(R.id.iv_mole_07));
        moleViews.add(findViewById(R.id.iv_mole_08));
        moleViews.add(findViewById(R.id.iv_mole_09));

        // Set click listeners for all mole ImageViews
        for (int i = 0; i < moleViews.size(); i++) {
            final int moleIndex = i;
            moleViews.get(i).setOnClickListener(v -> {
                if (gameLogic != null) {
                    gameLogic.whackMole(moleIndex);
                }
            });
        }
    }

    /**
     * Called when the activity is being destroyed
     * Ensures proper cleanup of game resources
     */
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (gameLogic != null) {
            gameLogic.stopGame();
        }
    }
}