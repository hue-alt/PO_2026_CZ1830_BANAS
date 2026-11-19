package agh.ics.oop.model.util;

import agh.ics.oop.model.Vector2d;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class RandomPositionGeneratorTest {

    @Test
    public void generatesExactCount() {
        RandomPositionGenerator generator = new RandomPositionGenerator(10, 10, 10);
        Set<Vector2d> generated = new HashSet<>();

        for (Vector2d position : generator) {
            generated.add(position);
        }

        assertEquals(10, generated.size());
    }

    @Test
    public void generatesUniquePositionsWithinBounds() {
        RandomPositionGenerator generator = new RandomPositionGenerator(5, 5, 25);
        Set<Vector2d> generated = new HashSet<>();

        for (Vector2d position : generator) {
            assertTrue(position.follows(new Vector2d(0, 0)));
            assertTrue(position.precedes(new Vector2d(4, 4)));
            assertTrue(generated.add(position));
        }

        assertEquals(25, generated.size());
    }

    @Test
    public void emptyGenerator() {
        RandomPositionGenerator generator = new RandomPositionGenerator(5, 5, 0);
        Iterator<Vector2d> iterator = generator.iterator();

        assertFalse(iterator.hasNext());
        assertNull(iterator.next());
    }
}
