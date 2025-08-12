package com.balitechy.spacewar.main.core;

import java.util.LinkedList;
import java.util.List;

public class BulletController {
    private final LinkedList<Bullet> bl = new LinkedList<>();

    public void tick() {
        for (int i = 0; i < bl.size(); i++) {
            if (bl.get(i).getY() < 0) {
                bl.remove(i);
                i--;
            } else {
                bl.get(i).tick();
            }
        }
    }

    public void addBullet(Bullet bullet) { bl.add(bullet); }
    public List<Bullet> getBullets() { return bl; }
}
