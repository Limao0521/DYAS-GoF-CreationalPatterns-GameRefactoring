package com.balitechy.spacewar.main.render.sprite;


public final class SpritesImageLoader {
  public static java.awt.image.BufferedImage load(String resource) {
    try {
      ClassLoader cl = Thread.currentThread().getContextClassLoader();
      java.net.URL url = cl.getResource(resource);            // "sprites.png" / "bg.png"
      if (url == null) throw new IllegalStateException("Recurso no encontrado: " + resource);
      return javax.imageio.ImageIO.read(url);
    } catch (Exception e) {
      throw new IllegalStateException("No se pudo cargar: " + resource, e);
    }
  }
}
