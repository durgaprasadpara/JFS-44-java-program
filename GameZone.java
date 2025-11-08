package com.codegnan.oop;

import java.util.*;

class GameZone {
    
    // Static method to calculate total points across all players
    static int calculateTotalPoints(int totalGames) {
        if (totalGames < 0) {
            return 0; // invalid input
        }
        int points = totalGames * 10;
        return Math.min(points, 10000); // cap at 10000
    }
    
    // Non-static method to calculate points for a specific game type
    int calculateGamePoints(int games, String gameType) {
        if (games < 0 || gameType == null) {
            return 0; // invalid input
        }
        
        int points = 0;
        if (gameType.equalsIgnoreCase("puzzle")) {
            points = games * 15;
        } else if (gameType.equalsIgnoreCase("action")) {
            points = games * 20;
        } else {
            return 0; // invalid game type
        }
        
        return Math.min(points, 10000); // cap at 10000
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int totalGames = sc.nextInt();
        int games = sc.nextInt();
        String gameType = sc.next();
        
        // Static method call
        int totalPoints = GameZone.calculateTotalPoints(totalGames);
        
        // Non-static method call
        GameZone player = new GameZone();
        int gamePoints = player.calculateGamePoints(games, gameType);
        
        System.out.println(totalPoints + " " + gamePoints);
        
        sc.close();
    }
}

