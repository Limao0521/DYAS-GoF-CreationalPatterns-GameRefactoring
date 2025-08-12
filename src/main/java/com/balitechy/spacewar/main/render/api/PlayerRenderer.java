package com.balitechy.spacewar.main.render.api;

import java.awt.Graphics;
import com.balitechy.spacewar.main.core.Player;

public interface PlayerRenderer {
    void render(Graphics g, Player player);
}
