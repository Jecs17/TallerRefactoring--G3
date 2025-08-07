/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author domen
 */
public class RandomPlayer implements Player {
    private int wins = 0;

    @Override
    public Move makeMove() {
        return MoveFactory.randomMove();
    }

    @Override
    public void addWin() {
        wins++;
    }

    @Override
    public int getWins() {
        return wins;
    }
}
