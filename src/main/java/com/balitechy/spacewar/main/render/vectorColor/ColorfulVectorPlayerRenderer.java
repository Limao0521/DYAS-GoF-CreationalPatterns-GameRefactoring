package com.balitechy.spacewar.main.render.vectorColor;

import com.balitechy.spacewar.main.core.Player;
import com.balitechy.spacewar.main.render.api.PlayerRenderer;

import java.awt.*;

public class ColorfulVectorPlayerRenderer implements PlayerRenderer {
    @Override
    public void render(Graphics g, Player p) {
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.translate((int) p.getX(), (int) p.getY());
            g2.setColor(Color.CYAN);
            int[] xs = { 0, -12, 12 };
            int[] ys = { -18, 12, 12 };
            g2.drawPolygon(xs, ys, 3);
            g2.setColor(Color.ORANGE);
            g2.drawOval(-3, -3, 6, 6);
        } finally {
            g2.dispose();
        }
    }
}
