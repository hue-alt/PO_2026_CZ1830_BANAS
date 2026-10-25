package agh.ics.oop.model;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class MapDirectionTest {
    @Test
    public void Clockwise(){
        MapDirection north = (MapDirection.NORTH).next();
        assertEquals(MapDirection.EAST, north);

        MapDirection east = (MapDirection.EAST).next();
        assertEquals(MapDirection.SOUTH, east);

        MapDirection south = (MapDirection.SOUTH).next();
        assertEquals(MapDirection.WEST, south);

        MapDirection west = (MapDirection.WEST).next();
        assertEquals(MapDirection.NORTH, west);

    }

    @Test
    public void Anticlockwise(){
        MapDirection north = (MapDirection.NORTH).previous();
        assertEquals(MapDirection.WEST, north);

        MapDirection west = (MapDirection.WEST).previous();
        assertEquals(MapDirection.SOUTH, west);

        MapDirection south = (MapDirection.SOUTH).previous();
        assertEquals(MapDirection.EAST, south);

        MapDirection east = (MapDirection.EAST).previous();
        assertEquals(MapDirection.NORTH, east);
    }
}