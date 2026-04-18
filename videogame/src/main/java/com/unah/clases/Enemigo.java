package com.unah.clases;

import com.unah.App;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class Enemigo {
    protected int x, y, velocidad;
    protected String indiceImagen;
    
    // Variables para recortar la imagen 
    protected int xImagen, yImagen, anchoImagen, altoImagen;
    
    // Variables de vida
    protected double vida = 3.0;
    protected double vidaMaxima = 3.0;

    public Enemigo(int x, int y, String indiceImagen, int velocidad) {
        this.x = x;
        this.y = y;
        this.indiceImagen = indiceImagen;
        this.velocidad = velocidad;
        this.xImagen = 5;       
        this.yImagen = 5;       
        this.anchoImagen = 62;  
        this.altoImagen = 70;   
    }

    // Getters necesarios (para App.java y EnemigoMecha.java)
    public int getX() { return x; }
    public int getY() { return y; }
    public double getVida() { return vida; }
    
    // Métodos de vida
    public void recibirDanio(double cant) {
        this.vida = Math.max(0, vida - cant);
    }
    
    public boolean estaVivo() {
        return vida > 0;
    }

    public void mover(int targetX, int targetY) {
        // Movimiento básico hacia abajo
        this.y += velocidad;
    }

    public void pintar(GraphicsContext g) {
        // Verificamos que la imagen esté cargada
        if (App.imagenes.containsKey(indiceImagen)) {
            // Pintamos la imagen recortada 
            g.drawImage(App.imagenes.get(indiceImagen), 
                xImagen, yImagen, anchoImagen, altoImagen, 
                x, y, 64, 64);                            
        }
        
        // Dibujar barra de vida
        double anchoBarra = 50;
        double altoBarra = 6;
        double xBarra = x + 7;
        double yBarra = y - 10;
        
        // Fondo rojo
        g.setFill(Color.RED);
        g.fillRect(xBarra, yBarra, anchoBarra, altoBarra);
        
        
        g.setFill(Color.DARKVIOLET);
        g.fillRect(xBarra, yBarra, anchoBarra * (vida / vidaMaxima), altoBarra);
    }

    public Rectangle obtenerRectangulo() {

        return new Rectangle(x + 10, y + 10, 44, 54);
    }
}