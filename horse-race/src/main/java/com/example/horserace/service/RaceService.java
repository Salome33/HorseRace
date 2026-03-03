package com.example.horserace.service;

import com.example.horserace.domain.*;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class RaceService {

    private static final int TRACK_LEN = 7;       // 7 cartas boca abajo
    private static final int WIN_POS = 7;         // llegar a la 7ª carta
    private final Random random = new Random();

    private RaceState state;

    public RaceState newRace(int players) {
        if (players < 2 || players > 4) {
            throw new IllegalArgumentException("players debe estar entre 2 y 4");
        }

        // Palos disponibles (orden fijo)
        List<Suit> allSuits = List.of(Suit.OROS, Suit.COPAS, Suit.ESPADAS, Suit.BASTOS);
        List<Suit> activeSuits = new ArrayList<>(allSuits.subList(0, players));

        // Crear baraja española (40 cartas)
        List<Card> deck = freshSpanishDeck();
        Collections.shuffle(deck, random);

        // 7 cartas boca abajo (pista)
        List<Card> trackHidden = new ArrayList<>(deck.subList(0, TRACK_LEN));

        // Resto del mazo para robar
        Deque<Card> drawPile = new ArrayDeque<>(deck.subList(TRACK_LEN, deck.size()));

        // Posiciones iniciales de caballos
        Map<Suit, Integer> positions = new EnumMap<>(Suit.class);
        for (Suit s : activeSuits) positions.put(s, 0);

        state = new RaceState(activeSuits, trackHidden, drawPile, positions);
        state.setWinner(null);
        state.setCheckpointIndex(0);
        state.setLastDrawn(null);
        return state;
    }

    public RaceState getState() {
        if (state == null) return newRace(4);
        return state;
    }

    public RaceState step() {
        getState();

        // Restricción: si ya hay ganador, no se avanza
        if (state.getWinner() != null) return state;

        Card drawn = state.getDrawPile().pollFirst();
        if (drawn == null) return state;

        state.getDrawHistory().add(drawn);
        state.setLastDrawn(drawn);

        // Avanza el caballo del palo (solo si ese palo está activo)
        if (state.getHorsePositions().containsKey(drawn.suit())) {
            int pos = state.getHorsePositions().get(drawn.suit());
            state.getHorsePositions().put(drawn.suit(), pos + 1);
        }

        // Revisar checkpoints (puede que se cumplan varios de golpe)
        resolveCheckpoints();

        // Revisar victoria
        for (Suit s : state.getActiveSuits()) {
            if (state.getHorsePositions().get(s) >= WIN_POS) {
                state.setWinner(s);
                break;
            }
        }

        return state;
    }

    public RaceState runToEnd() {
        getState();
        while (state.getWinner() == null && !state.getDrawPile().isEmpty()) {
            step();
        }
        return state;
    }

    /**
     * Regla del video:
     * Cuando TODOS los caballos han pasado el checkpoint actual,
     * se voltea esa carta de pista y el caballo de ese palo retrocede 1 (min 0).
     */
    private void resolveCheckpoints() {
        while (state.getCheckpointIndex() < TRACK_LEN) {
            int cp = state.getCheckpointIndex();

            // "Han pasado" = todos tienen posición > cp
            boolean allPassed = true;
            for (Suit s : state.getActiveSuits()) {
                if (state.getHorsePositions().get(s) <= cp) {
                    allPassed = false;
                    break;
                }
            }

            if (!allPassed) return;

            // Revelar carta del checkpoint
            Card revealed = state.getTrackHidden().get(cp);
            state.getTrackRevealed().set(cp, revealed);

            // Retroceder caballo del palo revelado (si está activo)
            if (state.getHorsePositions().containsKey(revealed.suit())) {
                int current = state.getHorsePositions().get(revealed.suit());
                state.getHorsePositions().put(revealed.suit(), Math.max(0, current - 1));
            }

            // avanzar al siguiente checkpoint
            state.setCheckpointIndex(cp + 1);
        }
    }

    private List<Card> freshSpanishDeck() {
        List<Card> deck = new ArrayList<>(40);
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                deck.add(new Card(rank, suit));
            }
        }
        return deck;
    }
}