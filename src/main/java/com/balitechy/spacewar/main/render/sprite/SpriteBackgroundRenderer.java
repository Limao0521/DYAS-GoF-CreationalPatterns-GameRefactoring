package com.balitechy.spacewar.main.render.sprite;

import com.balitechy.spacewar.main.render.api.BackgroundRenderer;
import java.awt.Graphics;
import java.awt.image.BufferedImage;

public class SpriteBackgroundRenderer implements BackgroundRenderer {
    private final BufferedImage bg = SpritesImageLoader.load("bg.png");

    @Override
    public void render(Graphics g, int width, int height) {
        // pinta el fondo estirado a toda la pantalla
        g.drawImage(bg, 0, 0, width, height, null);
    }
}
