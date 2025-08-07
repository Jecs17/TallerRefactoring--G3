/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;

/**
 *
 * @author domen
 */
public class Main {

    public static void main(String[] args) {
        Player p1 = new RandomPlayer();
        Player p2 = new RandomPlayer();
        Game game = new Game(p1, p2);

        while (!game.isGameOver()) {
            game.playRound();
        }

        game.printResults();
    }
}
