package com.example.whack_a_mole;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // Play Game button
    public void onClickPlay(View view)
    {

        // Move to the game activity page and pass the type of details needed
        Intent intent = new Intent(this, GameActivity.class);

        startActivity(intent);
    }

    // Leaderboard button
    public void onClickLeaderboard(View view)
    {

        // Move to the leaderboard activity page and pass the type of details needed
        Intent intent = new Intent(this, LeaderboardActivity.class);

        startActivity(intent);
    }
}