package agh.ics.oop;


import agh.ics.oop.model.MoveDirection;

public class OptionsParser {
   static MoveDirection[] dirParser(String[] args) {
      int size = 0;
      for(int i = 0; i < args.length; i++){
         if(args[i].equals("f") || args[i].equals("b") || args[i].equals("l") || args[i].equals("r")){
            size++;
         }
      }
      MoveDirection[] movedirections = new MoveDirection[size];
      int index = 0;
      for(int i = 0; i < args.length; i++){
         switch(args[i]){
            case "f" -> {
               movedirections[index] = MoveDirection.FORWARD;
               index++;
            }
            case "b" -> {
               movedirections[index] = MoveDirection.BACKWARD;
               index++;
            }
            case "l" -> {
               movedirections[index] = MoveDirection.LEFT;
               index++;
            }
            case "r" -> {
               movedirections[index] = MoveDirection.RIGHT;
               index++;
            }
         }
      }
      return movedirections;
   }
}
