package com.example.whack_a_mole;

import java.util.ArrayList;
import java.util.Comparator;

public class Leaderboard {
    // Fields
    private static Leaderboard leaderboardInstance = null;
    private ArrayList<Player> leaderboard;
    private final int MAX_LEADERBOARD_SIZE = 5;

    // Constructor
    private Leaderboard(){
        // Ensures there's only 1 instance of the leaderboard
        leaderboard = new ArrayList<Player>();

    }

    // Methods
    public static Leaderboard getInstance(){
        // Ensures there's only 1 instance of the leaderboard
        if (leaderboardInstance == null){
            leaderboardInstance = new Leaderboard();
        }

        return leaderboardInstance;
    }

    public void updateLeaderboard(Player newPlayer){
        // Checks if new player exists
        for (int i = 0; i < leaderboard.size(); i++) {
            if (newPlayer.getPlayerName().equals(leaderboard.get(i).getPlayerName())){
                if (newPlayer.getPlayerScore() > leaderboard.get(i).getPlayerScore()){
                    leaderboard.set(i, newPlayer);
                    leaderboard.sort(Comparator.comparingInt(Player::getPlayerScore).reversed());
                }

                return;
            }
        }

        if (leaderboard.size() < 5){
            leaderboard.add(newPlayer);
            leaderboard.sort(Comparator.comparingInt(Player::getPlayerScore).reversed());
        }
        else{
            if (newPlayer.getPlayerScore() > leaderboard.get(leaderboard.size() - 1).getPlayerScore()){
                leaderboard.remove(leaderboard.size() - 1);
                leaderboard.add(newPlayer);
                leaderboard.sort(Comparator.comparingInt(Player::getPlayerScore).reversed());
            }
        }
    }

    public ArrayList<Player> getLeaderboard(){
        return leaderboard;
    }

}
