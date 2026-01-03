package com.gravitoids;

import javax.swing.JPanel;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Color;
import java.util.ArrayList;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

/**
 * The game panel which extends the JPanel and contains the main game logic.
 */
public class Game extends JPanel {
    private Thread gameLoop;
    private boolean isRunning = false;

    private Vector2D screenSize;
    private Vector2D newScreenSize;
    private boolean shouldUpdateScreenSize = false;

    private ArrayList<Bullet> bulletList = new ArrayList<Bullet>();
    private final ArrayList<Asteroid> asteroidList = new ArrayList<Asteroid>();

    private Ship ship;
    private AsteroidSpawner spawner;

    private static final int TPS_CAP = 50;
    private static final double TICK_DELAY = 1000000000.0 / TPS_CAP;
    private static final int FPS_CAP = 240;
    private static final double FRAME_DELAY = 1000000000.0 / FPS_CAP;

    private final Menu startMenu = new Menu();
    private final Menu pauseMenu = new Menu();
    private final Menu gameOverMenu = new Menu();

    /**
     * Creates and starts a new Game.
     * @param screenSize [Vector2D] The screenSize used for centering GUI elements as well as spawning and despawning game components.
     */
    public Game(Vector2D screenSize) {
        this.screenSize = screenSize;

        this.setBackground(Color.BLACK);
        this.setFocusable(true);

        this.createStartMenu();
        this.createPauseMenu();
        this.createGameOverMenu();

        this.addMouseListener(new GameMouseAdapter(this.startMenu, this.pauseMenu, this.gameOverMenu));
        this.addKeyListener(new GameKeyAdapter(this, this.startMenu, this.pauseMenu, this.gameOverMenu));

        this.setupGameLoop();
        this.start();
    }

    /**
     * Gets the ship, used in GameKeyAdapter for player controls.
     */
    public Ship getShip() {
        return this.ship;
    }

    /**
     * Updates newScreenSize attribute and sets a flag shouldUpdateScreenSize to true, which if true, will update the screenSize to newScreenSize on the next frame.
     * @param screenSize [Vector2D] The new screenSize.
     */
    public void requestUpdateScreenSize(Vector2D screenSize) {
        this.newScreenSize = screenSize;
        this.shouldUpdateScreenSize = true;
    }

    /**
     * Creates Ship and AsteroidSpawner, sets AsteroidSpawner to active and startMenu to visible, also sets the isRunning flag to true and starts the gameLoop Thread.
     */
    public void start() {
        this.createShip();
        this.createSpawner();
        this.spawner.setActive(true);
        this.startMenu.setVisibility(true);

        this.isRunning = true;
        this.gameLoop.start();
    }

    /**
     * Overrides the paintComponent form JPanel to tell it's Ship, Asteroids, Bullets and Menus to draw themselves.
     * @param g [Graphics] Graphics context passed to all game objects for them to draw themselves on it.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D)g;

        this.startMenu.draw(g2d);
        this.pauseMenu.draw(g2d);
        this.gameOverMenu.draw(g2d);

        if (this.startMenu.getVisibility() ||
            this.pauseMenu.getVisibility() ||
            this.gameOverMenu.getVisibility()) {
            g2d.dispose();
            return;
        }

        this.ship.draw(g2d);

        for (int i = 0; i < this.asteroidList.size() && this.asteroidList.get(i) != null; ++i) {
            this.asteroidList.get(i).draw(g2d);
        }

        for (int i = 0; i < this.bulletList.size() && this.bulletList.get(i) != null; ++i) {
            this.bulletList.get(i).draw(g2d);
        }

        g2d.dispose();
    }

    private void createShip() {
        Vector2D shipSize = new Vector2D(16, 16);
        Vector2D shipPosition = this.screenSize.subtract(shipSize).scalarMultiply(0.5);
        Vector2D shipVelocity = new Vector2D(0, 0);
        double shipMass = 100;
        double shipCollisionManifoldRadius = 8;
        double shipGravitiResistance = 0.5;
        boolean shipIsCollision = true;
        PCoreSimulationStates shipPCoreSimulationState = PCoreSimulationStates.FULL;
        int shipHealth = 5;
        PCore shipPCore = new PCore(this.screenSize, ObjectType.SHIP, shipPosition, shipVelocity, shipMass, shipCollisionManifoldRadius, shipGravitiResistance, shipIsCollision, shipPCoreSimulationState, shipHealth);

        int shipRotation = 270;
        double shipThrustStrenght = 0.1;
        this.ship = new Ship(this.screenSize, shipPCore, shipSize, shipRotation, shipThrustStrenght, this.bulletList);
    }

    private void createSpawner() {
        this.spawner = new AsteroidSpawner(
            this.screenSize,    // screenSize
            this.asteroidList,  // asteroidList
            4                   // initialVelocityMultiplier
        );
    }

    private void createStartMenu() {
        this.startMenu.addButton(new Button(
            this.screenSize,                                  // screenSize
            new Vector2D(0, (-1) * 82),                       // positionOffset
            new Vector2D(300, 121),                           // size
            "src/sprites/menu/startButton25x11.png",          // imagePath
            "src/sprites/menu/startButton25x11Highlight.png"  // imagePressedPath
        ));
        this.startMenu.addButton(new Button(
            this.screenSize,                                 // screenSize
            new Vector2D(0, 82),                             // positionOffset
            new Vector2D(300, 121),                          // size
            "src/sprites/menu/exitButton25x11.png",          // imagePath
            "src/sprites/menu/exitButton25x11Highlight.png"  // imagePressedPath
        ));
    }

    private void createPauseMenu() {
        this.pauseMenu.addButton(new Button(
            this.screenSize,                                   // screenSize
            new Vector2D(0, (-1) * 82),                        // positionOffset
            new Vector2D(372, 121),                            // size
            "src/sprites/menu/resumeButton31x11.png",          // imagePath
            "src/sprites/menu/resumeButton31x11Highlight.png"  // imagePressedPath
        ));
        this.pauseMenu.addButton(new Button(
            this.screenSize,                                 // screenSize
            new Vector2D(0, 82),                             // positionOffset
            new Vector2D(300, 121),                          // size
            "src/sprites/menu/backButton25x11.png",          // imagePath
            "src/sprites/menu/backButton25x11Highlight.png"  // imagePressedPath
        ));
    }

    private void createGameOverMenu() {
        this.gameOverMenu.addButton(new Button(
            this.screenSize,                                 // screenSize
            new Vector2D(0, 82),                             // positionOffset
            new Vector2D(300, 121),                          // size
            "src/sprites/menu/backButton25x11.png",          // imagePath
            "src/sprites/menu/backButton25x11Highlight.png"  // imagePressedPath
        ));

        this.gameOverMenu.addImage(new MenuImage(
            this.screenSize,                           // screenSize
            new Vector2D(0, (-1) * 82),                // positionOffset
            new Vector2D(480, 100),                    // size
            "src/sprites/menu/gameOverImage40x10.png"  // imagePath
        ));
    }

    private void updateScreenSize() {
        this.screenSize = this.newScreenSize;
        this.ship.updateScreenSize(this.newScreenSize);
        this.spawner.updateScreenSize(this.newScreenSize);
        this.startMenu.updateScreenSize(this.newScreenSize);
        this.pauseMenu.updateScreenSize(this.newScreenSize);
        this.gameOverMenu.updateScreenSize(this.newScreenSize);
        for (int i = 0; i < this.asteroidList.size() && this.asteroidList.get(i) != null; ++i) {
            this.asteroidList.get(i).updateScreenSize(this.newScreenSize);
        }
        for (int i = 0; i < this.bulletList.size() && this.bulletList.get(i) != null; ++i) {
            this.bulletList.get(i).updateScreenSize(this.newScreenSize);
        }
    }

    private void applyGravityBetweenObjects() {
        for (int i = 0; i < this.asteroidList.size() && this.asteroidList.get(i) != null; ++i) {
            this.ship.getPCore().applyGForceFrom(this.asteroidList.get(i).getPCore());
            this.asteroidList.get(i).getPCore().applyGForceFrom(this.ship.getPCore());

            for (int j = i + 1; j < this.asteroidList.size() && this.asteroidList.get(j) != null; ++j) {
                this.asteroidList.get(j).getPCore().applyGForceFrom(this.asteroidList.get(i).getPCore());
            }

            for (int j = 0; j < this.bulletList.size() && this.bulletList.get(j) != null; ++j) {
                this.bulletList.get(j).getPCore().applyGForceFrom(this.asteroidList.get(i).getPCore());
            }
        }

        // NOTE: unused gravity logic
        // for (int i = 0; i < this.bulletList.size() && this.bulletList.get(i) != null; ++i) {
        //     this.ship.getPCore().applyGForceFrom(this.bulletList.get(i).getPCore());
        //     this.bulletList.get(i).getPCore().applyGForceFrom(this.ship.getPCore());
        //
        //     for (int j = i + 1; j < this.bulletList.size() && this.bulletList.get(j) != null; ++j) {
        //         this.bulletList.get(j).getPCore().applyGForceFrom(this.bulletList.get(i).getPCore());
        //     }
        // }
    }

    private void updateObjects() {
        this.ship.update();

        for (int i = 0; i < this.asteroidList.size() && this.asteroidList.get(i) != null; i++) {
            this.asteroidList.get(i).update();
        }

        for (int i = 0; i < this.bulletList.size() && this.bulletList.get(i) != null; i++) {
            this.bulletList.get(i).update();
        }

    }

    private void handleCollisionBetweenObjects() {
        for (int i = 0; i < this.asteroidList.size() && this.asteroidList.get(i) != null; i++) {
            this.ship.getPCore().handleCollisionFrom(this.asteroidList.get(i).getPCore());

            for (int j = i + 1; j < this.asteroidList.size() && this.asteroidList.get(j) != null; j++) {
                this.asteroidList.get(j).getPCore().handleCollisionFrom(this.asteroidList.get(i).getPCore());
            }

            for (int j = 0; j < this.bulletList.size() && this.bulletList.get(j) != null; j++) {
                this.bulletList.get(j).getPCore().handleCollisionFrom(this.asteroidList.get(i).getPCore());
            }
        }

        // NOTE: unused collision logic
        // for (int i = 0; i < this.bulletList.size() && this.bulletList.get(i) != null; i++) { // BUG: bullet collides with ship on it's spawn
        //     this.ship.getPCore().handleCollisionFrom(this.bulletList.get(i).getPCore());
        // }
    }

    private void removeDeadObjects() {
        this.asteroidList.removeIf(asteroid -> asteroid.getPCore().isDead());
        this.bulletList.removeIf(asteroid -> asteroid.getPCore().isDead());
    }


    private void setupGameLoop() {
        this.gameLoop = new Thread(() -> {
            long tickStartTime = System.nanoTime();
            long frameStartTime = System.nanoTime();
            long fpsStartTime = System.nanoTime();
            long tickDeltaTime = 0;
            long frameDeltaTime = 0;
            long fpsDeltaTime = 0;

            double fps = 0;

            while (this.isRunning) {
                long currentTimeNanos = System.nanoTime();
                tickDeltaTime = currentTimeNanos - tickStartTime;
                frameDeltaTime = currentTimeNanos - frameStartTime;
                fpsDeltaTime = currentTimeNanos - fpsStartTime;


                if (fpsDeltaTime >= 1000000000) {
                    fpsStartTime = System.nanoTime();

                    System.out.printf("FPS: %.0f\n", fps);
                }

                if (frameDeltaTime >= FRAME_DELAY) {
                    frameStartTime = System.nanoTime();

                    if (frameDeltaTime > 0) {
                        fps = (double)1000000000 / (frameDeltaTime);
                    } else {
                        fps = FPS_CAP;
                    }

                    if (this.shouldUpdateScreenSize) {
                        this.updateScreenSize();
                        this.shouldUpdateScreenSize = false;
                    }

                    int startMenuPressedButtonIndex = this.startMenu.getAndResetPressedButtonIndex();
                    switch (startMenuPressedButtonIndex) {
                        case 0: {
                            System.out.printf("start\n");

                            this.createShip();
                            this.createSpawner();
                            this.spawner.setActive(true);
                            this.startMenu.setVisibility(true);

                            this.startMenu.setVisibility(false);
                            break;
                        } case 1: {
                            System.out.printf("exit\n");
                            System.exit(0);
                            break;
                        }
                    }

                    int pauseMenuPressedButtonIndex = this.pauseMenu.getAndResetPressedButtonIndex();
                    switch (pauseMenuPressedButtonIndex) {
                        case 0: {
                            System.out.printf("resume\n");
                            this.pauseMenu.setVisibility(false);
                            break;
                        } case 1: {
                            System.out.printf("back\n");

                            this.asteroidList.clear();
                            this.bulletList.clear();

                            this.pauseMenu.setVisibility(false);
                            this.startMenu.setVisibility(true);
                            break;
                        }
                    }

                    int gameOverMenuPressedButtonIndex = this.gameOverMenu.getAndResetPressedButtonIndex();
                    switch (gameOverMenuPressedButtonIndex) {
                        case 0: {
                            System.out.printf("back\n");
                            this.gameOverMenu.setVisibility(false);
                            this.startMenu.setVisibility(true);
                            break;
                        }
                    }

                    this.repaint();
                }

                if (this.startMenu.getVisibility() ||
                    this.pauseMenu.getVisibility() ||
                    this.gameOverMenu.getVisibility()) {
                    continue;
                }

                if (tickDeltaTime >= TICK_DELAY) {
                    tickStartTime = System.nanoTime();

                    this.updateObjects();
                    this.spawner.update();
                    this.applyGravityBetweenObjects();
                    this.handleCollisionBetweenObjects();

                    if (this.ship.getPCore().isDead()) {
                        System.out.printf("game over\n");

                        this.asteroidList.clear();
                        this.bulletList.clear();

                        this.gameOverMenu.setVisibility(true);
                    }

                    this.removeDeadObjects();
                }

                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }, "GameLoopThread");
    }
}
