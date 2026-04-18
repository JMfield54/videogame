package com.unah.clases;

import javafx.scene.shape.Rectangle;

public class Animacion {
    private String nombre;
    private Rectangle[] coordenadasImagenes;
    private double duracion;

    public Animacion(String nombre, Rectangle[] coordenadasImagenes, double duracion) {
        this.nombre = nombre;
        this.coordenadasImagenes = coordenadasImagenes;
        this.duracion = duracion;
    }

    public Rectangle calcularFrame(double t) {
        int indice = (int) ((t % (coordenadasImagenes.length * duracion)) / duracion);
        return coordenadasImagenes[indice];
    }

    public Rectangle[] getCoordenadasImagenes() {
        return coordenadasImagenes;
    }
}