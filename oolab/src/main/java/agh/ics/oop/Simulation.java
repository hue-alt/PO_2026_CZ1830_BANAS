package agh.ics.oop;

import agh.ics.oop.model.Animal;
import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.Vector2d;

import java.util.ArrayList;
import java.util.List;

public class Simulation {
    private List<MoveDirection> moves = new ArrayList<MoveDirection>();
    private List<Animal> animals = new ArrayList<Animal>();

    public List<Animal> getAnimals() {
        return animals;
    }

    public Simulation(List<Vector2d> initialPositions, List<MoveDirection> moves) {
        this.moves = moves;
        for (Vector2d position : initialPositions) {
            this.animals.add(new Animal(position));
        }
    }

    public void run() {
        for (int i = 0; i < moves.size(); i++) {
            MoveDirection currentMove = moves.get(i);
            int currentAnimal = i % animals.size();
            Animal animal = animals.get(currentAnimal);
            animal.move(currentMove);
            System.out.println("Zwierzę " + currentAnimal + " : " + animal);
        }
    }
}
