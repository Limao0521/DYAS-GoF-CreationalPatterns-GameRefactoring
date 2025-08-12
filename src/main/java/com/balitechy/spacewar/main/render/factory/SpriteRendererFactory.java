package com.balitechy.spacewar.main.render.factory;

import com.balitechy.spacewar.main.render.api.*;
import com.balitechy.spacewar.main.render.sprite.*;

public class SpriteRendererFactory implements RendererFactory {
    @Override public PlayerRenderer createPlayerRenderer() { return new SpritePlayerRenderer(); }
    @Override public BulletRenderer createBulletRenderer() { return new SpriteBulletRenderer(); }
    @Override public BackgroundRenderer createBackgroundRenderer() { return new SpriteBackgroundRenderer(); }
}
