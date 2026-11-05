package agh.ics.oop.model;
import agh.ics.oop.OptionsParser;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
public class OptionsParserTest {
    @Test
    public void onlyValidDirections() {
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
        ArrayList<MoveDirection> output = OptionsParser.dirParser(input);
        //ArrayList<MoveDirection> correct = {MoveDirection.FORWARD, MoveDirection.BACKWARD, MoveDirection.LEFT, MoveDirection.RIGHT};
        ArrayList<MoveDirection> correct = new ArrayList<MoveDirection>();
        for(MoveDirection moves : MoveDirection.values()){
            correct.add(moves);
        }
        assertEquals(correct, output);
    }

    @Test
    public void invalidOnlyDirections() {
        String[] input = {"a", "x", "c", "d"};
        ArrayList<MoveDirection> output = OptionsParser.dirParser(input);
        ArrayList<MoveDirection> correct = new ArrayList<>();
        assertEquals(correct, output);
    }

    @Test
    public void emptyArray() {
        String[] input = {};
        ArrayList<MoveDirection> output = OptionsParser.dirParser(input);
        ArrayList<MoveDirection> correct = new ArrayList<>();
        assertEquals(correct, output);
    }
}