package com.example.whack_a_mole;

import android.graphics.drawable.Drawable;

public class Player {

    // Fields
    private String playerName;
    private Drawable playerAvatar;
    private int playerScore;

    // Constructor and initialising fields
    public Player(String name, Drawable avatar, int score){
        playerName = name;
        playerAvatar = avatar;
        playerScore = score;
    }

    // Methods
    public String getPlayerName(){
        return playerName;
    }

    public Drawable getPlayerAvatar(){
        return playerAvatar;
    }

    public int getPlayerScore(){
        return playerScore;
    }
}
