# Gravitoids 2.0 — 8-Week Development Timeline

> Solo project. Target: 10–15 hours/week. Total estimated: ~84–103 hours.

---

## Week 1 — Project Skeleton + Game Loop

> **Estimated: 8–10 hrs** | Get the project compiling and a heartbeat running before anything else.

|Task|Est.|
|---|---|
|Maven setup, package structure, `pom.xml`, `Makefile`|1 hr|
|`Gravitoids.java` entry point + `JFrame` setup|1 hr|
|`GameKeyAdapter` + `GameMouseAdapter` wired to `JFrame`|1 hr|
|`Game` class with fixed `dt` main loop|2 hrs|
|Wayland/Hyprland input fix (listeners on `JFrame`, not `JPanel`)|1 hr|

**Checkpoint**: window opens, game loop ticks at a fixed `dt`, input events are received.

---

## Week 2 — Renderer + `Renderable` Interface ⚠️

> **Estimated: 12–15 hrs** | Get something visible. All future work benefits from visual feedback.

|Task|Est.|
|---|---|
|`Renderable` interface|1 hr|
|`Renderer` using Java 2D / AWT, `BufferedImage` sprites, `AffineTransform` rotation|5 hrs|
|Draw placeholder object + background|2 hrs|
|Port/adapt sprites from v1|1–2 hrs|
|`HUD` skeleton — health and shield bars (static placeholder values)|1–2 hrs|

**Checkpoint**: a placeholder object renders on screen, rotates, HUD skeleton visible.

> ⚠️ **Risk**: Java 2D has quirks (Graphics2D lifecycle, AffineTransform, hardware acceleration). Don't skip the `Renderable` interface — it will save significant pain later.

---

## Week 3 — Base Hierarchy + Interfaces + Physics Engine

> **Estimated: 12–15 hrs** | Lay the OOP foundation and plug real physics in. You can now see gravity working in real time as you tune it.

|Task|Est.|
|---|---|
|`GameObject` → `PhysicsObject` → `StaticObject` base hierarchy|2 hrs|
|`Collidable`, `Damageable`, `Targetable` interfaces|1 hr|
|`Vec2` custom math class|1 hr|
|`GCore`: Newton's law of universal gravitation, `gravityScale` per object|3 hrs|
|`CCore`: collision detection + impulse-based resolution, positional correction|3 hrs|
|`PCore`: orchestrator — runs `GCore` pass → `CCore` pass → integrates with `dt`|2 hrs|
|Visual tuning — tweak gravity constants until it feels right|2 hrs|

> `PCore` is a pure coordinator — it owns the loop but delegates all math to `GCore` and `CCore`. Each is independently testable.

**Checkpoint**: real gravity visibly pulls objects together, collisions resolve correctly, tuning done with live visual feedback.

---

## Week 4 — Ship + Weapon Foundation

> **Estimated: 10–12 hrs** | Build the fully-featured player entity now that the engine is solid.

|Task|Est.|
|---|---|
|`ShipConfig` record + `ShipPreset` enum (all 4 presets defined as data)|1 hr|
|`Ship` with thrust, rotation, full movement|2 hrs|
|`ShieldSystem` with resistance formula + recharge/broken cooldown logic|3 hrs|
|`ActiveEffect` base class|1 hr|
|`Weapon` abstract class + `BasicGun` + `Bullet`|2 hrs|
|`HUD` updated: live health, shield, ammo values|1 hr|

**Checkpoint**: ship moves and shoots `Bullet`s that participate in real gravity, shield system fully functional.

---

## Week 5 — Asteroids + Core Gameplay Loop

> **Estimated: 10–12 hrs** | The game becomes actually playable this week.

|Task|Est.|
|---|---|
|`Asteroid` + `AsteroidSize` enum (`onDestroy()` hook ready for splitting later)|2 hrs|
|`AsteroidSpawner` with exponential difficulty curve|2 hrs|
|Collision damage: asteroid hits ship → `Damageable` → health deducted|1 hr|
|Game over state|1 hr|
|Score system + score display on HUD|1 hr|
|Difficulty playtesting + tuning|2 hrs|

**Checkpoint**: a full game loop exists — spawn, shoot, die, game over screen, score tracked.

---

## Week 6 — Remaining Weapons

> **Estimated: 10–14 hrs** | With the full gameplay loop in place, implement the other 4 weapons.

|Task|Est.|
|---|---|
|`SpreadShot` — multi-bullet fan|1–2 hrs|
|`HeavyCannon` — slow fire rate, high-mass bullet with knockback|2 hrs|
|`LaserBeam` — raycast or rapid thin bullets, high ammo drain|2–3 hrs|
|`HomingLauncher` + `Missile` — `Targetable` interface, missile fights gravity to track|3–4 hrs|
|Weapon switching input + HUD ammo display per weapon|2 hrs|

**Checkpoint**: all 5 weapons fire correctly and feel distinct, missile tracks nearest asteroid against gravity.

> ⚠️ **Risk**: homing missile vs. gravity field interaction is genuinely tricky math — budget extra time here.

---

## Week 7 — Power-Up System

> **Estimated: 10–12 hrs**

|Task|Est.|
|---|---|
|`PowerUp` base class + `PowerUpSpawner`|2 hrs|
|`ShieldPowerUp` — instant shield refill|1 hr|
|`SpeedBoostPowerUp` — timed `ActiveEffect` on ship|1–2 hrs|
|`AmmoRefillPowerUp` — full ammo restore|1 hr|
|`GravityWellPowerUp` → spawns `GravityWellEntity` (high mass, finite lifetime)|3 hrs|
|HUD additions: active effect timers|1 hr|
|Gravity well balance playtesting + tuning|1–2 hrs|

**Checkpoint**: all 4 power-ups collectible and functional, gravity well pulls everything including the unshielded player.

> ⚠️ **Risk**: gravity well balance will need dedicated playtesting time — the slingshot mechanic needs to feel fair.

---

## Week 8 — Menus, Polish + Shippable Build

> **Estimated: 12–14 hrs** | Menus and polish merged into one final week.

|Task|Est.|
|---|---|
|`Menu` system: Start, Pause, Game Over states|3 hrs|
|`Button` + `MenuImage` with highlight states|2 hrs|
|Ship preset selection screen (pick 1 of 4 before starting)|2 hrs|
|`ParticleEffect` for explosions, thrust exhaust, shield break|2 hrs|
|Asteroid splitting groundwork (`onDestroy()` returns children, not fully implemented)|1 hr|
|Bug fixes + edge case handling|1 hr|
|Maven shade plugin — fat runnable JAR|1 hr|
|Update UML, write README|1 hr|

**Checkpoint**: shippable v2.0 — full game flow (menu → preset select → play → pause → game over → menu), runs as a single JAR, no critical bugs.

---

## Summary

|Week|Focus|Est. Hours|
|---|---|---|
|1|Project skeleton + game loop|8–10|
|2|Renderer + `Renderable` ⚠️|12–15|
|3|Base hierarchy + interfaces + physics engine|12–15|
|4|Ship + weapon foundation|10–12|
|5|Asteroids + gameplay loop|10–12|
|6|Remaining weapons ⚠️|10–14|
|7|Power-up system|10–12|
|8|Menus + polish + build|12–14|
||**Total**|**~84–104 hrs**|

---

## Key Risks

- **Week 2** is the most likely to slip — Java 2D has quirks. Budget the full 15 hours.
- **Week 6** missiles + gravity interaction may need extra time — homing against a gravity field is genuinely tricky math.
- **Week 7** gravity well balance will need playtesting — budget time for tuning.

---

## Post-v2.0 Backlog (future ideas)

- Asteroid splitting on destruction (infrastructure already in place via `onDestroy()`)
- Enemy ships with AI (architecture already supports new `PhysicsObject` subclasses)
- Ship builder system (upgrade path from `ShipPreset` → `ShipConfig` customization)