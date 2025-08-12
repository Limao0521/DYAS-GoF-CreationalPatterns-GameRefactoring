package com.balitechy.spacewar.main.render.sprite;

import com.balitechy.spacewar.main.core.Bullet;
import com.balitechy.spacewar.main.render.api.BulletRenderer;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

public class SpriteBulletRenderer implements BulletRenderer {
    private final BufferedImage sheet = SpritesImageLoader.load("sprites.png");
    private final BufferedImage bulletImg = sheet.getSubimage(35, 52, Bullet.WIDTH, Bullet.HEIGHT);

    @Override
    public void render(Graphics g, Bullet b) {
        g.drawImage(bulletImg, (int) b.getX(), (int) b.getY(), null);
        // DEBUG
        // g.setColor(java.awt.Color.YELLOW);
        // g.drawRect((int)b.getX(), (int)b.getY(), Bullet.WIDTH, Bullet.HEIGHT);
    }
}
