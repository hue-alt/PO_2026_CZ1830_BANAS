package agh.ics.oop;
import agh.ics.oop.model.AbstractWorldMap;
import agh.ics.oop.model.Animal;
import agh.ics.oop.model.ConsoleMapDisplay;
import agh.ics.oop.model.GrassField;
import agh.ics.oop.model.MapDirection;
import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.RectangularMap;
import agh.ics.oop.model.Vector2d;

import java.util.ArrayList;
import java.util.List;


public class World {
    static void run(ArrayList<MoveDirection>array){
        for(int i = 0; i < array.size(); i++){
            String message = switch(array.get(i)){
                case FORWARD -> "Zwierzak idzie do przodu";
                case BACKWARD -> "Zwierzak idzie do tylu";
                case LEFT ->  "Zwierzak idzie w lewo";
                case RIGHT -> "Zwierzak idzie w prawo";
            };
            System.out.println(message);
        }
    }
    static void main(String[] args) {
        try {
            ArrayList<MoveDirection> array = OptionsParser.dirParser(args);
            System.out.println("Start");
            run(array);
            System.out.println("Stop");


            Vector2d position1 = new Vector2d(1,2);
            System.out.println(position1);
            Vector2d position2 = new Vector2d(-2,1);
            System.out.println(position2);
            System.out.println(position1.add(position2));


            for(MapDirection dir : MapDirection.values()){
                System.out.println(dir.toString());
            }

            for(MapDirection dir : MapDirection.values()){
                System.out.println(dir.next());
            }

            for(MapDirection dir : MapDirection.values()){
                System.out.println(dir.previous());
            }

            for(MapDirection dir : MapDirection.values()){
                System.out.println(dir.toUnitVector());
            }

            Animal test = new Animal();
            System.out.println(test);

            List<MoveDirection> directions = OptionsParser.dirParser(args);
            List<Vector2d> positions = List.of(new Vector2d(2,2), new Vector2d(3,4));
            ConsoleMapDisplay display = new ConsoleMapDisplay();
            List<Simulation> simulations = new ArrayList<>();

            for (int i = 0; i < 1000; i++) {
                AbstractWorldMap map;
                if (i % 2 == 0) {
                    map = new RectangularMap(5, 5);
                } else {
                    map = new GrassField(10);
                }
                map.addObserver(display);
                simulations.add(new Simulation(positions, directions, map));
            }

            SimulationEngine engine = new SimulationEngine(simulations);
            engine.runAsyncInThreadPool();
            engine.awaitSimulationsEnd();
        } catch (UnsupportedParameterException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("System finished working");
    }
}
