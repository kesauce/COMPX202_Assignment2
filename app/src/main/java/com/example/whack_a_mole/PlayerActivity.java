package com.example.whack_a_mole;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;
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

        // Get the intent
        Intent intent = getIntent();

        // Retrieve the data using the same key
        finalScore = intent.getIntExtra("finalScore", 0);  // 0 is default if not found

        playerScore.setText("Score: " + finalScore);

        // Get leaderboard instance
        leaderboardInstance = Leaderboard.getInstance();
    }

    // Submit button
    public void onClickSubmit(View view){
        // Get the text of the selected radio button
        int selectedId = playerAvatar.getCheckedRadioButtonId();
        RadioButton selectedRadioButton = findViewById(selectedId);
        String avatarColour = selectedRadioButton.getText().toString();
        Drawable avatar;
        switch (avatarColour){
            case "Blue":
                avatar = ResourcesCompat.getDrawable(getResources(), R.drawable.img_blue_mole, getTheme());
                break;
            case "Orange":
                avatar = ResourcesCompat.getDrawable(getResources(), R.drawable.img_orange_mole, getTheme());
                break;
            case "Green":
                avatar = ResourcesCompat.getDrawable(getResources(), R.drawable.img_green_mole, getTheme());
                break;
            case "Purple":
                avatar = ResourcesCompat.getDrawable(getResources(), R.drawable.img_purple_mole, getTheme());
                break;
            case "Pink":
                avatar = ResourcesCompat.getDrawable(getResources(), R.drawable.img_pink_mole, getTheme());
                break;
            default:
                avatar = ResourcesCompat.getDrawable(getResources(), R.drawable.img_grey_mole, getTheme());
                break;

        }

        // Add player the leaderboard
        Player player = new Player(playerName.getText().toString(), avatar, finalScore);
        leaderboardInstance.updateLeaderboard(player);


        // Move to the leaderboard activity page
        Intent intent = new Intent(this, LeaderboardActivity.class);
        startActivity(intent);
        finish();
    }
}