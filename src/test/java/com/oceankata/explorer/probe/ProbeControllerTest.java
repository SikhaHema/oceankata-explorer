package com.oceankata.explorer.probe;

import com.oceankata.explorer.controller.ProbeController;
import com.oceankata.explorer.dto.CommandRequest;
import com.oceankata.explorer.dto.InitRequest;
import com.oceankata.explorer.dto.ProbeResponse;
import com.oceankata.explorer.model.Direction;
import com.oceankata.explorer.model.Position;
import com.oceankata.explorer.model.Probe;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProbeControllerTest {

    private ProbeService service;
    private ProbeController controller;

    @BeforeEach
    void setup() {
        service = mock(ProbeService.class);
        controller = new ProbeController(service);
    }

    @Test
    void shouldInitializeProbe() {
        InitRequest req = new InitRequest();
        req.setX(0);
        req.setY(0);
        req.setDirection("NORTH");

        String response = controller.init(req);

        assertEquals("Probe initialized", response);
        verify(service).init(0, 0, Direction.NORTH);
    }

    @Test
    void shouldExecuteCommands() {
        CommandRequest req = new CommandRequest();
        req.setCommands("FFR");

        Probe mockProbe = new Probe(new Position(2, 1), Direction.EAST);
        when(service.execute("FFR")).thenReturn(mockProbe);

        ProbeResponse response = controller.execute(req);

        assertNotNull(response);
        assertEquals(2, response.getX());
        assertEquals(1, response.getY());
        assertEquals(Direction.EAST, response.getDirection());

        verify(service).execute("FFR");
    }

    @Test
    void shouldReturnStatus() {
        Probe mockProbe = new Probe(new Position(1, 1), Direction.NORTH);
        when(service.getProbe()).thenReturn(mockProbe);

        ProbeResponse response = controller.status();

        assertNotNull(response);
        assertEquals(1, response.getX());
        assertEquals(1, response.getY());
        assertEquals(Direction.NORTH, response.getDirection());

        verify(service).getProbe();
    }

    @Test
    void shouldThrowExceptionForInvalidDirection() {
        InitRequest req = new InitRequest();
        req.setX(0);
        req.setY(0);
        req.setDirection("INVALID");

        assertThrows(IllegalArgumentException.class, () -> {
            controller.init(req);
        });
    }

    @Test
    void shouldThrowExceptionForInvalidCommand() {
        CommandRequest req = new CommandRequest();
        req.setCommands("FX");

        when(service.execute("FX"))
                .thenThrow(new RuntimeException("Invalid command"));

        Exception ex = assertThrows(RuntimeException.class, () -> {
            controller.execute(req);
        });

        assertTrue(ex.getMessage().contains("Invalid command"));
    }
}
