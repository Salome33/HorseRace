package com.example.horserace.domain;

public class Horse {
    private final Suit suit;
    private int position;

    public Horse(Suit suit) {
        this.suit = suit;
        this.position = 0;
    }

    public Suit getSuit() { return suit; }
    public int getPosition() { return position; }
    public void advance() { position++; }
}