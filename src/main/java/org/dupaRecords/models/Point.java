package org.dupaRecords.models;

import javafx.scene.paint.Color;

public class Point {
    private final double x;
    private final double y;
    private final Color color;

    public Point (double x, double y, Color color) {
        this.x = x;
        this.y = y;
        this.color = color;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public Color getColor() {
        return color;
    }
}
