package com.example.horserace.domain;

import java.util.*;

public class RaceState {

    // Caballos activos (2 a 4 palos)
    private final List<Suit> activeSuits;

    // 7 cartas boca abajo (obstáculos)
    private final List<Card> trackHidden;     // tamaño 7
    private final List<Card> trackRevealed;   // tamaño 7 (null si no se ha revelado)

    // Mazo restante
    private final Deque<Card> drawPile;

    // Posiciones
    private final Map<Suit, Integer> horsePositions;

    // Historial
    private final List<Card> drawHistory = new ArrayList<>();
    private Card lastDrawn;

    // Checkpoint actual (0..6). Si vale 7, ya se revelaron todos.
    private int checkpointIndex = 0;

    // Ganador
    private Suit winner;

    public RaceState(List<Suit> activeSuits,
                     List<Card> trackHidden,
                     Deque<Card> drawPile,
                     Map<Suit, Integer> horsePositions) {
        this.activeSuits = activeSuits;
        this.trackHidden = trackHidden;
        this.drawPile = drawPile;
        this.horsePositions = horsePositions;

        this.trackRevealed = new ArrayList<>(Collections.nCopies(7, null));
    }

    public List<Suit> getActiveSuits() { return activeSuits; }
    public List<Card> getTrackHidden() { return trackHidden; }
    public List<Card> getTrackRevealed() { return trackRevealed; }
    public Deque<Card> getDrawPile() { return drawPile; }
    public Map<Suit, Integer> getHorsePositions() { return horsePositions; }
    public List<Card> getDrawHistory() { return drawHistory; }
    public Card getLastDrawn() { return lastDrawn; }
    public void setLastDrawn(Card lastDrawn) { this.lastDrawn = lastDrawn; }
    public int getCheckpointIndex() { return checkpointIndex; }
    public void setCheckpointIndex(int checkpointIndex) { this.checkpointIndex = checkpointIndex; }
    public Suit getWinner() { return winner; }
    public void setWinner(Suit winner) { this.winner = winner; }
}