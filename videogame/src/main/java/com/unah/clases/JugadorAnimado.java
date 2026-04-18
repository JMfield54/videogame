package com.unah.clases;

import java.util.HashMap;
import com.unah.App;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class JugadorAnimado {
    private int x, y;
    private String indiceImagen;
    private int velocidad;
    private HashMap<String, Animacion> animaciones;
    private String animacionActual;
    private int xImagen, yImagen, anchoImagen, altoImagen;
    private boolean moviendose = false;
    private double vida = 1.0;

    public JugadorAnimado(int x, int y, String indiceImagen, int velocidad, String animacionActual) {
        this.x = x;
        this.y = y;
        this.indiceImagen = indiceImagen;
        this.velocidad = velocidad;
        this.animacionActual = animacionActual;
        inicializarAnimaciones();
    }

    private void inicializarAnimaciones() {
        animaciones = new HashMap<>();
        int anchoF = 72, altoF = 78, saltoX = 81;
        Rectangle[] caminar = {
            new Rectangle(5, 2, anchoF, altoF), new Rectangle(5+saltoX, 2, anchoF, altoF),
            new Rectangle(5+saltoX*2, 2, anchoF, altoF), new Rectangle(5+saltoX*3, 2, anchoF, altoF)
        };
        animaciones.put("caminar", new Animacion("caminar", caminar, 0.15));
        
        Rectangle[] atras = {
            new Rectangle(5, 2+81*3, anchoF, altoF), new Rectangle(5+saltoX, 2+81*3, anchoF, altoF),
            new Rectangle(5+saltoX*2, 2+81*3, anchoF, altoF), new Rectangle(5+saltoX*3, 2+81*3, anchoF, altoF)
        };
        animaciones.put("atras", new Animacion("atras", atras, 0.15));
    }

    public void actualizarAnimacion(double t) {
        Animacion anim = animaciones.get(animacionActual);
        Rectangle cuadro = moviendose ? anim.calcularFrame(t) : anim.getCoordenadasImagenes()[0];
        this.xImagen = (int) cuadro.getX(); this.yImagen = (int) cuadro.getY();
        this.anchoImagen = (int) cuadro.getWidth(); this.altoImagen = (int) cuadro.getHeight();
    }

    public void mover() {
        if (App.derecha && x < 630) x += velocidad;
        if (App.izquierda && x > 0) x -= velocidad;
        if (App.arriba && y > 0) y -= velocidad;
        if (App.abajo && y < 630) y += velocidad;
        
        moviendose = App.derecha || App.izquierda || App.arriba || App.abajo;
        if (App.arriba) animacionActual = "atras";
        else animacionActual = "caminar";
    }

    public void recibirDanio(double cant) { 
        // Limita la vida entre 0.0 y 1.0
        this.vida = Math.max(0, Math.min(1.0, vida - cant)); 
    }
    
    public double getVida() { return vida; }
    public int getX() { return x; }
    public int getY() { return y; }
    public Rectangle obtenerRectangulo() { return new Rectangle(x+15, y+10, 35, 45); }

    public void pintar(GraphicsContext g) {
        g.drawImage(App.imagenes.get(indiceImagen), xImagen, yImagen, anchoImagen, altoImagen, x, y, 64, 64);
        g.setFill(Color.RED); g.fillRect(x, y - 15, 64, 7);
        g.setFill(Color.LIME); g.fillRect(x, y - 15, 64 * vida, 7);
    }
}