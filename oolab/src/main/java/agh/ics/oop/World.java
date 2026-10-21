package agh.ics.oop;
import agh.ics.oop.model.MoveDirection;

public class World {
    static void run(MoveDirection[] array){
        /*
        for(int i = 0; i < array.length; i++){
            System.out.println(array[i]);
        }
        */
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
    }
}

