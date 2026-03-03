package com.example.horserace;

import com.example.horserace.service.RaceService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RaceServiceTest {

    @Test
    void newRaceRejectsInvalidPlayers() {
        RaceService s = new RaceService();
        assertThrows(IllegalArgumentException.class, () -> s.newRace(1));
        assertThrows(IllegalArgumentException.class, () -> s.newRace(5));
    }

    @Test
    void runEventuallyProducesWinner() {
        RaceService s = new RaceService();
        s.newRace(4);
        var end = s.runToEnd();
        assertNotNull(end.getWinner());
    }

    @Test
    void doesNotAdvanceAfterWinner() {
        RaceService s = new RaceService();
        s.newRace(2);
        var end = s.runToEnd();
        var winner = end.getWinner();
        s.step();
        assertEquals(winner, s.getState().getWinner());
    }
}