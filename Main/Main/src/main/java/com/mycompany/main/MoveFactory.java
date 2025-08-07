/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

import java.util.Random;

/**
 *
 * @author domen
 */
public class MoveFactory {
    private static final Random random = new Random();

    public static Move randomMove() {
        int choice = random.nextInt(3);
        switch (choice) {
            case 0: return new Rock();
            case 1: return new Paper();
            default: return new Scissors();
        }
    }
}