## Program Description

### Project Overview

Gravitoids 2.0 is a rewrite of my previous game Gravitoids. The idea stais the same, but with improved logic, maintability and ease of adding new functionality and features.

### Polymorphism
Gravitoids uses polymorphism throughout its entire hierarchy. The base `Entity` class defines an abstract method `update(entities)`, which allows every entity to respond differently when the game loop calls it.
Similarly the `Ship` owns modules (e.i. thruster, weapon, ...) which all derive from the `Module` abstract class and all directly communicate with the `Ship` and/or `ShipController`.

Interfaces are also used, like the `Renderable` interface which allows the renderer to call `draw()` on any object that implements it.

### Technical Specification

- Language: Java 25
- Graphics Library: Java AWT/Swing
- Build System: Maven
- Architecture: Object-Oriented Polymorphic Design

### System Architecture

- Game Loop: Managed by the Game class, rendering updates (set to 240 FPS), game updates (set to 50 TPS), and state management (START_OVERLAY, PAUSED_OVERLAY, GAME_OVER_OVERLAY, PLAYING).

- Physics Core (PCore): The physics heart. Every physical entity (Ship, Asteroid, Bullet) owns a PCore instance. Which calculates velocity, acceleration and gravitational pull using Newton's law of universal gravitation.

- CollisionHandler: Separates previous collision handling from PCore away itno it's own place, now all collision handling is done here.

- Input Management: Handled via ShipKeyAdapter and KeyAdapter (`Overlays` only), allowing for responsive keyboard controls and overlay interaction which are also synced with the Game Loop thread.

- GUI System: A simplistic design for "menus" using the `Overlay` class, and a more sophisticated design for the ship's ui (e.i. hp, shield, energy), Gravitoids also has a custom FPS counter and a timer for tracting scores.

## User Manual

### Installation and Launch

- To run Gravitoids, ensure you have the Java Runtime Environment (JRE) 25 or higher installed.
- Download the gravitoidsRedistributable.zip archive.
- Extract the archive.
- Launch Gravitoids.jar.
- (optionally for running in terminal) navigate to the extracted archive and run java –jar Gravitoids.jar.

### Overlays (menus)

#### Start Overlay

Upon launching, you are presented with the Start Overlay:
- Start <SPACE>: Starts the game.
- Exit <BACKSPACE>: Closes the game.

#### Pause Overlay

Opened with the <ESC> key:
- Resume <ESC>: Resumes the game.
- Back <BACKSPACE>: Puts you back to the start menu (warning: you loose your progress).

#### Game Over Overlay

Opens after the Player dies:
- Restart <SPACE>: Restarts the game (same as Start in Start Overlay).
- Back <BACKSPACE>: Puts you back to the start menu.

### Controls

The game is controlled exclusively via the keyboard:

- W / Y: Thruster (move forward)
- S / E: Brake (reduce velocity)
- A / O: Gyro counter-clockwise (rotate)
- D / U: Gyro clockwise (rotate)
- SPACE: Fire weapon
- SHIFT: Use PowerUp
- ESC: In PLAYING/PAUSE_OVERLAY: toggle PAUSE_OVERLAY.

NOTE: the second keys are meant for a different layout but function simultaneously

### Gameplay Mechanics

- Objective: Survive as long as possible by avoiding or destroying incoming asteroids.

- Gravity warning: Beware of (especially) large asteroids; their gravitational pull can drag your ship into a collision course or send you flying out of the screen (resulting in an instant loss) if you fly too far.
Also, try not to shoot yourself..

- Managing your resources: Monitor your HUD bars. Red represents your ship's structural integrity (Health), shield is like health but can be recovered over time at cost of depleting some of your battery, and purple represents your energy which recharges by itself over time (at least for most batteries).

---
Note: This document was converted from markdown to pdf by AI
Note: AI was used in development of this project for the marked parts, source: gemini.google.com, claude.ai
