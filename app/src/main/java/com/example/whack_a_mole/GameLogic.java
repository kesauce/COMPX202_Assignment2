package com.example.whack_a_mole;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;
import android.os.Handler;

public class GameLogic {

    // Fields
    private static final long MOLE_DISPLAY_TIME = 1000;
    private static final long GAME_DURATION = 50000;
    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex;
    private Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private Random random = new Random();
    private ArrayList<Mole> moles;
    private TextView scoreTextView;
    private TextView timerTextView;
    private boolean isGameRunning;
    private Context context;

    // Constructor and initialising fields
    public GameLogic(Context c, ArrayList<ImageView> moleViews, TextView scoreText, TextView timerText){
        context = c;
        scoreTextView = scoreText;
        timerTextView = timerText;
        moles = new ArrayList<Mole>();

        // Create a mole for every image view
        for (int i = 0; i < moleViews.size(); i++){
            Mole newMole = new Mole(i, moleViews.get(i));
            moles.add(newMole);
        }
    }

    // Methods
    public void startGame(){
        isGameRunning = true;

        // Start the timer and the mole loop
        if (isGameRunning){
            this.startTime();
            this.startMoleLoop();
        }
    }

    public void startTime(){
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) { // Total time, tick interval

            public void onTick(long millisUntilFinished) {
                // Update the timer TextView
                long secondsRemaining = millisUntilFinished / 1000;
                timeRemaining = (int)secondsRemaining;
                timerTextView.setText("Timer: " + timeRemaining);
            }

            public void onFinish() {
                if (!((Activity) context).isFinishing()) {
                    // Stop spawning moles
                    stopMoleLoop();

                    // End the game and move to the next screen and also send the final score
                    Intent intent = new Intent(context, PlayerActivity.class);
                    intent.putExtra("finalScore", currentScore);
                    context.startActivity(intent);
                }
            }
        };

        gameTimer.start();
    }

    private void startMoleLoop(){
        moleHandler = new Handler(Looper.getMainLooper());

        // Inside your GameLogic class
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                // Clear all moles
                hideMole();
                
                // Find a random index for the mole to appear and ensures it's not already visible
                int randIndex = random.nextInt(9);
                while(moles.get(randIndex).isVisible()){
                    randIndex = random.nextInt(9);
                }
                currentMoleIndex = randIndex;

                // Grab the mole and show
                showMole(currentMoleIndex);

                // Checks if the mole has been clicked while visible
                for (int i = 0; i < moles.size(); i++) {
                    Mole moleChecker = moles.get(i);
                    ImageView moleImageView = moleChecker.getImageView();

                    moleImageView.setOnClickListener(v -> {
                        // Increment score and immediately hide the mole
                        if (moleChecker.isVisible()){
                            currentScore++;
                            updateScoreText();
                            hideMole();
                        }
                    });

                }

                // Schedule this to run again after a delay
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };
        moleHandler.post(moleRunnable); // Starts the loop
    }

    private void stopMoleLoop(){
        moleHandler.removeCallbacks(moleRunnable);

        isGameRunning = false;
    }

    private void showMole(int index){
        // Grab the mole and image view of the index
        Mole mole = moles.get(index);
        if (index == mole.getIndex()){
            ImageView moleImageView = mole.getImageView();

            // Change the image view image to the showing mole
            moleImageView.setImageResource(R.drawable.img_with_mole);

            // Set visibility
            mole.setVisible(true);
        }
    }

    private void hideMole(){
        // Hide all the moles
        for (int i = 0; i < moles.size(); i++) {
            Mole mole = moles.get(i);
            ImageView moleImageView = mole.getImageView();

            // Change the image view image to the showing mole
            moleImageView.setImageResource(R.drawable.img_without_mole);

            // Set visibility
            mole.setVisible(false);
        }
    }

    private void updateScoreText(){
        scoreTextView.setText("Score: " + currentScore);
    }
}
