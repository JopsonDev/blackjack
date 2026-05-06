package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Deck deck = new Deck();

        System.out.println("Player 1: ");
        String player1 = scanner.nextLine();
        System.out.println("Player 2: ");
        String player2 = scanner.nextLine();


        deck.shuffle();

        Hand hand1 = new Hand();
        Hand hand2 = new Hand();

        hand1.deal(deck.deal());
        hand2.deal(deck.deal());

        hand1.deal(deck.deal());
        hand2.deal(deck.deal());

        System.out.println(hand1.getValue());
        System.out.println(hand2.getValue());

        if (hand1.getValue() <= 21 && hand1.getValue() > hand2.getValue()){
            System.out.println(player1 + " Wins!");
        } else {
            System.out.println(player2 + " Wins!");
        }





    }


}
