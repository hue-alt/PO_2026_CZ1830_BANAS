package agh.ics.oop.model;
import agh.ics.oop.OptionsParser;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class OptionsParserTest {
    @Test
    public void onlyValidDirections() {
        String[] input = {"f", "b", "l", "r"};
        MoveDirection[] output = OptionsParser.dirParser(input);
        MoveDirection[] correct = {MoveDirection.FORWARD, MoveDirection.BACKWARD, MoveDirection.LEFT, MoveDirection.RIGHT};
        assertArrayEquals(correct, output);
    }

    @Test
    public void mixedDirections() {
        String[] input = {"f", "x", "b", "a", "l", "p", "r"};
        MoveDirection[] output = OptionsParser.dirParser(input);
        MoveDirection[] correct = {MoveDirection.FORWARD, MoveDirection.BACKWARD, MoveDirection.LEFT, MoveDirection.RIGHT};
        assertArrayEquals(correct, output);
    }

    @Test
    public void invalidOnlyDirections() {
        String[] input = {"a", "x", "c", "d"};
        MoveDirection[] output = OptionsParser.dirParser(input);
        MoveDirection[] correct = {};
        assertArrayEquals(correct, output);
    }

    @Test
    public void emptyArray() {
        String[] input = {};
        MoveDirection[] output = OptionsParser.dirParser(input);
        MoveDirection[] correct = {};
        assertArrayEquals(correct, output);
    }
}