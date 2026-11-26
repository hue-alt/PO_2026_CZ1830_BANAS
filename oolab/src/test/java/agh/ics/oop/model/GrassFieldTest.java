package agh.ics.oop.model;

import org.junit.jupiter.api.Test;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class GrassFieldTest {

    @Test
    public void grassPlacementAndBounds() {
        GrassField map = new GrassField(10);
        Collection<WorldElement> elements = map.getElements();

        assertEquals(10, elements.size());
        Set<Vector2d> positions = new HashSet<>();
        for (WorldElement element : elements) {
            assertTrue(element instanceof Grass);
            Vector2d position = element.getPosition();
            assertTrue(position.follows(new Vector2d(0, 0)));
            assertTrue(position.precedes(new Vector2d(10, 10)));
            assertTrue(positions.add(position));
        }
    }

    @Test
    public void canMoveToEmptyAndGrass() {
        GrassField map = new GrassField(10);

        assertTrue(map.canMoveTo(new Vector2d(-100, -100)));
        assertTrue(map.canMoveTo(new Vector2d(100, 100)));

        for (WorldElement element : map.getElements()) {
            assertTrue(map.canMoveTo(element.getPosition()));
        }
    }

    @Test
    public void canMoveToOccupiedByAnimal() {
        GrassField map = new GrassField(10);
        Vector2d position = new Vector2d(2, 2);
        Animal animal = new Animal(position);

        map.place(animal);
        assertFalse(map.canMoveTo(position));
    }

    @Test
    public void placeAnimal() {
        GrassField map = new GrassField(10);
        Vector2d grassPosition = map.getElements().iterator().next().getPosition();
        Animal animal = new Animal(grassPosition);

        map.place(animal);
        assertTrue(map.isOccupied(grassPosition));
        assertEquals(animal, map.objectAt(grassPosition));
    }

    @Test
    public void placeCollision() {
        GrassField map = new GrassField(10);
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
    public void isOccupiedAndObjectAt() {
        GrassField map = new GrassField(10);
        Vector2d emptyPosition = new Vector2d(-5, -5);

        assertFalse(map.isOccupied(emptyPosition));
        assertNull(map.objectAt(emptyPosition));

        Vector2d grassPosition = map.getElements().iterator().next().getPosition();
        assertTrue(map.isOccupied(grassPosition));
        assertTrue(map.objectAt(grassPosition) instanceof Grass);

        Animal animal = new Animal(grassPosition);
        map.place(animal);
        assertEquals(animal, map.objectAt(grassPosition));
    }

    @Test
    public void moveAnimal() {
        GrassField map = new GrassField(10);
        Vector2d startPosition = new Vector2d(2, 2);
        Animal animal = new Animal(startPosition);
        map.place(animal);

        map.move(animal, MoveDirection.FORWARD);

        assertTrue(animal.isAt(new Vector2d(2, 3)));
        assertEquals(animal, map.objectAt(new Vector2d(2, 3)));
    }

    @Test
    public void moveOutsideInitialArea() {
        GrassField map = new GrassField(10);
        Animal animal = new Animal(new Vector2d(0, 0));
        map.place(animal);

        map.move(animal, MoveDirection.BACKWARD);

        assertTrue(animal.isAt(new Vector2d(0, -1)));
        assertEquals(animal, map.objectAt(new Vector2d(0, -1)));
    }

    @Test
    public void moveCollision() {
        GrassField map = new GrassField(10);
        Animal animal1 = new Animal(new Vector2d(2, 2));
        Animal animal2 = new Animal(new Vector2d(2, 3));
        map.place(animal1);
        map.place(animal2);

        map.move(animal1, MoveDirection.FORWARD);

        assertTrue(animal1.isAt(new Vector2d(2, 2)));
        assertTrue(animal2.isAt(new Vector2d(2, 3)));
    }

    @Test
    public void getElements() {
        GrassField map = new GrassField(10);
        Animal animal1 = new Animal(new Vector2d(2, 2));
        Animal animal2 = new Animal(new Vector2d(3, 4));
        map.place(animal1);
        map.place(animal2);

        Collection<WorldElement> elements = map.getElements();

        assertEquals(12, elements.size());
        assertTrue(elements.contains(animal1));
        assertTrue(elements.contains(animal2));
    }

    @Test
    public void toStringDrawsElements() {
        GrassField map = new GrassField(5);
        Animal animal = new Animal(new Vector2d(-2, -2));
        map.place(animal);

        String drawnMap = map.toString();

        assertTrue(drawnMap.contains("^"));
        assertTrue(drawnMap.contains("*"));
    }
}

