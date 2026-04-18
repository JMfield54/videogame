package com.unah;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import com.unah.clases.*;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class App extends Application {
    private GraphicsContext graficos;
    private JugadorAnimado jugador;
    private ArrayList<Tile> tiles;
    private ArrayList<Enemigo> enemigos;
    private ArrayList<Proyectil> proyectiles;
    private ArrayList<ProyectilEnemigo> balasEnemigas;
    private ArrayList<Item> items;
    
    public static HashMap<String, Image> imagenes;
    public static boolean derecha, izquierda, arriba, abajo, disparando;
    
    private double scrollY = 0;
    private long tiempoInicial = System.nanoTime();
    private double tiempoSpawn = 0;
    private Random rnd = new Random();

    private int bajasEnemigo1 = 0;
    private final int REQUISITO_BAJAS = 5;

    private int[][] mapa = {
    {0,  1,  2,  3,  4,  5,  6,  7,  8,  0}, 
    {9,  10, 11, 12, 13, 14, 15, 16, 17, 9}, 
    {18, 19, 20, 21, 22, 23, 24, 25, 26, 18}, 
    {27, 28, 29, 30, 31, 32, 33, 34, 35, 27}, 
    {36, 37, 38, 39, 40, 41, 42, 43, 44, 36}, 
    {45, 46, 47, 48, 49, 50, 51, 52, 53, 45}, 
    {54, 55, 56, 57, 58, 59, 60, 61, 62, 54}, 
    {0,  1,  2,  3,  4,  5,  6,  7,  8,  0}, 
    {9,  10, 11, 12, 13, 14,  15,  16,  17,  9}, 
    {18, 19, 20, 21, 22, 23,  24,  25,  26,  18}
};

    @Override
    public void start(Stage ventana) {
        Canvas canvas = new Canvas(700, 700);
        graficos = canvas.getGraphicsContext2D();
        imagenes = new HashMap<>();
        cargarImagenes();

        jugador = new JugadorAnimado(325, 550, "prota", 5, "caminar");
        tiles = new ArrayList<>();
        enemigos = new ArrayList<>();
        proyectiles = new ArrayList<>();
        balasEnemigas = new ArrayList<>();
        items = new ArrayList<>();

        for(int i=0; i<mapa.length; i++)
            for(int j=0; j<mapa[i].length; j++)
                tiles.add(new Tile(mapa[i][j], j*70, i*70, "tilemap"));

        Scene escena = new Scene(new Group(canvas));
        gestionarEventos(escena);
        ventana.setScene(escena);
        ventana.show();

        new AnimationTimer() {
            @Override
            public void handle(long nano) {
                double t = (nano - tiempoInicial) / 1_000_000_000.0;
                actualizar(t);
                pintar();
            }
        }.start();
    }

    private void cargarImagenes() {
        imagenes.put("tilemap", new Image(getClass().getResource("tilemap.png").toExternalForm()));
        imagenes.put("prota", new Image(getClass().getResource("prota.png").toExternalForm()));
        imagenes.put("enemigo1", new Image(getClass().getResource("enemigo1.png").toExternalForm()));
        imagenes.put("enemigo2", new Image(getClass().getResource("enemigo2.png").toExternalForm()));
        imagenes.put("item", new Image(getClass().getResource("item.png").toExternalForm()));
    }

    private void gestionarEventos(Scene s) {
        s.setOnKeyPressed(e -> {
            switch(e.getCode()) {
                case UP: arriba = true; break; case DOWN: abajo = true; break;
                case LEFT: izquierda = true; break; case RIGHT: derecha = true; break;
                case SPACE: disparando = true; break;
                default: break;
            }
        });
        s.setOnKeyReleased(e -> {
            switch(e.getCode()) {
                case UP: arriba = false; break; case DOWN: abajo = false; break;
                case LEFT: izquierda = false; break; case RIGHT: derecha = false; break;
                default: break;
            }
        });
    }

    private void actualizar(double t) {
        if (jugador.getVida() <= 0) return;

        jugador.mover();
        jugador.actualizarAnimacion(t);
        int velocidadScroll = arriba ? 5 : 1;
        scrollY += velocidadScroll;

        // Spawn
        if (t > tiempoSpawn) {
            if (bajasEnemigo1 >= REQUISITO_BAJAS && rnd.nextInt(10) > 6) {
                enemigos.add(new Enemigo2(rnd.nextInt(600), -100, "enemigo2", 1));
            } else {
                enemigos.add(new EnemigoMecha(rnd.nextInt(600), -100, "enemigo1", 2));
            }
            tiempoSpawn = t + 3.0;
        }

        if (disparando) {
            proyectiles.add(new Proyectil(jugador.getX() + 25, jugador.getY()));
            disparando = false;
        }

        // Proyectiles Jugador
        for (int i = 0; i < proyectiles.size(); i++) {
            proyectiles.get(i).mover();
            if (proyectiles.get(i).getY() < -50) proyectiles.remove(i--);
        }

        // Enemigos y Colisiones
        for (int i = 0; i < enemigos.size(); i++) {
            Enemigo e = enemigos.get(i);
            e.mover(jugador.getX(), jugador.getY());

            if (rnd.nextInt(200) < 2) 
                balasEnemigas.add(new ProyectilEnemigo(e.getX() + 20, e.getY() + 40));

            for (int j = 0; j < proyectiles.size(); j++) {
                if (proyectiles.get(j).obtenerRectangulo().getBoundsInLocal().intersects(e.obtenerRectangulo().getBoundsInLocal())) {
                    e.recibirDanio(1.0);
                    proyectiles.remove(j);
                    if (!e.estaVivo()) {
                        if (e instanceof Enemigo2) {
                            items.add(new Item(e.getX(), e.getY(), 30, 30, "item_vida"));
                        } else {
                            bajasEnemigo1++;
                        }
                        enemigos.remove(i--);
                    }
                    break;
                }
            }
        }

        // Balas Enemigas
        for (int i = 0; i < balasEnemigas.size(); i++) {
            ProyectilEnemigo be = balasEnemigas.get(i);
            be.mover();
            if (be.obtenerRectangulo().getBoundsInLocal().intersects(jugador.obtenerRectangulo().getBoundsInLocal())) {
                jugador.recibirDanio(0.08);
                balasEnemigas.remove(i--);
            } else if (be.getY() > 700) {
                balasEnemigas.remove(i--);
            }
        }

        // Ítems (Movimiento con scroll y colisión)
        for (int i = 0; i < items.size(); i++) {
            Item it = items.get(i);
            it.setY(it.getY() + velocidadScroll);
            if (it.obtenerRectangulo().getBoundsInLocal().intersects(jugador.obtenerRectangulo().getBoundsInLocal())) {
                jugador.recibirDanio(-0.25); // Cura 25%
                items.remove(i--);
            } else if (it.getY() > 700) {
                items.remove(i--);
            }
        }
    }

    private void pintar() {
        graficos.setFill(Color.BLACK);
        graficos.fillRect(0, 0, 700, 700);

        int altoTotal = mapa.length * 70;
        for (Tile tile : tiles) {
            double yBase = (tile.getY() + scrollY) % altoTotal;
            tile.pintar(graficos, yBase);
            tile.pintar(graficos, yBase - altoTotal);
        }

        for (Item it : items) it.pintar(graficos);
        for (Proyectil p : proyectiles) p.pintar(graficos);
        for (ProyectilEnemigo b : balasEnemigas) b.pintar(graficos);
        for (Enemigo e : enemigos) e.pintar(graficos);
        jugador.pintar(graficos);

        if (jugador.getVida() <= 0) {
            graficos.setFill(Color.RED);
            graficos.setFont(new Font("System", 50));
            graficos.fillText("GAME OVER", 200, 350);
        }
    }

    public static void main(String[] args) { launch(args); }
}