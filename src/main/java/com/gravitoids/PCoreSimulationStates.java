package com.gravitoids;

/**
 * Defines the physical behavior of pCore objects.
 */
public enum PCoreSimulationStates {
    /**
     * Object is fully simulated.
     */
    FULL,

    /**
     * Object can be only pulled to other objects.
     */
    NO_PULL,

    /**
     * Object can only pull on other objects.
     */
    PULL_ONLY,

    /**
     * Object can't be moved by any means.
     */
    STATIONARY,
}
