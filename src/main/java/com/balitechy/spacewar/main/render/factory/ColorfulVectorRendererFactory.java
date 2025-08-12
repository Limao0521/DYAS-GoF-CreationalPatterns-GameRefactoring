package com.balitechy.spacewar.main.render.factory;

import com.balitechy.spacewar.main.render.api.*;
import com.balitechy.spacewar.main.render.vectorColor.*;

public class ColorfulVectorRendererFactory implements RendererFactory {
    @Override public PlayerRenderer createPlayerRenderer() { return new ColorfulVectorPlayerRenderer(); }
    @Override public BulletRenderer createBulletRenderer() { return new ColorfulVectorBulletRenderer(); }
    @Override public BackgroundRenderer createBackgroundRenderer() { return new ColorfulVectorBackgroundRenderer(); }
}
