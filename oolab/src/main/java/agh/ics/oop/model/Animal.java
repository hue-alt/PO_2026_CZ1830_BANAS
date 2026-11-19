package agh.ics.oop.model;

public class Animal implements WorldElement {
    private MapDirection direction;
    private Vector2d coordinates;

    public Animal() {
        this.direction = MapDirection.NORTH;
        this.coordinates = new Vector2d(2, 2);
    }

    public Animal(Vector2d newPosition) {
        this.direction = MapDirection.NORTH;
        this.coordinates = newPosition;
    }

    public MapDirection getDirection() {
        return direction;
    }

    public Vector2d getCoordinates() {
        return coordinates;
    }

    @Override
    public Vector2d getPosition() {
        return coordinates;
    }

    @Override
    public String toString() {
        return switch (direction) {
            case NORTH -> "^";
            case EAST -> ">";
            case SOUTH -> "v";
            case WEST -> "<";
        };
    }

    @Override
    public boolean isAt(Vector2d position) {
        return coordinates.equals(position);
    }

    public boolean move(MoveDirection move, MoveValidator validator) {
        if (move == MoveDirection.RIGHT) {
            direction = direction.next();
            return true;
        } else if (move == MoveDirection.LEFT) {
            direction = direction.previous();
            return true;
        } else if (move == MoveDirection.FORWARD) {
            Vector2d unit = direction.toUnitVector();
            Vector2d newVec = coordinates.add(unit);
            if (validator.canMoveTo(newVec)) {
                coordinates = newVec;
                return true;
            }
        } else if (move == MoveDirection.BACKWARD) {
            Vector2d unit = direction.toUnitVector();
            Vector2d newVec = coordinates.subtract(unit);
            if (validator.canMoveTo(newVec)) {
                coordinates = newVec;
                return true;
            }
        }
        return false;
    }

}
