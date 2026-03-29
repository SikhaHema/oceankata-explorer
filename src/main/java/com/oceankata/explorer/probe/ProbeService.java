package com.oceankata.explorer.probe;

import com.oceankata.explorer.model.*;
import lombok.Getter;
import org.springframework.stereotype.Service;

@Service
public class ProbeService {

    @Getter
    private Probe probe;
    private Grid grid = new Grid(10, 10); // default grid

    public void init(int x, int y, Direction direction) {
        probe = new Probe(new Position(x, y), direction);
    }

    public Probe execute(String commands) {
        for (char c : commands.toCharArray()) {
            switch (c) {
                case 'F':
                    probe.moveForward(grid);
                    break;
                case 'B':
                    probe.moveBackward(grid);
                    break;
                case 'L':
                    probe.turnLeft();
                    break;
                case 'R':
                    probe.turnRight();
                    break;
                default:
                    throw new RuntimeException("Invalid command: " + c);
            }
        }
        return probe;
    }
}

