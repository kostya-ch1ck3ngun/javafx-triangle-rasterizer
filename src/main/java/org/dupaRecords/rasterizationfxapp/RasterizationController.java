package org.dupaRecords.rasterizationfxapp;


import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import org.dupaRecords.models.Point;
import org.dupaRecords.models.Polygon;
import org.dupaRecords.rasterization.Rasterization;

import java.util.ArrayList;
import java.util.List;

public class RasterizationController {
    private final List<Point> points = new ArrayList<>();
    private final List<Polygon> polygons = new ArrayList<>();

    @FXML
    AnchorPane anchorPane;
    @FXML
    private Canvas canvas;
    private GraphicsContext graphicsContext;

    @FXML
    private void initialize() {
        anchorPane.prefWidthProperty().addListener((ov, oldValue, newValue) -> canvas.setWidth(newValue.doubleValue()));
        anchorPane.prefHeightProperty().addListener((ov, oldValue, newValue) -> canvas.setHeight(newValue.doubleValue()));

        graphicsContext = canvas.getGraphicsContext2D();

        Rasterization.drawPolygon(graphicsContext, new Polygon(new Point(250, 25, Color.RED),
                new Point(25, 500, Color.GREEN),
                new Point(500, 500, Color.BLUE)));

        canvas.setOnMouseClicked(event -> {
            if (event.getButton() == MouseButton.PRIMARY) {
                points.add(
                        new Point(
                                (int) event.getX(),
                                (int) event.getY(),
                                new Color(
                                        Math.random(),
                                        Math.random(),
                                        Math.random(),
                                        1
                                )
                        )
                );

                graphicsContext.fillOval(event.getX() - 2, event.getY() - 2, 4, 4);

                if (points.size() == 3) {
                    polygons.add(
                            new Polygon(
                                    points.getFirst(),
                                    points.get(1),
                                    points.getLast()
                            ));
                    points.clear();
                    clearCanvas();
                    drawPolygons();
                }
            } else if (event.getButton() == MouseButton.SECONDARY) {
                points.clear();
                polygons.clear();
                clearCanvas();
            }
        });
    }

    private void drawPolygons () {
        for (Polygon polygon : polygons) {
            Rasterization.drawPolygon(graphicsContext, polygon);
        }
    }

    private void clearCanvas() {
        graphicsContext.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
    }
}