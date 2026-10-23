package org.dupaRecords.rasterization;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.PixelWriter;
import javafx.scene.paint.Color;
import org.dupaRecords.models.Polygon;

public class Rasterization {
    public static void drawPolygon(final GraphicsContext gc, final Polygon polygon) {
        final PixelWriter pixelWriter = gc.getPixelWriter();
        pixelWriter.setColor(
                polygon.getP1().getX(),
                polygon.getP1().getY(),
                polygon.getP1().getColor()
        );
        pixelWriter.setColor(
                polygon.getP2().getX(),
                polygon.getP2().getY(),
                polygon.getP2().getColor()
        );
        pixelWriter.setColor(
                polygon.getP3().getX(),
                polygon.getP3().getY(),
                polygon.getP3().getColor()
        );
    }
}
