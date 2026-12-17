package agh.ics.oop.presenter;

import agh.ics.oop.OptionsParser;
import agh.ics.oop.Simulation;
import agh.ics.oop.SimulationEngine;
import agh.ics.oop.UnsupportedParameterException;
import agh.ics.oop.model.Boundary;
import agh.ics.oop.model.MapChangeListener;
import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.Vector2d;
import agh.ics.oop.model.WorldElement;
import agh.ics.oop.model.WorldMap;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.geometry.VPos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

import java.util.List;

public class SimulationPresenter implements MapChangeListener {
    private static final int CELL_WIDTH = 40;
    private static final int CELL_HEIGHT = 40;
    private static final int BORDER_WIDTH = 2;
    private static final double BORDER_OFFSET = BORDER_WIDTH / 2.0;

    private WorldMap map;

    @FXML
    private TextField movesTextField;

    @FXML
    private Label moveInfoLabel;

    @FXML
    private Canvas mapGrid;

    public void setWorldMap(WorldMap map) {
        this.map = map;
    }

    public void drawMap() {
        Boundary bounds = map.getCurrentBounds();
        int minX = bounds.lowerLeft().getX();
        int maxX = bounds.upperRight().getX();
        int minY = bounds.lowerLeft().getY();
        int maxY = bounds.upperRight().getY();
        int columns = maxX - minX + 2;
        int rows = maxY - minY + 2;
        mapGrid.setWidth(columns * CELL_WIDTH + BORDER_WIDTH);
        mapGrid.setHeight(rows * CELL_HEIGHT + BORDER_WIDTH);
        clearGrid();
        GraphicsContext graphics = mapGrid.getGraphicsContext2D();
        graphics.setStroke(Color.BLACK);
        graphics.setLineWidth(BORDER_WIDTH);
        for (int x = 0; x < mapGrid.getWidth() + 1; x += CELL_WIDTH) {
            graphics.strokeLine(x + BORDER_OFFSET, 0, x + BORDER_OFFSET, mapGrid.getHeight());
        }
        for (int y = 0; y < mapGrid.getHeight() + 1; y += CELL_HEIGHT) {
            graphics.strokeLine(0, y + BORDER_OFFSET, mapGrid.getWidth(), y + BORDER_OFFSET);
        }

        configureFont(graphics, 16, Color.BLACK);
        drawCellText(graphics, "y/x", 0, 0);
        for (int x = minX; x <= maxX; x++) {
            drawCellText(graphics, String.valueOf(x), x - minX + 1, 0);
        }
        for (int y = minY; y <= maxY; y++) {
            drawCellText(graphics, String.valueOf(y), 0, maxY - y + 1);
        }

        configureFont(graphics, 20, Color.RED);
        for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
                WorldElement element = map.objectAt(new Vector2d(x, y));
                if (element != null) {
                    drawCellText(graphics, element.toString(), x - minX + 1, maxY - y + 1);
                }
            }
        }
    }

    private void drawCellText(GraphicsContext graphics, String text, int col, int row) {
        double centerX = col * CELL_WIDTH + BORDER_OFFSET + CELL_WIDTH / 2.0;
        double centerY = row * CELL_HEIGHT + BORDER_OFFSET + CELL_HEIGHT / 2.0;
        graphics.fillText(text, centerX, centerY);
    }

    private void clearGrid() {
        GraphicsContext graphics = mapGrid.getGraphicsContext2D();
        graphics.setFill(Color.WHITE);
        graphics.fillRect(0, 0, mapGrid.getWidth(), mapGrid.getHeight());
    }

    private void configureFont(GraphicsContext graphics, int size, Color black) {
        graphics.setTextAlign(TextAlignment.CENTER);
        graphics.setTextBaseline(VPos.CENTER);
        graphics.setFont(new Font("Arial", size));
        graphics.setFill(black);
    }

    @Override
    public void mapChanged(WorldMap worldMap, String message) {
        Platform.runLater(() -> {
            drawMap();
            moveInfoLabel.setText(message);
        });
    }

    @FXML
    private void onSimulationStartClicked() {
        String[] args = new String[0];
        try {
            List<MoveDirection> directions = OptionsParser.dirParser(args);
            List<Vector2d> positions = List.of(new Vector2d(2, 2), new Vector2d(3, 4));
            Simulation simulation = new Simulation(positions, directions, map);
            SimulationEngine engine = new SimulationEngine(List.of(simulation));
            engine.runAsync();
        } catch (UnsupportedParameterException e) {
            moveInfoLabel.setText(e.getMessage());
        }
    }
}
