package com.example.whack_a_mole;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PlayerActivity extends AppCompatActivity {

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