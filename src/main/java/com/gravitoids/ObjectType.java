package com.gravitoids;

/**
 * Defines object types that are simulated in game.
 * Used for determining how objects interact on collision.
 */
public enum ObjectType {
    /**
     * Normal interaction (take damage).
     */
    SHIP,

    /**
     * Asteroid's bounce off of each other and don't take damage.
     */
    ASTEROID,

    /**
     * Normal interaction (take damage).
     */
    BULLET
}
