package agh.ics.oop.model.util;

import agh.ics.oop.model.Vector2d;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class RandomPositionGenerator implements Iterable<Vector2d> {
    private final int maxWidth;
    private final int maxHeight;
    private final int count;

    public RandomPositionGenerator(int maxWidth, int maxHeight, int count) {
        this.maxWidth = maxWidth;
        this.maxHeight = maxHeight;
        this.count = count;
    }

    @Override
    public Iterator<Vector2d> iterator() {
        return new RandomPositionIterator();
    }

    private class RandomPositionIterator implements Iterator<Vector2d> {
        private final List<Vector2d> availablePositions = new ArrayList<>();
        private final Random random = new Random();
        private int remainingToGenerate = count;

        public RandomPositionIterator() {
            for (int x = 0; x < maxWidth; x++) {
                for (int y = 0; y < maxHeight; y++) {
                    availablePositions.add(new Vector2d(x, y));
                }
            }
        }

        @Override
        public boolean hasNext() {
            return remainingToGenerate > 0 && !availablePositions.isEmpty();
        }

        @Override
        public Vector2d next() {
            if (!hasNext()) {
                return null;
            }

            int randomIndex = random.nextInt(availablePositions.size());
            int lastIndex = availablePositions.size() - 1;

            Collections.swap(availablePositions, randomIndex, lastIndex);
            remainingToGenerate--;
            return availablePositions.remove(lastIndex);
        }
    }
}
