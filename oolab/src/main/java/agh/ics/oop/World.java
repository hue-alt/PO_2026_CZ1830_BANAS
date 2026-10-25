package agh.ics.oop;
import agh.ics.oop.model.MapDirection;
import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.Vector2d;
public class World {
    static void run(MoveDirection[] array){
        for(int i = 0; i < array.length; i++){
            String message = switch(array[i]){
                case FORWARD -> "Zwierzak idzie do przodu";
                case BACKWARD -> "Zwierzak idzie do tylu";
                case LEFT ->  "Zwierzak idzie w lewo";
                case RIGHT -> "Zwierzak idzie w prawo";
            };
            System.out.println(message);
        }
    }
    static void main(String[] args) {
        MoveDirection[] array = OptionsParser.dirParser(args);
        System.out.println("Start");
        run(array);
        System.out.println("Stop");


        Vector2d position1 = new Vector2d(1,2);
        System.out.println(position1);
        Vector2d position2 = new Vector2d(-2,1);
        System.out.println(position2);
        System.out.println(position1.add(position2));


        for(MapDirection dir : MapDirection.values()){
            System.out.println(dir.toStr());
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
    }
}

