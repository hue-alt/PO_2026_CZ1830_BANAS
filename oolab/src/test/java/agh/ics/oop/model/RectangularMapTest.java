package agh.ics.oop.model;

import org.junit.jupiter.api.Test;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

public class RectangularMapTest {

    @Test
    public void canMoveToEmpty() {
        RectangularMap map = new RectangularMap(5, 5);
        assertTrue(map.canMoveTo(new Vector2d(0, 0)));
        assertTrue(map.canMoveTo(new Vector2d(4, 4)));
        assertTrue(map.canMoveTo(new Vector2d(2, 3)));
    }

    @Test
    public void canMoveOutOfBounds() {
        RectangularMap map = new RectangularMap(5, 5);
        assertFalse(map.canMoveTo(new Vector2d(-1, 0)));
        assertFalse(map.canMoveTo(new Vector2d(0, -1)));
        assertFalse(map.canMoveTo(new Vector2d(5, 4)));
        assertFalse(map.canMoveTo(new Vector2d(4, 5)));
        assertFalse(map.canMoveTo(new Vector2d(10, 10)));
    }

    @Test
    public void placeAnimal() {
        RectangularMap map = new RectangularMap(5, 5);
        Animal animal = new Animal(new Vector2d(2, 2));
        map.place(animal);
        assertTrue(map.isOccupied(new Vector2d(2, 2)));
        assertEquals(animal, map.objectAt(new Vector2d(2, 2)));
    }

    @Test
    public void placeCollision() {
        RectangularMap map = new RectangularMap(5, 5);
        Animal animal1 = new Animal(new Vector2d(2, 2));
        Animal animal2 = new Animal(new Vector2d(2, 2));
        map.place(animal1);
        try {
            map.place(animal2);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("(2,2)"));
        }
    }

    @Test
    public void placeOutOfBounds() {
        RectangularMap map = new RectangularMap(5, 5);
        Animal animal = new Animal(new Vector2d(6, 6));
        try {
            map.place(animal);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("(6,6)"));
        }
    }

    @Test
    public void occupiedAndObjectAt() {
        RectangularMap map = new RectangularMap(5, 5);
        Vector2d position = new Vector2d(1, 1);
        assertFalse(map.isOccupied(position));
        assertNull(map.objectAt(position));

        Animal animal = new Animal(position);
        map.place(animal);

        assertTrue(map.isOccupied(position));
        assertEquals(animal, map.objectAt(position));
    }

    @Test
    public void moveAnimal() {
        RectangularMap map = new RectangularMap(5, 5);
        Animal animal = new Animal(new Vector2d(2, 2));
        map.place(animal);

        map.move(animal, MoveDirection.FORWARD);

        assertFalse(map.isOccupied(new Vector2d(2, 2)));
        assertTrue(map.isOccupied(new Vector2d(2, 3)));
        assertEquals(animal, map.objectAt(new Vector2d(2, 3)));
    }

    @Test
    public void moveCollision() {
        RectangularMap map = new RectangularMap(5, 5);
        Animal animal1 = new Animal(new Vector2d(2, 2));
        Animal animal2 = new Animal(new Vector2d(2, 3));
        map.place(animal1);
        map.place(animal2);

        map.move(animal1, MoveDirection.FORWARD);

        assertTrue(animal1.isAt(new Vector2d(2, 2)));
        assertTrue(animal2.isAt(new Vector2d(2, 3)));
    }

    @Test
    public void moveOutOfBounds() {
        RectangularMap map = new RectangularMap(5, 5);
        Animal animal = new Animal(new Vector2d(0, 4));
        map.place(animal);

        map.move(animal, MoveDirection.FORWARD);

        assertTrue(animal.isAt(new Vector2d(0, 4)));
    }

    @Test
    public void rotateInPlace() {
        RectangularMap map = new RectangularMap(5, 5);
        Animal animal = new Animal(new Vector2d(2, 2));
        map.place(animal);

        map.move(animal, MoveDirection.RIGHT);

        assertEquals(MapDirection.EAST, animal.getDirection());
        assertTrue(map.isOccupied(new Vector2d(2, 2)));
        assertEquals(animal, map.objectAt(new Vector2d(2, 2)));
    }

    @Test
    public void getElements() {
        RectangularMap map = new RectangularMap(5, 5);
        assertTrue(map.getElements().isEmpty());

        Animal animal1 = new Animal(new Vector2d(1, 1));
        Animal animal2 = new Animal(new Vector2d(3, 3));
        map.place(animal1);
        map.place(animal2);

        Collection<WorldElement> elements = map.getElements();
        assertEquals(2, elements.size());
        assertTrue(elements.contains(animal1));
        assertTrue(elements.contains(animal2));
    }
}

