package com.balitechy.spacewar.main.render.api;

import java.awt.Graphics;
import com.balitechy.spacewar.main.core.Bullet;

public interface BulletRenderer {
    void render(Graphics g, Bullet bullet);
}
