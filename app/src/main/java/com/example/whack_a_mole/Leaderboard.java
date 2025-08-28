package com.example.whack_a_mole;

import java.util.ArrayList;

public class Leaderboard {
    // Fields
    private Leaderboard leaderboardInstance;
    private ArrayList<Player> leaderboard;
    private int MAX_LEADERBOARD_SIZE;

    // Constructor
    public Leaderboard(){

    }

    // Methods
    public Leaderboard getInstance(){
        return leaderboardInstance;
    }

    public void updateLeaderboard(Player newPlayer){

    }

    public ArrayList<Player> getLeaderboard(){
        return leaderboard;
    }

}
