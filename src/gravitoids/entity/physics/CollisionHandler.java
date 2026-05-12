package gravitoids.entity.physics;

import java.util.ArrayList;

import gravitoids.entity.Damageable;
import gravitoids.entity.Entity;
import gravitoids.entity.ship.module.weapon.projectile.Projectile;
import gravitoids.math.Vec2;

/**
 * Statically used, handles collision between entities
 */
public final class CollisionHandler {
    private static final double IMPULSE_THRESHOLD = 0.1;
    private static final double DAMAGE_FACTOR = 0.02;
    private static final double RESTITUTION = 1.2;

    /**
     * Handles collision between all entities in a given List
     */
    public static void handleCollisionBetweenMultiple(ArrayList<Entity> entities) {
        for (int i = 0; i < entities.size(); ++i) {
            Entity sourceEntity = entities.get(i);
            if (sourceEntity == null) {
                continue;
            }
            if (!sourceEntity.isCollidable()) {
                continue;
            }
            for (int j = i + 1; j < entities.size(); ++j) {
                Entity targetEntity = entities.get(j);
                if (targetEntity == null) {
                    continue;
                }
                if (!targetEntity.isCollidable()) {
                    continue;
                }
                handleCollisionBetween(sourceEntity, targetEntity);
            }
        }
    }

    /**
     * Handles collision between source and target entities
     */
    public static void handleCollisionBetween(Entity sourceEntity, Entity targetEntity) {
        PCore sourcePCore = sourceEntity.getPCore();
        PCore targetPCore = targetEntity.getPCore();

        Vec2 distanceVec = sourcePCore.getPosition().sub(targetPCore.getPosition());
        double distance = distanceVec.norm();
        double sourceRadius = Math.max(sourcePCore.getSize().getX(), sourcePCore.getSize().getY()) / 2;
        double targetRadius = Math.max(targetPCore.getSize().getX(), targetPCore.getSize().getY()) / 2;
        double combinedRadius = sourceRadius + targetRadius;

        if (distance > combinedRadius) {
            return;
        }

        if (distance < 1) {
            distance = 1;
        }

        Vec2 normalVec = distanceVec.normalize();
        Vec2 relativeVelocity = sourcePCore.getVelocity().sub(targetPCore.getVelocity());

        double speedAlongNormal = relativeVelocity.dot(normalVec);

        if (speedAlongNormal >= 0) {
            return;
        }

        applyDamage(sourceEntity, targetEntity, relativeVelocity);
        if (sourceEntity instanceof Damageable sourceDamageable) {
            if (!sourceDamageable.isAlive()) {
                return;
            }
        }
        if (targetEntity instanceof Damageable targetDamageable) {
            if (!targetDamageable.isAlive()) {
                return;
            }
        }

        double overlap = combinedRadius - distance;

        double invMass1 = 1.0 / sourcePCore.getMass();
        double invMass2 = 1.0 / targetPCore.getMass();
        double invMassTotal = invMass1 + invMass2;

        Vec2 correction = normalVec.mul(overlap);

        Vec2 correction1 = correction.mul(invMass1 / invMassTotal);
        sourcePCore.setPosition(sourcePCore.getPosition().add(correction1));

        Vec2 correction2 = correction.mul(invMass2 / invMassTotal);
        targetPCore.setPosition(targetPCore.getPosition().sub(correction2));

        distanceVec = sourcePCore.getPosition().sub(targetPCore.getPosition());
        normalVec = distanceVec.normalize();

        double impulseMag = -(1 + RESTITUTION) * speedAlongNormal / invMassTotal;

        if (impulseMag < IMPULSE_THRESHOLD) {
            return;
        }

        Vec2 impulseVec = normalVec.mul(impulseMag);

        sourcePCore.setVelocity(sourcePCore.getVelocity().add(impulseVec.mul(invMass1)));
        targetPCore.setVelocity(targetPCore.getVelocity().sub(impulseVec.mul(invMass2)));
    }

    private static void applyDamage(Entity sourceEntity, Entity targetEntity, Vec2 relativeVelocity) {
        if (sourceEntity instanceof Projectile &&
            targetEntity instanceof Projectile) {
            return;
        }

        PCore sourcePCore = sourceEntity.getPCore();
        PCore targetPCore = targetEntity.getPCore();

        double absSpeedAlongNormal = Math.abs(relativeVelocity.norm());

        if (absSpeedAlongNormal < 1) {
            return;
        }

        double sourceDamage = DAMAGE_FACTOR * absSpeedAlongNormal * targetPCore.getMass();
        double targetDamage = DAMAGE_FACTOR * absSpeedAlongNormal * sourcePCore.getMass();

        if (sourceEntity instanceof Projectile sourceProjectile) {
            targetDamage *= sourceProjectile.getDamageMultiplyer();
        }
        if (targetEntity instanceof Projectile targetProjectile) {
            sourceDamage *= targetProjectile.getDamageMultiplyer();
        }

        if (sourceEntity instanceof Damageable sourceDamageable) {
            sourceDamageable.takeDamage(sourceDamage);
        }
        if (targetEntity instanceof Damageable targetDamageable) {
            targetDamageable.takeDamage(targetDamage);
        }
    }
}
