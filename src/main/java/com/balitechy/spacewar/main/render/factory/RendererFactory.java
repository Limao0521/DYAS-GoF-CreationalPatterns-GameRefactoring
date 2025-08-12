package com.balitechy.spacewar.main.render.factory;

import com.balitechy.spacewar.main.render.api.*;

public interface RendererFactory {
    PlayerRenderer createPlayerRenderer();
    BulletRenderer createBulletRenderer();
    BackgroundRenderer createBackgroundRenderer();
}
