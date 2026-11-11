package agh.ics.oop.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AnimalTest {

    @Test
    public void movementAllowed() {
        MoveValidator alwaysAllow = new MoveValidator() {
            @Override
            public boolean canMoveTo(Vector2d position) {
                return true;
            }
        };

        Animal animal = new Animal(new Vector2d(2, 2));
        boolean moved = animal.move(MoveDirection.FORWARD, alwaysAllow);

        assertTrue(moved);
        assertTrue(animal.isAt(new Vector2d(2, 3)));
    }

    @Test
    public void movementBlocked() {
        MoveValidator alwaysBlock = new MoveValidator() {
            @Override
            public boolean canMoveTo(Vector2d position) {
                return false;
            }
        };

        Animal animal = new Animal(new Vector2d(2, 2));
        boolean moved = animal.move(MoveDirection.FORWARD, alwaysBlock);

        assertFalse(moved);
        assertTrue(animal.isAt(new Vector2d(2, 2)));
    }

    @Test
    public void rotation() {
        MoveValidator alwaysBlock = new MoveValidator() {
            @Override
            public boolean canMoveTo(Vector2d position) {
                return false;
            }
        };

        Animal animal = new Animal(new Vector2d(2, 2));
        animal.move(MoveDirection.RIGHT, alwaysBlock);

        assertEquals(MapDirection.EAST, animal.getDirection());
    }

    @Test
    public void toStringSymbols() {
        Animal animal = new Animal(new Vector2d(2, 2));
        assertEquals("^", animal.toString());

        MoveValidator dummy = new MoveValidator() {
            @Override
            public boolean canMoveTo(Vector2d position) {
                return true;
            }
        };
        animal.move(MoveDirection.RIGHT, dummy);
        assertEquals(">", animal.toString());

        animal.move(MoveDirection.RIGHT, dummy);
        assertEquals("v", animal.toString());

        animal.move(MoveDirection.RIGHT, dummy);
        assertEquals("<", animal.toString());
    }
}

