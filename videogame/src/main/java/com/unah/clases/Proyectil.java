package com.unah.clases;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class Proyectil {
    private int x, y;
    private int velocidad = 10;

    public Proyectil(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void mover() { this.y -= velocidad; }
    public int getY() { return y; }

    public void pintar(GraphicsContext g) {
        g.setFill(Color.YELLOW);
        g.fillOval(x, y, 10, 10);
    }

    public Rectangle obtenerRectangulo() {
        return new Rectangle(x, y, 10, 10);
    }
}