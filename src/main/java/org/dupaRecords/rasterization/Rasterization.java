package org.dupaRecords.rasterization;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.PixelWriter;
import javafx.scene.paint.Color;
import org.dupaRecords.models.Point;
import org.dupaRecords.models.Polygon;

public class Rasterization {
    public static void drawPolygon(final GraphicsContext gc, final Polygon polygon) {
        final PixelWriter pixelWriter = gc.getPixelWriter();
        Point p1 = polygon.getP1();
        Point p2 = polygon.getP2();
        Point p3 = polygon.getP3();

        if (p1.getY() > p2.getY()) {
            Point temp = p1;
            p1 = p2;
            p2 = temp;
        }
        if (p2.getY() > p3.getY()) {
            Point temp = p2;
            p2 = p3;
            p3 = temp;
        }
        if (p1.getY() > p2.getY()) {
            Point temp = p1;
            p1 = p2;
            p2 = temp;
        }

        int x1 = p1.getX(), y1 = p1.getY();
        int x2 = p2.getX(), y2 = p2.getY();
        int x3 = p3.getX(), y3 = p3.getY();

        for (int y = y1; y <= y2; y++) {
            int ax = calculateX(x1, y1, x2, y2, y);
            int bx = calculateX(x1, y1, x3, y3, y);

            int xLeft = Math.min(ax, bx);
            int xRight = Math.max(ax, bx);

            for (int x = xLeft; x <= xRight; x++) {
                pixelWriter.setColor(x, y, interpolateColorAt(x, y, p1, p2, p3));
            }
        }


        for (int y = y2; y <= y3; y++) {
            int ax = calculateX(x2, y2, x3, y3, y);
            int bx = calculateX(x1, y1, x3, y3, y);

            int xLeft = Math.min(ax, bx);
            int xRight = Math.max(ax, bx);

            for (int x = xLeft; x <= xRight; x++) {
                pixelWriter.setColor(x, y, interpolateColorAt(x, y, p1, p2, p3));
            }
        }
    }

    private static int calculateX(int ax, int ay, int bx, int by, int y) {
        if (ay == by) {
            return ax;
        }
        return ax + (y - ay) * (bx - ax) / (by - ay);
    }

    private static Color interpolateColorAt (int x, int y, Point a, Point b, Point c) {
        double d = (a.getX() * b.getY() + b.getX() * c.getY() + c.getX() * a.getY())
                - (a.getX() * c.getY() + c.getX() * b.getY() + b.getX() * a.getY());

        double alpha = ((x * b.getY() + b.getX() * c.getY() + c.getX() * y)
                - (x * c.getY() + c.getX() * b.getY() + b.getX() * y))
                / d;
        double beta = ((a.getX() * y + x * c.getY() + c.getX() * a.getY())
                - (a.getX() * c.getY() + c.getX() * y + x * a.getY()))
                / d;
        double gamma = ((a.getX() * b.getY() + b.getX() * y + x * a.getY())
                - (a.getX() * y + x * b.getY() + b.getX() * a.getY()))
                / d;

        double red = alpha * a.getColor().getRed() + beta * b.getColor().getRed() + gamma * c.getColor().getRed();
        double green = alpha * a.getColor().getGreen() + beta * b.getColor().getGreen() + gamma * c.getColor().getGreen();
        double blue = alpha * a.getColor().getBlue() + beta * b.getColor().getBlue() + gamma * c.getColor().getBlue();

        red = Math.clamp(red, 0.0, 1.0);
        green = Math.clamp(green, 0.0, 1.0);
        blue = Math.clamp(blue, 0.0, 1.0);

        return new Color(red, green, blue, 1);
    }
}
