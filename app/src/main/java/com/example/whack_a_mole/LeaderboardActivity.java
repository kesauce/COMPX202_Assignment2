package com.example.whack_a_mole;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class LeaderboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_leaderboard);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Get leaderboard instance
        Leaderboard leaderboardInstance = Leaderboard.getInstance();
        ArrayList<Player> leaderboard = leaderboardInstance.getLeaderboard();

        // Loop through players
        for (int i = 0; i < leaderboard.size(); i++) {
            int avatarID = getResources().getIdentifier("iv_leaderboard_avatar" + (i + 1), "id", getPackageName());
            int nameID = getResources().getIdentifier("tv_leaderboard_avatar" + (i + 1), "id", getPackageName());
            int scoreID = getResources().getIdentifier("tv_leaderboard_score" + (i + 1), "id", getPackageName());

            // Set image and text views
            ImageView avatarImageView = findViewById(avatarID);
            avatarImageView.setImageDrawable(leaderboard.get(i).getPlayerAvatar());

            TextView avatarTextView = findViewById(nameID);
            avatarTextView.setText(leaderboard.get(i).getPlayerName() + " scored: ");

            TextView scoreTextView = findViewById(scoreID);
            scoreTextView.setText(String.valueOf(leaderboard.get(i).getPlayerScore()));
        }
    }
}