/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author domen
 */
public class Game {
    private final Player player1;
    private final Player player2;
    private int draws = 0;
    private int rounds = 0;

    public Game(Player p1, Player p2) {
        this.player1 = p1;
        this.player2 = p2;
    }

    public void playRound() {
        Move m1 = player1.makeMove();
        Move m2 = player2.makeMove();

        System.out.println("Player 1 plays: " + m1.getName());
        System.out.println("Player 2 plays: " + m2.getName());

        if (m1.getName().equals(m2.getName())) {
            draws++;
            System.out.println("Draw!");
        } else if (m1.beats(m2)) {
            player1.addWin();
            System.out.println("Player 1 wins!");
        } else {
            player2.addWin();
            System.out.println("Player 2 wins!");
        }

        rounds++;
        System.out.println("---------------------------");
    }

    public boolean isGameOver() {
        return player1.getWins() >= 3 || player2.getWins() >= 3;
    }

    public void printResults() {
        System.out.println("Game Over!");
        System.out.println("Rounds played: " + rounds);
        System.out.println("Player 1 wins: " + player1.getWins());
        System.out.println("Player 2 wins: " + player2.getWins());
        System.out.println("Draws: " + draws);
    }

}
