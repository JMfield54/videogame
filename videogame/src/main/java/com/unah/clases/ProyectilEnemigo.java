package com.unah.clases;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class ProyectilEnemigo {
    private double x, y;
    private int velocidad = 7;

    public ProyectilEnemigo(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void mover() { 
        this.y += velocidad; 
    }

    public double getY() { 
        return y; 
    }

    public Rectangle obtenerRectangulo() { 
        return new Rectangle(x, y, 10, 10); 
    }

    public void pintar(GraphicsContext g) {
        g.setFill(Color.DARKRED);
        g.fillOval(x, y, 10, 10);
    }
}