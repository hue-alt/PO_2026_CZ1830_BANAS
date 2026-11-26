package agh.ics.oop;

import agh.ics.oop.model.Animal;
import agh.ics.oop.model.GrassField;
import agh.ics.oop.model.MapDirection;
import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.RectangularMap;
import agh.ics.oop.model.Vector2d;
import agh.ics.oop.model.WorldMap;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class SimulationTest {

    @Test
    public void animalOrientation() throws UnsupportedParameterException {
        String[] input = { "r", "r", "l" };
        List<MoveDirection> moves = OptionsParser.dirParser(input);
        List<Vector2d> positions = List.of(new Vector2d(2, 2));
        WorldMap map = new RectangularMap(5, 5);
        Simulation simulation = new Simulation(positions, moves, map);
        simulation.run();

        Animal animal = simulation.getAnimals().get(0);
        MapDirection correctDirection = MapDirection.EAST;
        assertEquals(correctDirection, animal.getDirection());
    }

    @Test
    public void animalMovement() throws UnsupportedParameterException {
        String[] input = { "f", "b", "r", "l" };
        List<MoveDirection> moves = OptionsParser.dirParser(input);
        List<Vector2d> positions = List.of(new Vector2d(2, 2), new Vector2d(3, 4));
        WorldMap map = new RectangularMap(5, 5);
        Simulation simulation = new Simulation(positions, moves, map);
        simulation.run();
        Animal animal0 = simulation.getAnimals().get(0);
        Animal animal1 = simulation.getAnimals().get(1);

        assertTrue(animal0.isAt(new Vector2d(2, 3)));
        assertTrue(animal1.isAt(new Vector2d(3, 3)));
    }

    @Test
    public void animalDoesNotLeaveMap() throws UnsupportedParameterException {
        String[] input = { "f", "f", "f", "r", "f", "f", "f" };
        List<MoveDirection> moves = OptionsParser.dirParser(input);
        List<Vector2d> positions = List.of(new Vector2d(4, 3));
        WorldMap map = new RectangularMap(5, 5);
        Simulation simulation = new Simulation(positions, moves, map);
        simulation.run();
        Animal animal = simulation.getAnimals().get(0);
        Vector2d correctPosition = new Vector2d(4, 4);
        assertTrue(animal.isAt(correctPosition));
    }

    @Test
    public void animalMapLowerBounds() throws UnsupportedParameterException {
        String[] input = { "b", "b", "l", "f", "f" };
        List<MoveDirection> moves = OptionsParser.dirParser(input);
        List<Vector2d> positions = List.of(new Vector2d(1, 1));
        WorldMap map = new RectangularMap(5, 5);
        Simulation simulation = new Simulation(positions, moves, map);
        simulation.run();
        Animal animal = simulation.getAnimals().get(0);
        Vector2d correctPosition = new Vector2d(0, 0);
        assertTrue(animal.isAt(correctPosition));
    }

    @Test
    public void inputCheck() {
        String[] input = { "f", "x", "123", "f", "xyz", "r" };
        try {
            OptionsParser.dirParser(input);
            fail("Expected UnsupportedParameterException");
        } catch (UnsupportedParameterException e) {
            assertEquals("Unsupported parameter: x", e.getMessage());
        }
    }

    @Test
    public void fullSimulation() throws UnsupportedParameterException {
        String[] input = { "f", "b", "r", "l", "f", "f", "r", "r", "f", "f", "f", "f", "f", "f", "f", "f" };
        List<MoveDirection> moves = OptionsParser.dirParser(input);
        List<Vector2d> positions = List.of(new Vector2d(2, 2), new Vector2d(3, 4));
        WorldMap map = new RectangularMap(5, 5);
        Simulation simulation = new Simulation(positions, moves, map);
        simulation.run();

        Animal animal0 = simulation.getAnimals().get(0);
        Animal animal1 = simulation.getAnimals().get(1);

        assertTrue(animal0.isAt(new Vector2d(2, 0)));
        assertEquals(MapDirection.SOUTH, animal0.getDirection());
        assertTrue(animal1.isAt(new Vector2d(3, 4)));
        assertEquals(MapDirection.NORTH, animal1.getDirection());
    }

    @Test
    public void grassFieldSimulation() throws UnsupportedParameterException {
        String[] input = { "f", "b", "r", "l", "f", "f", "r", "r", "f", "f", "f", "f", "f", "f", "f", "f" };
        List<MoveDirection> moves = OptionsParser.dirParser(input);
        List<Vector2d> positions = List.of(new Vector2d(2, 2), new Vector2d(3, 4));
        WorldMap map = new GrassField(10);
        Simulation simulation = new Simulation(positions, moves, map);
        simulation.run();

        Animal animal0 = simulation.getAnimals().get(0);
        Animal animal1 = simulation.getAnimals().get(1);

        assertTrue(animal0.isAt(new Vector2d(2, -1)));
        assertEquals(MapDirection.SOUTH, animal0.getDirection());
        assertTrue(animal1.isAt(new Vector2d(3, 7)));
        assertEquals(MapDirection.NORTH, animal1.getDirection());
    }
}
