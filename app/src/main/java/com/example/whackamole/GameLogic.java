package com.example.whackamole;

import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Random;

/**
 * GameLogic - Handles the core game mechanics for Whack-a-Mole
 * Manages mole appearance, scoring, timing, and game state
 * Implements the core game loop using Handler and CountDownTimer
 *
 * UML Class: Contains game state variables and game control methods
 */
public class GameLogic {

    // Game configuration constants
    private static final long MOLE_DISPLAY_TIME = 1000; // 1 second
    private static final long GAME_DURATION = 30000;    // 30 seconds

    // Game state variables
    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex;
    private boolean isGameRunning;

    // Game components
    private final Context context;
    private final ArrayList<ImageView> moleViews;
    private final TextView scoreTextView;
    private final TextView timerTextView;
    private final Random random;
    private final Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;

    // Mole image resources
    private final int withoutMoleImage;
    private final int withMoleImage;

    /**
     * Constructor - Initializes game logic with required components
     * @param context The application context
     * @param moleViews List of ImageViews representing mole holes
     * @param scoreText TextView for displaying score
     * @param timerText TextView for displaying time
     */
    public GameLogic(Context context, ArrayList<ImageView> moleViews,
                     TextView scoreText, TextView timerText) {
        this.context = context;
        this.moleViews = moleViews;
        this.scoreTextView = scoreText;
        this.timerTextView = timerText;

        // Initialize game state
        this.random = new Random();
        this.moleHandler = new Handler();
        this.currentScore = 0;
        this.timeRemaining = (int) (GAME_DURATION / 1000);
        this.isGameRunning = false;

        // Load image resources (ensure these exist in drawable folder)
        this.withoutMoleImage = context.getResources().getIdentifier(
                "img_without_mole", "drawable", context.getPackageName());
        this.withMoleImage = context.getResources().getIdentifier(
                "img_with_mole", "drawable", context.getPackageName());

        // Initialize all mole holes to empty state
        resetAllMoles();
    }

    /**
     * Starts the game - begins both the game timer and mole appearance loop
     */
    public void startGame() {
        if (isGameRunning) return;

        isGameRunning = true;
        currentScore = 0;
        timeRemaining = (int) (GAME_DURATION / 1000);

        updateScoreText();
        updateTimerText();

        // Start game countdown timer
        startGameTimer();

        // Start mole appearance loop
        startMoleLoop();
    }

    /**
     * Stops the game and cleans up resources
     */
    public void stopGame() {
        isGameRunning = false;

        if (moleHandler != null && moleRunnable != null) {
            moleHandler.removeCallbacks(moleRunnable);
        }

        if (gameTimer != null) {
            gameTimer.cancel();
        }

        resetAllMoles();
    }

    /**
     * Starts the countdown timer for the game duration
     */
    private void startGameTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = (int) (millisUntilFinished / 1000);
                updateTimerText();
            }

            @Override
            public void onFinish() {
                timeRemaining = 0;
                updateTimerText();
                endGame();
            }
        };
        gameTimer.start();
    }

    /**
     * Starts the mole appearance loop using Handler
     */
    private void startMoleLoop() {
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (isGameRunning) {
                    showRandomMole();
                    // Schedule next mole appearance
                    moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
                }
            }
        };
        moleHandler.post(moleRunnable);
    }

    /**
     * Displays a mole in a random hole
     */
    private void showRandomMole() {
        // Hide current mole if any
        hideCurrentMole();

        // Show mole in new random position
        currentMoleIndex = random.nextInt(moleViews.size());
        ImageView currentMole = moleViews.get(currentMoleIndex);
        currentMole.setImageResource(withMoleImage);
        currentMole.setTag(true); // Mark as having a mole
    }

    /**
     * Hides the currently visible mole
     */
    private void hideCurrentMole() {
        if (currentMoleIndex >= 0 && currentMoleIndex < moleViews.size()) {
            ImageView mole = moleViews.get(currentMoleIndex);
            mole.setImageResource(withoutMoleImage);
            mole.setTag(false); // Mark as not having a mole
        }
    }

    /**
     * Resets all mole holes to empty state
     */
    private void resetAllMoles() {
        for (ImageView moleView : moleViews) {
            moleView.setImageResource(withoutMoleImage);
            moleView.setTag(false);
        }
    }

    /**
     * Handles whacking (clicking) a mole
     * @param moleIndex The index of the mole that was whacked
     */
    public void whackMole(int moleIndex) {
        if (!isGameRunning) return;

        // Check if the whacked mole actually has a mole visible
        Boolean hasMole = (Boolean) moleViews.get(moleIndex).getTag();
        if (hasMole != null && hasMole && moleIndex == currentMoleIndex) {
            // Valid whack - increase score
            currentScore++;
            updateScoreText();

            // Hide the whacked mole immediately
            hideCurrentMole();
        }
    }

    /**
     * Ends the game and transitions to PlayerActivity
     */
    private void endGame() {
        stopGame();

        // Transition to PlayerActivity with final score
        Intent intent = new Intent(context, PlayerActivity.class);
        intent.putExtra("FINAL_SCORE", currentScore);
        context.startActivity(intent);
    }

    /**
     * Updates the score display TextView
     */
    private void updateScoreText() {
        if (scoreTextView != null) {
            scoreTextView.setText("Score: " + currentScore);
        }
    }

    /**
     * Updates the timer display TextView
     */
    private void updateTimerText() {
        if (timerTextView != null) {
            timerTextView.setText("Time: " + timeRemaining);
        }
    }
}