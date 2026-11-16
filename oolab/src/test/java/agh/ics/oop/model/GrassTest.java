package agh.ics.oop.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GrassTest {

    @Test
    public void getPosition() {
        Vector2d position = new Vector2d(3, 4);
        Grass grass = new Grass(position);

        assertEquals(position, grass.getPosition());
    }

    @Test
    public void isAtPosition() {
        Grass grass = new Grass(new Vector2d(2, 5));

        assertTrue(grass.isAt(new Vector2d(2, 5)));
        assertFalse(grass.isAt(new Vector2d(2, 4)));
    }

    @Test
    public void toStringSymbol() {
        Grass grass = new Grass(new Vector2d(0, 0));

        assertEquals("*", grass.toString());
    }
}

