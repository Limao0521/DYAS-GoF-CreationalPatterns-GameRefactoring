package com.balitechy.spacewar.main.render.vectorColor;

import com.balitechy.spacewar.main.render.api.BackgroundRenderer;
import java.awt.*;

public class ColorfulVectorBackgroundRenderer implements BackgroundRenderer {
    @Override
    public void render(Graphics g, int width, int height) {
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.setPaint(new GradientPaint(0,0, Color.DARK_GRAY, width, height, Color.BLACK));
            g2.fillRect(0,0,width,height);
            for (int i=0;i<100;i++) {
                g2.setColor(new Color((int)(Math.random()*0xFFFFFF)));
                int x = (int)(Math.random()*width);
                int y = (int)(Math.random()*height);
                g2.fillRect(x,y,2,2);
            }
        } finally { g2.dispose(); }
    }
}
