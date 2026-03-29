package com.oceankata.explorer.probe;

import com.oceankata.explorer.model.Direction;
import com.oceankata.explorer.model.Probe;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProbeServiceTest {

    private ProbeService service;

    @BeforeEach
    void setup() {
        service = new ProbeService();
        service.init(0, 0, Direction.NORTH);
    }

    @Test
    void shouldMoveForward() {
        Probe probe = service.execute("F");

        assertEquals(0, probe.getPosition().getX());
        assertEquals(1, probe.getPosition().getY());
    }

    @Test
    void shouldNotMoveBackwardOutsideGrid() {
        Probe probe = service.execute("B");

        assertEquals(0, probe.getPosition().getX());
        assertEquals(0, probe.getPosition().getY());
    }

    @Test
    void shouldMoveBackwardInsideGrid() {
        service.execute("F");

        Probe probe = service.execute("B");

        assertEquals(0, probe.getPosition().getX());
        assertEquals(0, probe.getPosition().getY());
    }

    @Test
    void shouldTurnRight() {
        Probe probe = service.execute("R");

        assertEquals(Direction.EAST, probe.getDirection());
    }

    @Test
    void shouldTurnLeft() {
        Probe probe = service.execute("L");

        assertEquals(Direction.WEST, probe.getDirection());
    }

    @Test
    void shouldExecuteMultipleCommands() {
        Probe probe = service.execute("FFRFF");

        assertEquals(2, probe.getPosition().getX());
        assertEquals(2, probe.getPosition().getY());
        assertEquals(Direction.EAST, probe.getDirection());
    }

    @Test
    void shouldTrackVisitedPositions() {
        Probe probe = service.execute("FF");

        // (0,0), (0,1), (0,2)
        assertEquals(3, probe.getVisited().size());
    }

    @Test
    void shouldNotMoveOutsideGridForward() {
        service.init(0, 0, Direction.SOUTH);

        Probe probe = service.execute("F");

        assertEquals(0, probe.getPosition().getX());
        assertEquals(0, probe.getPosition().getY());
    }

    @Test
    void shouldThrowErrorForInvalidCommand() {
        Exception ex = assertThrows(RuntimeException.class, () -> {
            service.execute("FX");
        });

        assertTrue(ex.getMessage().contains("Invalid command"));
    }
}
