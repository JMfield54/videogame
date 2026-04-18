package com.unah.clases;

public class EnemigoMecha extends Enemigo {
    public EnemigoMecha(int x, int y, String indiceImagen, int velocidad) {
        super(x, y, indiceImagen, velocidad);
    }

    @Override
    public void mover(int targetX, int targetY) {
        double dx = targetX - this.x;
        double dy = targetY - this.y;
        double distancia = Math.sqrt(dx * dx + dy * dy);
        if (distancia > 5) {
            this.x += (dx / distancia) * this.velocidad;
            this.y += (dy / distancia) * this.velocidad;
        }
    }
}