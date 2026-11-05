package agh.ics.oop.model;
import java.lang.Math;
import java.util.Objects;
import java.util.Vector;

public class Vector2d {
    private final int x;
    private final int y;

    public Vector2d(int x, int y){
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public String toString(){
        String conversion =  "(" + x + "," + y + ")";
        return conversion;
    }

    public boolean precedes(Vector2d other){
        if(x <= other.x && y <= other.y)
            return true;
        return false;
    }

    public boolean follows(Vector2d other){
        if(x >= other.x && y >= other.y)
            return true;
        return false;
    }

    public Vector2d add(Vector2d other) {
        return new Vector2d(this.x + other.x, this.y + other.y);
    }

    public Vector2d subtract(Vector2d other) {
        return new Vector2d(this.x - other.x, this.y - other.y);
    }

    public Vector2d upperRight(Vector2d other){
        int greater_x = Math.max(x, other.x);
        int greater_y = Math.max(y, other.y);
        Vector2d newvec = new Vector2d(greater_x, greater_y);
        return newvec;
    }

    public Vector2d lowerLeft(Vector2d other){
        int smaller_x = Math.min(x, other.x);
        int smaller_y = Math.min(y, other.y);
        Vector2d newvec = new Vector2d(smaller_x, smaller_y);
        return newvec;
    }

    public Vector2d opposite(){
        Vector2d newvec =  new Vector2d(-x, -y);
        return newvec;
    }

    @Override
    public boolean equals(Object other){
        if(this == other)
            return true;
        if(other == null || getClass() != other.getClass()) //checking proper type
            return false;
        Vector2d newvec = (Vector2d)other;
        return x == newvec.x && y == newvec.y;
    }
    @Override
    public int hashCode(){
        return Objects.hash(x,y);
    }
}
