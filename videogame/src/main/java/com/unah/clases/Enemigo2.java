package com.unah.clases;

import com.unah.App;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Enemigo2 extends Enemigo {

    public Enemigo2(int x, int y, String indiceImagen, int velocidad) {
        super(x, y, indiceImagen, velocidad);
        this.vida = 8.0; 
        this.vidaMaxima = 8.0;
        this.xImagen = 0;
        this.yImagen = 0;
        this.anchoImagen = 36;
        this.altoImagen = 32;
    }

    @Override
    public void pintar(GraphicsContext g) {
        if (App.imagenes.containsKey(indiceImagen)) {
            g.drawImage(App.imagenes.get(indiceImagen), 
                xImagen, yImagen, anchoImagen, altoImagen, 
                x, y, 80, 80);
        }
        
        // Barra de vida
        double anchoBarra = 60;
        double altoBarra = 6;
        g.setFill(Color.RED);
        g.fillRect(x + 10, y - 10, anchoBarra, altoBarra);
        g.setFill(Color.DARKVIOLET);
        g.fillRect(x + 10, y - 10, anchoBarra * (vida / vidaMaxima), altoBarra);
    }
}