package com.balitechy.spacewar.main.render.vector;

import com.balitechy.spacewar.main.render.api.BackgroundRenderer;
import java.awt.*;

public class VectorBackgroundRenderer implements BackgroundRenderer {
    @Override
    public void render(Graphics g, int width, int height) {
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.setColor(Color.WHITE);
            g2.fillRect(0,0,width,height);
            g2.setColor(Color.BLACK);
            for (int i=0;i<120;i++) {
                int x = (int)(Math.random()*width);
                int y = (int)(Math.random()*height);
                g2.fillRect(x,y,1,1);
            }
        } finally { g2.dispose(); }
    }
}
