package com.unah.clases;

import com.unah.App;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.shape.Rectangle;

public class Item {
    private int x;
    private int y;
    private int ancho;
    private int alto;
    private String indiceImagen;
    private boolean capturado;

    public Item(int x, int y, int ancho, int alto, String indiceImagen) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.indiceImagen = indiceImagen;
    }
    
    public void pintar(GraphicsContext graficos) {
        if (!capturado && App.imagenes.containsKey(indiceImagen))
            graficos.drawImage(App.imagenes.get(indiceImagen), this.x, this.y, ancho, alto);
    }
    
    public Rectangle obtenerRectangulo() {
        return new Rectangle(this.x, this.y, ancho, alto);
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public void setY(int y) { this.y = y; }

    public boolean isCapturado() { return capturado; }
    public void setCapturado(boolean capturado) { this.capturado = capturado; }
}