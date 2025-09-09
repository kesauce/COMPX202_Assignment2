package com.example.whack_a_mole;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PlayerActivity extends AppCompatActivity {
    // Declare the views, final score, and leaderboard instance
    private TextView playerScore;
    private EditText playerName;
    private RadioGroup playerAvatar;
    private int finalScore;
    private Leaderboard leaderboardInstance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_player);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Grab the views, final score, and leaderboard instance
        playerScore = findViewById(R.id.tv_playerscore);
        playerName = findViewById(R.id.et_playername);
        playerAvatar = findViewById(R.id.rg_avatar);
    }

    // Goes back to the main activity when back button is pressed
    public void onBackPressedDispatcher() {

        // Move to the main activity page
        Intent intent = new Intent(this, MainActivity.class);

        startActivity(intent);

    }

    // Submit button
    public void onClickSubmit(View view){
        // Move to the leaderboard activity page
        Intent intent = new Intent(this, LeaderboardActivity.class);

        startActivity(intent);
    }
}