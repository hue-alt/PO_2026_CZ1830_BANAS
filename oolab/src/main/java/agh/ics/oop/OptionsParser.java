package agh.ics.oop;
import agh.ics.oop.model.MoveDirection;
import java.util.Arrays;
public class OptionsParser {
   public static MoveDirection[] dirParser(String[] args) {
      MoveDirection[] movedirections = new MoveDirection[args.length];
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
      return Arrays.copyOfRange(movedirections, 0, index);
   }
}