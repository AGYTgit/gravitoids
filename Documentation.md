## Program Description

### Project Overview

Gravitoids 2.0 is a rewrite of my previous game Gravitoids. The idea stais the same, but with improved logic, maintability and ease of adding new functionality and features.

### Polymorphism
Gravitoids uses polymorphism throughout its entire hierarchy. The base `Entity` class defines an abstract method `update(entities)`, which allows every entity to respond differently when the game loop calls it.

Interfaces are also used, like the `Renderable` interface which allows the renderer to call `draw()` on any object that implements it.

The `Ship` uses abstract modules (`Thruster`, `Shield`, `Weapon`, etc.) which all extend the abstract `Module` class, these are extended further by specific modules (i.e. `BasicThruster`) allowing each specific module to react to the same messages but respond how it needs.
