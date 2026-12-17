package agh.ics.oop;

import agh.ics.oop.model.Animal;
import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.Vector2d;
import agh.ics.oop.model.WorldMap;

import java.util.ArrayList;
import java.util.List;

public class Simulation implements Runnable {
    private final WorldMap map;
    private final List<MoveDirection> moves;
    private final List<Animal> animals = new ArrayList<>();

    public List<Animal> getAnimals() {
        return animals;
    }

    public Simulation(List<Vector2d> initialPositions, List<MoveDirection> moves, WorldMap map) {
        this.map = map;
        this.moves = moves;
        for (Vector2d position : initialPositions) {
            Animal animal = new Animal(position);
            try {
                this.map.place(animal);
                this.animals.add(animal);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    @Override
    public void run() {
        for (int i = 0; i < moves.size(); i++) {
            MoveDirection currentMove = moves.get(i);
            int currentAnimal = i % animals.size();
            Animal animal = animals.get(currentAnimal);
            map.move(animal, currentMove);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
