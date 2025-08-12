package com.balitechy.spacewar.main.core;

public class Player {

    private double x;
    private double y;
    private double velX;
    private double velY;

    public static final int WIDTH = 56;
    public static final int HEIGHT = 28;

    private final BulletController bullets;
    private final int arenaWidth;
    private final int arenaHeight;

    public Player(double x, double y, BulletController bullets, int arenaWidth, int arenaHeight) {
        this.x = x;
        this.y = y;
        this.bullets = bullets;
        this.arenaWidth = arenaWidth;
        this.arenaHeight = arenaHeight;
    }

    // getters usados por los renderers
    public double getX() { return x; }
    public double getY() { return y; }

    // control desde InputHandler/Game
    public void setVelX(double velX) { this.velX = velX; }
    public void setVelY(double velY) { this.velY = velY; }

    public void shoot() {
        Bullet b = new Bullet(x + (WIDTH / 2.0) - 5, y - 18);
        bullets.addBullet(b);
    }

    public void tick() {
        x += velX;
        y += velY;
        // límites del “arena”
        if (x < 0) x = 0;
        double maxX = arenaWidth - WIDTH;
        if (x > maxX) x = maxX;

        if (y < 0) y = 0;
        double maxY = arenaHeight - HEIGHT;
        if (y > maxY) y = maxY;
    }
}
