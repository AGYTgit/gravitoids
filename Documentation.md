## Program Description

### Project Overview

Gravitoids is a 2D space-themed arcade game developed in Java. It combines classic "Asteroids" mechanics with unique gravity-based physics. Unlike traditional arcade shooters where projectiles travel in straight lines, Gravitoids features dynamic gravitational interaction between objects.

### Technical Specification

- Language: Java 21
- Graphics Library: Java AWT/Swing
- Math Library: Apache Commons Math 3
- Build System: Maven
- Architecture: Object-Oriented Design with a centralized physics core (PCore).

### System Architecture

- Game Loop: Managed by the Game class, rendering updates (set to 240 FPS), game updates (set to 50 TPS), and state/menu management (Start, Running, Paused, Game Over).

- Physics Core (PCore): The physics heart. Every physical entity (Ship, Asteroid, Bullet) owns a PCore instance. It calculates velocity, acceleration, collision detection using collision manifolds, and gravitational pull using Newton's law of universal gravitation.

- Input Management: Handled via GameKeyAdapter and GameMouseAdapter, allowing for responsive keyboard controls and menu interaction which are also synced with the Game Loop thread.

- GUI System: A custom-built menu system utilizing the Menu, Button, and MenuImage classes, and the ResourceBar for HUD.

## User Manual

### Installation and Launch

- To run Gravitoids, ensure you have the Java Runtime Environment (JRE) 21 or higher installed.
- Download the gravitoidsRedistributable.zip archive.
- Extract the archive.
- Launch Gravitoids.jar.
- (optionally for running in terminal) navigate to the extracted archive and run java –jar Gravitoids.jar.

### Menus

#### Start Menu

Upon launching, you are presented with the Start Menu:
- Start: Starts the game.
- Exit: Closes the game.

#### Pause Menu

Opened with the ESC key:
- Resume: Resumes the game.
- Back: Puts you back to the start menu (warning: you loose your progress).

#### Game Over Menu

Opens after the Player dies:
- Back: Puts you back to the start menu.

### Controls

The game is controlled primarily via the keyboard:

- W / Y: Gain forward velocity (move forward).
- S / E: Reduce velocity (brake).
- A / O: Rotate counter-clockwise.
- D / U: Rotate clockwise.
- Spacebar: Fire weapon.
- ESC:
  - In game/pause menu: toggle pause menu.
  - Other: go back/exit.

(Note that the second keys are meant for a different layout)

### Gameplay Mechanics

- Objective: Survive as long as possible by avoiding or destroying incoming asteroids.

- Gravity warning: Beware of (especially) large asteroids; their gravitational pull can drag your ship into a collision course or send you flying out of the screen (resulting in an instant loss) if you fly too close.

- Managing your resources: Monitor your HUD bars. Red represents your ship's structural integrity (Health), and yellow represents your remaining ammunition (which reloads automatically after being depleted).

---
Note: This document was created with the help of AI
Note: AI was used in development of this project for the marked parts, source: gemini.google.com
