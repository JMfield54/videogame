package com.unah.clases;
import com.unah.App;
import javafx.scene.canvas.GraphicsContext;

public class Tile {
    private int x, y, anchoImagen, altoImagen, xImagen, yImagen;
    private String indiceImagen;

   public Tile(int tipoTile, int x, int y, String indiceImagen) {
    this.x = x;
    this.y = y;
    this.indiceImagen = indiceImagen;
    this.anchoImagen = 70; 
    this.altoImagen = 70;
    
    switch(tipoTile) {
    case 0:  this.xImagen = 0 * 70; this.yImagen = 0 * 70; break;
    case 1:  this.xImagen = 1 * 70; this.yImagen = 0 * 70; break;
    case 2:  this.xImagen = 2 * 70; this.yImagen = 0 * 70; break;
    case 3:  this.xImagen = 3 * 70; this.yImagen = 0 * 70; break;
    case 4:  this.xImagen = 4 * 70; this.yImagen = 0 * 70; break;
    case 5:  this.xImagen = 5 * 70; this.yImagen = 0 * 70; break;
    case 6:  this.xImagen = 6 * 70; this.yImagen = 0 * 70; break;
    case 7:  this.xImagen = 7 * 70; this.yImagen = 0 * 70; break;
    case 8:  this.xImagen = 8 * 70; this.yImagen = 0 * 70; break;
    case 9:  this.xImagen = 9 * 70; this.yImagen = 0 * 70; break;
    case 10: this.xImagen = 0 * 70; this.yImagen = 1 * 70; break;
    case 11: this.xImagen = 1 * 70; this.yImagen = 1 * 70; break;
    case 12: this.xImagen = 2 * 70; this.yImagen = 1 * 70; break;
    case 13: this.xImagen = 3 * 70; this.yImagen = 1 * 70; break;
    case 14: this.xImagen = 4 * 70; this.yImagen = 1 * 70; break;
    case 15: this.xImagen = 5 * 70; this.yImagen = 1 * 70; break;
    case 16: this.xImagen = 6 * 70; this.yImagen = 1 * 70; break;
    case 17: this.xImagen = 7 * 70; this.yImagen = 1 * 70; break;
    case 18: this.xImagen = 8 * 70; this.yImagen = 1 * 70; break;
    case 19: this.xImagen = 9 * 70; this.yImagen = 1 * 70; break;
    case 20: this.xImagen = 0 * 70; this.yImagen = 2 * 70; break;
    case 21: this.xImagen = 1 * 70; this.yImagen = 2 * 70; break;
    case 22: this.xImagen = 2 * 70; this.yImagen = 2 * 70; break;
    case 23: this.xImagen = 3 * 70; this.yImagen = 2 * 70; break;
    case 24: this.xImagen = 4 * 70; this.yImagen = 2 * 70; break;
    case 25: this.xImagen = 5 * 70; this.yImagen = 2 * 70; break;
    case 26: this.xImagen = 6 * 70; this.yImagen = 2 * 70; break;
    case 27: this.xImagen = 7 * 70; this.yImagen = 2 * 70; break;
    case 28: this.xImagen = 8 * 70; this.yImagen = 2 * 70; break;
    case 29: this.xImagen = 9 * 70; this.yImagen = 2 * 70; break;
    case 30: this.xImagen = 0 * 70; this.yImagen = 3 * 70; break;
    case 31: this.xImagen = 1 * 70; this.yImagen = 3 * 70; break;
    case 32: this.xImagen = 2 * 70; this.yImagen = 3 * 70; break;
    case 33: this.xImagen = 3 * 70; this.yImagen = 3 * 70; break;
    case 34: this.xImagen = 4 * 70; this.yImagen = 3 * 70; break;
    case 35: this.xImagen = 5 * 70; this.yImagen = 3 * 70; break;
    case 36: this.xImagen = 6 * 70; this.yImagen = 3 * 70; break;
    case 37: this.xImagen = 7 * 70; this.yImagen = 3 * 70; break;
    case 38: this.xImagen = 8 * 70; this.yImagen = 3 * 70; break;
    case 39: this.xImagen = 9 * 70; this.yImagen = 3 * 70; break;
    case 40: this.xImagen = 0 * 70; this.yImagen = 4 * 70; break;
    case 41: this.xImagen = 1 * 70; this.yImagen = 4 * 70; break;
    case 42: this.xImagen = 2 * 70; this.yImagen = 4 * 70; break;
    case 43: this.xImagen = 3 * 70; this.yImagen = 4 * 70; break;
    case 44: this.xImagen = 4 * 70; this.yImagen = 4 * 70; break;
    case 45: this.xImagen = 5 * 70; this.yImagen = 4 * 70; break;
    case 46: this.xImagen = 6 * 70; this.yImagen = 4 * 70; break;
    case 47: this.xImagen = 7 * 70; this.yImagen = 4 * 70; break;
    case 48: this.xImagen = 8 * 70; this.yImagen = 4 * 70; break;
    case 49: this.xImagen = 9 * 70; this.yImagen = 4 * 70; break;
    case 50: this.xImagen = 0 * 70; this.yImagen = 5 * 70; break;
    case 51: this.xImagen = 1 * 70; this.yImagen = 5 * 70; break;
    case 52: this.xImagen = 2 * 70; this.yImagen = 5 * 70; break;
    case 53: this.xImagen = 3 * 70; this.yImagen = 5 * 70; break;
    case 54: this.xImagen = 4 * 70; this.yImagen = 5 * 70; break;
    case 55: this.xImagen = 5 * 70; this.yImagen = 5 * 70; break;
    case 56: this.xImagen = 6 * 70; this.yImagen = 5 * 70; break;
    case 57: this.xImagen = 7 * 70; this.yImagen = 5 * 70; break;
    case 58: this.xImagen = 8 * 70; this.yImagen = 5 * 70; break;
    case 59: this.xImagen = 9 * 70; this.yImagen = 5 * 70; break;
    case 60: this.xImagen = 0 * 70; this.yImagen = 6 * 70; break;
    case 61: this.xImagen = 1 * 70; this.yImagen = 6 * 70; break;
    case 62: this.xImagen = 2 * 70; this.yImagen = 6 * 70; break;
    default: this.xImagen = 0; this.yImagen = 0; break;
}
}

 public void pintar(GraphicsContext graficos, double yActualizada) {
    graficos.drawImage(
        App.imagenes.get(this.indiceImagen), 
        this.xImagen, this.yImagen, this.anchoImagen, this.altoImagen, 
        this.x, yActualizada, 
        this.anchoImagen, this.altoImagen
    );
}
    
    public int getY() { return y; }
}