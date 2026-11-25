package agh.ics.oop.model;
import agh.ics.oop.OptionsParser;
import agh.ics.oop.UnsupportedParameterException;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
public class OptionsParserTest {
    @Test
    public void onlyValidDirections() throws UnsupportedParameterException {
        String[] input = {"f", "b", "l", "r"};
        ArrayList<MoveDirection>output = OptionsParser.dirParser(input);
        //ArrayList<MoveDirection>correct = {MoveDirection.FORWARD, MoveDirection.BACKWARD, MoveDirection.LEFT, MoveDirection.RIGHT};
        ArrayList<MoveDirection> correct = new ArrayList<MoveDirection>();
        for(MoveDirection moves : MoveDirection.values()){
            correct.add(moves);
        }
        assertEquals(correct, output);
    }

    @Test
    public void mixedDirections() {
        String[] input = {"f", "x", "b", "a", "l", "p", "r"};
        try {
            OptionsParser.dirParser(input);
            fail("Expected UnsupportedParameterException");
        } catch (UnsupportedParameterException e) {
            assertEquals("Unsupported parameter: x", e.getMessage());
        }
    }

    @Test
    public void invalidOnlyDirections() {
        String[] input = {"a", "x", "c", "d"};
        try {
            OptionsParser.dirParser(input);
            fail("Expected UnsupportedParameterException");
        } catch (UnsupportedParameterException e) {
            assertEquals("Unsupported parameter: a", e.getMessage());
        }
    }

    @Test
    public void emptyArray() throws UnsupportedParameterException {
        String[] input = {};
        ArrayList<MoveDirection> output = OptionsParser.dirParser(input);
        ArrayList<MoveDirection> correct = new ArrayList<>();
        assertEquals(correct, output);
    }
}
