package agh.ics.oop;
import agh.ics.oop.model.MoveDirection;


import java.util.ArrayList;


public class OptionsParser {
   public static ArrayList<MoveDirection> dirParser(String[] args) throws UnsupportedParameterException {
      ArrayList<MoveDirection> movedirections = new ArrayList<MoveDirection>(args.length);
      for(int i = 0; i < args.length; i++){
         switch(args[i]){
            case "f" -> {
               movedirections.add(MoveDirection.FORWARD);
            }
            case "b" -> {
               movedirections.add(MoveDirection.BACKWARD);
            }
            case "l" -> {
               movedirections.add(MoveDirection.LEFT);
            }
            case "r" -> {
               movedirections.add(MoveDirection.RIGHT);
            }
            default -> {
               throw new UnsupportedParameterException(args[i]);
            }
         }
      }
      return movedirections;
   }
}
