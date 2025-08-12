package com.balitechy.spacewar.main.render.factory;

import java.io.InputStream;
import java.util.Properties;

public final class FactoryBootstrap {
    private static final String KEY = "renderer.factory";
    private static final String DEFAULT_FACTORY =
        "com.balitechy.spacewar.main.render.factory.SpriteRendererFactory";

    private FactoryBootstrap(){}

    public static RendererFactory load() {
        // 1) System property tiene prioridad
        String fqn = System.getProperty(KEY);
        if (fqn == null) {
            // 2) properties en resources
            try (InputStream in = FactoryBootstrap.class.getClassLoader()
                    .getResourceAsStream("game.properties")) {
                if (in != null) {
                    Properties p = new Properties();
                    p.load(in);
                    fqn = p.getProperty(KEY);
                }
            } catch (Exception ignored) {}
        }
        if (fqn == null || fqn.isEmpty()) fqn = DEFAULT_FACTORY;

        try {
            Class<?> c = Class.forName(fqn);
            return (RendererFactory) c.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new IllegalStateException("No pude instanciar la fábrica: " + fqn, e);
        }
    }
}
