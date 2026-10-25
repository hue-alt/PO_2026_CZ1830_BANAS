package agh.ics.oop.model;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.junit.jupiter.api.Assertions.*;
public class Vector2dTest {
    @Test
    public void oppositeSign(){
        Vector2d input = new Vector2d(2, 3);
        Vector2d output = input.opposite();
        Vector2d correct = new Vector2d(-2, -3);
        assertEquals(correct, output);
    }

    @Test
    public void subtractVectors(){
        Vector2d first = new Vector2d(3, 2);
        Vector2d second = new Vector2d(2, 3);
        Vector2d output = first.subtract(second);
        Vector2d correct = new Vector2d(1, -1);
        assertEquals(correct, output);
    }

    @Test
    public void additionVectors(){
        Vector2d first = new Vector2d(3, 2);
        Vector2d second = new Vector2d(2, 3);
        Vector2d output = first.add(second);
        Vector2d correct = new Vector2d(5, 5);
        assertEquals(correct, output);
    }
    @Test
    public void equal() {
        Vector2d first = new Vector2d(2, 3);
        Vector2d second = new Vector2d(2, 3);
        Vector2d third = new Vector2d(2, 4);
        assertTrue(first.equals(second));
        assertFalse(first.equals(third));
        assertFalse(first.equals(null));
        assertFalse(first.equals("Incorrect type"));
    }

    @Test
    public void toStrn() {
        Vector2d input = new Vector2d(1, 2);
        assertEquals("(1,2)", input.toString());
    }

    @Test
    public void testPrecedes() {
        Vector2d first = new Vector2d(1, 2);
        Vector2d second = new Vector2d(3, 4);
        assertTrue(first.precedes(second));
        assertTrue(first.precedes(first));
        assertFalse(second.precedes(first));
    }

    @Test
    public void follows() {
        Vector2d first = new Vector2d(3, 4);
        Vector2d second = new Vector2d(1, 2);
        assertTrue(first.follows(second));
        assertTrue(first.follows(first));
        assertFalse(second.follows(first));
    }

    @Test
    public void upRight() {
        Vector2d first = new Vector2d(1, 5);
        Vector2d second = new Vector2d(4, 2);
        Vector2d output = first.upperRight(second);
        Vector2d correct = new Vector2d(4, 5);
        assertEquals(correct, output);
    }

    @Test
    public void lowLeft() {
        Vector2d first = new Vector2d(1, 5);
        Vector2d second = new Vector2d(4, 2);
        Vector2d output = first.lowerLeft(second);
        Vector2d correct = new Vector2d(1, 2);
        assertEquals(correct, output);
    }
}