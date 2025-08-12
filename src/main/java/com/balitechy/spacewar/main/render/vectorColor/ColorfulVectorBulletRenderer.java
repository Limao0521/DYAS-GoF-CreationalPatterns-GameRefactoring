package com.balitechy.spacewar.main.render.vectorColor;

import com.balitechy.spacewar.main.core.Bullet;
import com.balitechy.spacewar.main.render.api.BulletRenderer;
import java.awt.*;

public class ColorfulVectorBulletRenderer implements BulletRenderer {
    @Override
    public void render(Graphics g, Bullet b) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(Color.ORANGE);
        g2.fillOval((int)b.getX()-2, (int)b.getY()-2, 4, 4);
    }
}
