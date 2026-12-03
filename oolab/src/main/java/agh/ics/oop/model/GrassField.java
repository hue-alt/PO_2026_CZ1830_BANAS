package agh.ics.oop.model;

import agh.ics.oop.model.util.RandomPositionGenerator;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class GrassField extends AbstractWorldMap {
    private final Map<Vector2d, Grass> grasses = new HashMap<>();

    public GrassField(int grassCount) {
        super(UUID.randomUUID());
        int maxBound = (int) Math.sqrt(grassCount * 10);
        RandomPositionGenerator randomPositionGenerator = new RandomPositionGenerator(maxBound, maxBound, grassCount);
        for (Vector2d grassPosition : randomPositionGenerator) {
            grasses.put(grassPosition, new Grass(grassPosition));
        }
    }

    @Override
    public WorldElement objectAt(Vector2d position) {
        WorldElement element = super.objectAt(position);
        if (element != null) {
            return element;
        }
        return grasses.get(position);
    }

    @Override
    public Collection<WorldElement> getElements() {
        Collection<WorldElement> elements = super.getElements();
        elements.addAll(grasses.values());
        return elements;
    }

    @Override
    public Boundary getCurrentBounds() {
        Collection<WorldElement> elements = getElements();
        if (elements.isEmpty()) {
            return new Boundary(new Vector2d(0, 0), new Vector2d(0, 0));
        }

        Vector2d lowerLeft = null;
        Vector2d upperRight = null;
        for (WorldElement element : elements) {
            Vector2d position = element.getPosition();
            if (lowerLeft == null) {
                lowerLeft = position;
                upperRight = position;
            } else {
                lowerLeft = lowerLeft.lowerLeft(position);
                upperRight = upperRight.upperRight(position);
            }
        }
        return new Boundary(lowerLeft, upperRight);
    }
}

