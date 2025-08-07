/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author domen
 */
public class Rock implements Move {
    @Override
    public boolean beats(Move other) {
        return other instanceof Scissors;
    }

    @Override
    public String getName() {
        return "rock";
    }
}
