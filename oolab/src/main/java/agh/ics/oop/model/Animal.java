package agh.ics.oop.model;

public class Animal {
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
    public String toString() {
        return coordinates + " " + direction;
    }

    public boolean isAt(Vector2d position) {
        return coordinates.equals(position);
    }

    public boolean move(MoveDirection move) {
        if (move == MoveDirection.RIGHT) {
            direction = direction.next();
        }
        if (move == MoveDirection.LEFT) {
            direction = direction.previous();
        }
        if (move == MoveDirection.FORWARD) {
            Vector2d unit = direction.toUnitVector();
            Vector2d newVec = coordinates.add(unit);
            if (newVec.follows(new Vector2d(0, 0)) && newVec.precedes(new Vector2d(4, 4))) {
                coordinates = coordinates.add(unit);
                return true;
            }
            return false;
        }
        if (move == MoveDirection.BACKWARD) {
            Vector2d unit = direction.toUnitVector();
            Vector2d newVec = coordinates.subtract(unit);
            if (newVec.follows(new Vector2d(0, 0)) && newVec.precedes(new Vector2d(4, 4))) {
                coordinates = coordinates.subtract(unit);
                return true;
            }
            return false;
        }
        return false;
    }
}
