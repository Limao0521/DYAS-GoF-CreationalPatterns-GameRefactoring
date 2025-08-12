# Space War 2D — Refactor con DIP + Fábrica Abstracta

Este fork refactoriza el juego para **desacoplar la lógica del juego (core)** del **estilo de renderizado** (sprites / vectorial / vectorial a color) aplicando:

* **DIP (Dependency Inversion Principle)**: `Game` depende de **interfaces** (`PlayerRenderer`, `BulletRenderer`, `BackgroundRenderer`, `RendererFactory`), no de implementaciones.
* **Fábrica Abstracta**: una fábrica concreta crea el trío de renderers para cada estilo visual.

---

## 🗂️ Estructura del proyecto

```
com.balitechy.spacewar.main
├─ core/                           # Lógica del juego (sin AWT/imagenes)
│  ├─ Player.java
│  ├─ Bullet.java
│  └─ BulletController.java
└─ render/
   ├─ api/                         # Abstracciones (DIP)
   │  ├─ PlayerRenderer.java
   │  ├─ BulletRenderer.java
   │  └─ BackgroundRenderer.java
   ├─ factory/                     # Fábrica abstracta + concretas
   │  ├─ RendererFactory.java
   │  ├─ FactoryBootstrap.java     # Lee config y carga la fábrica
   │  ├─ SpriteRendererFactory.java
   │  ├─ VectorRendererFactory.java
   │  └─ ColorfulVectorRendererFactory.java
   ├─ sprite/                      # Estilo 1: sprites (atlas PNG)
   │  ├─ SpritePlayerRenderer.java
   │  ├─ SpriteBulletRenderer.java
   │  ├─ SpriteBackgroundRenderer.java
   │  └─ SpritesImageLoader.java
   ├─ vector/                      # Estilo 2: vectorial B/N
   │  ├─ VectorPlayerRenderer.java
   │  ├─ VectorBulletRenderer.java
   │  └─ VectorBackgroundRenderer.java
   └─ vectorColor/                 # Estilo 3: vectorial a color
      ├─ ColorfulVectorPlayerRenderer.java
      ├─ ColorfulVectorBulletRenderer.java
      └─ ColorfulVectorBackgroundRenderer.java
```

![DIAGRAMA UML](game-class-diagram.png)

**Recursos** (empaquetados por Maven):

```
src/main/resources/
├─ sprites.png
├─ bg.png
└─ game.properties
```

---

## ✅ Cambios clave

* `core/` quedó **puro** (no usa `Graphics` ni `BufferedImage`).
* `Game` ahora pide una `RendererFactory` a `FactoryBootstrap` (archivo de configuración o `-D` por CLI) y de ahí obtiene los renderers.
* Se añadieron **tres estilos** visuales intercambiables: `sprite`, `vector`, `vectorColor`.
* Recursos movidos a `src/main/resources` y copiados a `target/classes` al compilar.
* Se agregó **generación de diagrama UML** vía plugin de Maven (PlantUML).

---

## ▶️ Ejecutar

Compilar e instalar:

```bash
mvn clean install
```

Ejecutar (usa el `exec-maven-plugin` del POM):

```bash
mvn exec:java
```

> Alternativa:
>
> ```bash
> mvn exec:java -Dexec.mainClass=com.balitechy.spacewar.main.Game
> ```

---

## 🎨 Cambiar de estilo visual (3 opciones)

### A) Editando `game.properties` (persistente)

En `src/main/resources/game.properties`:

```properties
# Sprites (imágenes)
renderer.factory=com.balitechy.spacewar.main.render.factory.SpriteRendererFactory

# Vectorial B/N
# renderer.factory=com.balitechy.spacewar.main.render.factory.VectorRendererFactory

# Vectorial a color
# renderer.factory=com.balitechy.spacewar.main.render.factory.ColorfulVectorRendererFactory
```

### B) Por línea de comandos (sobrescribe archivo)

```bash
# Sprite
mvn exec:java -Drenderer.factory=com.balitechy.spacewar.main.render.factory.SpriteRendererFactory

# Vector
mvn exec:java -Drenderer.factory=com.balitechy.spacewar.main.render.factory.VectorRendererFactory

# Vector a color
mvn exec:java -Drenderer.factory=com.balitechy.spacewar.main.render.factory.ColorfulVectorRendererFactory
```

> En PowerShell, si te falla el orden, usa:
> `mvn -Drenderer.factory=... exec:java`

### C) Cambiando la fábrica por defecto (si así lo programaste)

Modifica el valor por defecto en `FactoryBootstrap`.

---

## ✨ Cómo agregar un nuevo estilo

1. Crea `render/miEstilo/` con:

   * `MiEstiloPlayerRenderer implements PlayerRenderer`
   * `MiEstiloBulletRenderer implements BulletRenderer`
   * `MiEstiloBackgroundRenderer implements BackgroundRenderer`
2. Crea `MiEstiloRendererFactory implements RendererFactory`.
3. Actívalo cambiando `renderer.factory` (archivo o CLI).

Mantiene el principio Open/Close ya que permite hacer extensiones pero no requiere modificaciones 
---

## 📜 Créditos

Juego base: Space War 2D.
Refactor y documentación: Taller **GoF - Creational Patterns** (DIP + Abstract Factory).
