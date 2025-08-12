package com.balitechy.spacewar.main;

import com.balitechy.spacewar.main.core.Bullet;
import com.balitechy.spacewar.main.core.BulletController;
import com.balitechy.spacewar.main.core.Player;

import com.balitechy.spacewar.main.render.api.BackgroundRenderer;
import com.balitechy.spacewar.main.render.api.BulletRenderer;
import com.balitechy.spacewar.main.render.api.PlayerRenderer;
import com.balitechy.spacewar.main.render.factory.FactoryBootstrap;
import com.balitechy.spacewar.main.render.factory.RendererFactory;

import javax.swing.JFrame;
import java.awt.Canvas;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.image.BufferStrategy;

public class Game extends Canvas implements Runnable {

    private static final long serialVersionUID = 1L;
    public static final int WIDTH = 320;
    public static final int HEIGHT = WIDTH / 12 * 9;
    public static final int SCALE = 2;
    public final String TITLE = "Space War 2D";

    private boolean running = false;
    private Thread thread;

    // Núcleo
    private Player player;
    private BulletController bullets;

    // Render (DIP)
    private RendererFactory factory;
    private PlayerRenderer playerRenderer;
    private BulletRenderer bulletRenderer;
    private BackgroundRenderer backgroundRenderer;

    public void init() {
        requestFocus();

        // teclado
        addKeyListener(new InputHandler(this));

        // fábrica concreta desde config (-Drenderer.factory o game.properties)
        factory = FactoryBootstrap.load();
        playerRenderer = factory.createPlayerRenderer();
        bulletRenderer = factory.createBulletRenderer();
        backgroundRenderer = factory.createBackgroundRenderer();

        // estado del juego
        bullets = new BulletController();

        // dimensiones reales del “arena”
        int arenaW = WIDTH * SCALE;
        int arenaH = HEIGHT * SCALE;

        // posición inicial centrada abajo
        player = new Player(
            (arenaW - Player.WIDTH) / 2.0,
            arenaH - 50,
            bullets,
            arenaW,
            arenaH
        );
    }

    public BulletController getBullets() { return bullets; }
    public Player getPlayer() { return player; }

    // input
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        switch (key) {
            case KeyEvent.VK_RIGHT: player.setVelX(5);  break;
            case KeyEvent.VK_LEFT:  player.setVelX(-5); break;
            case KeyEvent.VK_UP:    player.setVelY(-5); break;
            case KeyEvent.VK_DOWN:  player.setVelY(5);  break;
            case KeyEvent.VK_SPACE: player.shoot();     break;
        }
    }
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();
        switch (key) {
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_LEFT:  player.setVelX(0); break;
            case KeyEvent.VK_UP:
            case KeyEvent.VK_DOWN:  player.setVelY(0); break;
        }
    }

    private synchronized void start() {
        if (running) return;
        running = true;
        thread = new Thread(this);
        thread.start();
    }

    private synchronized void stop() {
        if (!running) return;
        running = false;
        try { thread.join(); } catch (InterruptedException ignored) {}
        System.exit(1);
    }

    @Override
    public void run() {
        init();
        long lastTime = System.nanoTime();
        final double numOfTicks = 60.0;
        double ns = 1_000_000_000 / numOfTicks;
        double delta = 0;
        int updates = 0, frames = 0;
        long timer = System.currentTimeMillis();

        while (running) {
            long now = System.nanoTime();
            delta += (now - lastTime) / ns;
            lastTime = now;
            if (delta >= 1) { tick(); updates++; delta--; }
            render(); frames++;

            if (System.currentTimeMillis() - timer > 1000) {
                timer += 1000;
                System.out.println(updates + " ticks, fps " + frames);
                updates = 0; frames = 0;
            }
        }
        stop();
    }

    // lógica
    public void tick() {
        player.tick();
        bullets.tick();
    }

    // dibujo desacoplado
    public void render() {
        BufferStrategy bs = this.getBufferStrategy();
        if (bs == null) { createBufferStrategy(3); return; }

        Graphics g = bs.getDrawGraphics();
        try {
            backgroundRenderer.render(g, getWidth(), getHeight());
            playerRenderer.render(g, player);
            for (Bullet b : bullets.getBullets()) {
                bulletRenderer.render(g, b);
            }
        } finally {
            g.dispose();
            bs.show();
        }
    }

    public static void main(String[] args) {
        Game game = new Game();
        game.setPreferredSize(new Dimension(WIDTH * SCALE, HEIGHT * SCALE));
        game.setMaximumSize(new Dimension(WIDTH * SCALE, HEIGHT * SCALE));
        game.setMinimumSize(new Dimension(WIDTH * SCALE, HEIGHT * SCALE));

        JFrame frame = new JFrame(game.TITLE);
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.start();
    }
}
