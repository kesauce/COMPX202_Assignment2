package com.example.whack_a_mole;

import java.util.ArrayList;

public class Leaderboard {
    // Fields
    private Leaderboard leaderboardInstance;
    private ArrayList<Player> leaderboard = new ArrayList<Player>();
    private final int MAX_LEADERBOARD_SIZE = 5;

    // Constructor
    public Leaderboard(){

    }

    // Methods
    public Leaderboard getInstance(){
        return leaderboardInstance;
    }

    public void updateLeaderboard(Player newPlayer){
        // Checks if leaderboard is not empty
        if (!leaderboard.isEmpty()){

            // Checks where the new player sits at the leaderboard
            for (int i = 0; i < leaderboard.size(); i++) {
                // Compare current player with new player
                if (newPlayer.getPlayerScore() > leaderboard.get(i).getPlayerScore()){
                    leaderboard.add(i, newPlayer);
                }
            }

            // Cut out the players after the max
            leaderboard.subList(MAX_LEADERBOARD_SIZE + 1, leaderboard.size()).clear();
        }
        // If empty, add the new player
        else{
            leaderboard.add(newPlayer);
        }
    }

    public ArrayList<Player> getLeaderboard(){
        return leaderboard;
    }

}
