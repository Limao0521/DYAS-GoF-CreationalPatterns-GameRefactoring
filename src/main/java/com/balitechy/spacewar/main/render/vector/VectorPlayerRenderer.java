package com.balitechy.spacewar.main.render.vector;

import com.balitechy.spacewar.main.core.Player;
import com.balitechy.spacewar.main.render.api.PlayerRenderer;

import java.awt.*;

public class VectorPlayerRenderer implements PlayerRenderer {
    @Override
    public void render(Graphics g, Player p) {
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.translate((int) p.getX(), (int) p.getY());
            g2.setColor(Color.BLACK);
            int[] xs = { 0, -10, 10 };
            int[] ys = { -15, 10, 10 };
            g2.drawPolygon(xs, ys, 3);
        } finally {
            g2.dispose();
        }
    }
}
