package com.example.horserace.domain;

public enum Rank {
    AS(1), DOS(2), TRES(3), CUATRO(4), CINCO(5), SEIS(6), SIETE(7),
    SOTA(10), CABALLO(11), REY(12);

    private final int value;
    Rank(int value) { this.value = value; }
    public int value() { return value; }
}