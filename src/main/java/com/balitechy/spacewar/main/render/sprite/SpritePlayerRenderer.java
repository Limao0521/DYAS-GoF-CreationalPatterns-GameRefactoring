package com.balitechy.spacewar.main.render.sprite;

import com.balitechy.spacewar.main.core.Player;
import com.balitechy.spacewar.main.render.api.PlayerRenderer;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

public class SpritePlayerRenderer implements PlayerRenderer {
    private final BufferedImage sheet = SpritesImageLoader.load("sprites.png");

    // OJO: estas coordenadas deben coincidir con TU sprites.png
    private final BufferedImage playerImg = sheet.getSubimage(219, 304, Player.WIDTH, Player.HEIGHT);

    @Override
    public void render(Graphics g, Player p) {
        g.drawImage(playerImg, (int) p.getX(), (int) p.getY(), null);
        // DEBUG: marco para verificar posición
        // g.setColor(java.awt.Color.MAGENTA);
        // g.drawRect((int)p.getX(), (int)p.getY(), Player.WIDTH, Player.HEIGHT);
    }
}
