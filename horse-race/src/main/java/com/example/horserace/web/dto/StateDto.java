package com.example.horserace.web.dto;

import com.example.horserace.domain.*;

import java.util.List;
import java.util.Map;

public record StateDto(
        List<Suit> activeSuits,
        List<Card> trackRevealed,           // muestra null en las no reveladas
        int checkpointIndex,                // cuántas cartas ya se “procesaron”
        Map<Suit, Integer> horsePositions,
        Card lastDrawn,
        Suit winner,
        int remainingCards
) {
    public static StateDto from(RaceState s) {
        return new StateDto(
                s.getActiveSuits(),
                s.getTrackRevealed(),
                s.getCheckpointIndex(),
                s.getHorsePositions(),
                s.getLastDrawn(),
                s.getWinner(),
                s.getDrawPile().size()
        );
    }
}