package com.oceankata.explorer.model;

import java.util.ArrayList;
import java.util.List;

public class Probe {

    private Position position;
    private Direction direction;
    private List<Position> visited = new ArrayList<>();

    public Probe(Position position, Direction direction) {
        this.position = position;
        this.direction = direction;
        visited.add(new Position(position.getX(), position.getY()));
    }

    public void moveForward(Grid grid) {
        Position next = nextPosition(1);
        if (grid.isValid(next)) {
            position = next;
            visited.add(new Position(position.getX(), position.getY()));
        }
    }

    public void moveBackward(Grid grid) {
        Position next = nextPosition(-1);
        if (grid.isValid(next)) {
            position = next;
            visited.add(new Position(position.getX(), position.getY()));
        }
    }

    private Position nextPosition(int step) {
        int x = position.getX();
        int y = position.getY();

        switch (direction) {
            case NORTH:
                y += step;
                break;
            case SOUTH:
                y -= step;
                break;
            case EAST:
                x += step;
                break;
            case WEST:
                x -= step;
                break;
        }

        return new Position(x, y);
    }

    public void turnLeft() {
        direction = direction.left();
    }

    public void turnRight() {
        direction = direction.right();
    }

    public Position getPosition() {
        return position;
    }

    public Direction getDirection() {
        return direction;
    }

    public List<Position> getVisited() {
        return visited;
    }
}