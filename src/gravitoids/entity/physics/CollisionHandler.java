package gravitoids.entity.physics;

import java.util.ArrayList;

import gravitoids.entity.Entity;

import gravitoids.math.Vec2;

public final class CollisionHandler {
    private static final double IMPULSE_THRESHOLD = 0.1;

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

    public static void handleCollisionBetween(Entity sourceEntity, Entity targetEntity) {
        PCore sourcePCore = sourceEntity.getPCore();
        PCore targetPCore = targetEntity.getPCore();

        Vec2 distanceVec = sourcePCore.getPosition().sub(targetPCore.getPosition());
        double distance = distanceVec.norm();
        double radius = Math.max(sourcePCore.getSize().getX(), sourcePCore.getSize().getY()) / 2;
        double targetRadius = Math.max(targetPCore.getSize().getX(), targetPCore.getSize().getY()) / 2;
        double combinedRadius = radius + targetRadius;

        if (distance > combinedRadius) {
            return;
        }

        if (distance < 1) {
            distance = 1;
        }

        double overlap = combinedRadius - distance;
        Vec2 normalVec = distanceVec.normalize();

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

        Vec2 relativeVelocity = sourcePCore.getVelocity().sub(targetPCore.getVelocity());

        double speedAlongNormal = relativeVelocity.dot(normalVec);

        if (speedAlongNormal >= 0) {
            return;
        }

        double restitution = 1.2;

        double impulseMag = -(1 + restitution) * speedAlongNormal / invMassTotal;

        if (impulseMag < IMPULSE_THRESHOLD) {
            return;
        }

        Vec2 impulseVec = normalVec.mul(impulseMag);

        sourcePCore.setVelocity(sourcePCore.getVelocity().add(impulseVec.mul(invMass1)));
        targetPCore.setVelocity(targetPCore.getVelocity().sub(impulseVec.mul(invMass2)));

        return;
    }
}
