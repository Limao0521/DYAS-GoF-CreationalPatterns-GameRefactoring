package com.balitechy.spacewar.main.render.factory;

import com.balitechy.spacewar.main.render.api.*;
import com.balitechy.spacewar.main.render.vector.*;

public class VectorRendererFactory implements RendererFactory {
    @Override public PlayerRenderer createPlayerRenderer() { return new VectorPlayerRenderer(); }
    @Override public BulletRenderer createBulletRenderer() { return new VectorBulletRenderer(); }
    @Override public BackgroundRenderer createBackgroundRenderer() { return new VectorBackgroundRenderer(); }
}
