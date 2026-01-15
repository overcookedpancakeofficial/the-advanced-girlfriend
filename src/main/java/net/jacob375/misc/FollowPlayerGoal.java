package net.jacob375.misc;

import java.util.EnumSet;
import java.util.UUID;

import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.levelgen.Heightmap;

public class FollowPlayerGoal extends Goal {
    private final PathfinderMob mob;
    private UUID ownerUUID;
    private Player owner;
    private final double speed;
    private final float minDist;
    private final float maxDist;
    private final float teleportDist; // distance at which to teleport

    public FollowPlayerGoal(PathfinderMob mob, UUID ownerUUID, double speed, float minDist, float maxDist,
            float teleportDist) {
        this.mob = mob;
        this.ownerUUID = ownerUUID;
        this.speed = speed;
        this.minDist = minDist;
        this.maxDist = maxDist;
        this.teleportDist = teleportDist;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        owner = mob.level().getPlayerByUUID(ownerUUID);
        if (owner == null)
            return false;

        double distanceSq = mob.distanceToSqr(owner);
        return distanceSq > minDist * minDist && distanceSq < maxDist * maxDist;
    }

    @Override
    public void tick() {
        if (owner == null)
            return;

        double distanceSq = mob.distanceToSqr(owner);

        // If too far away, teleport near the player
        if (distanceSq > teleportDist * teleportDist) {
            teleportNearOwner();
        } else {
            // Otherwise, just walk
            mob.getNavigation().moveTo(owner, speed);
        }
    }

    private void teleportNearOwner() {
        if (owner == null)
            return;

        double ownerX = owner.getX();
        double ownerY = owner.getY();
        double ownerZ = owner.getZ();

        // Try a 3x1x3 area around the player
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                double x = ownerX + dx + 0.5;
                double y = ownerY;
                double z = ownerZ + dz + 0.5;

                // Adjust y to ground level if needed
                y = mob.level().getHeight(Heightmap.Types.WORLD_SURFACE, (int) x, (int) z);

                // Check if teleport spot is safe
                if (mob.level()
                        .noCollision(mob.getBoundingBox().move(x - mob.getX(), y - mob.getY(), z - mob.getZ()))) {
                    mob.teleportTo(x, y, z);
                    mob.getNavigation().stop(); // stop navigation after teleport
                    return;
                }
            }
        }

        // Fallback: if nothing found, just teleport on top of player
        mob.teleportTo(ownerX, ownerY + 1, ownerZ);
        mob.getNavigation().stop();
    }

    @Override
    public boolean canContinueToUse() {
        return owner != null && !owner.isDeadOrDying() && mob.distanceToSqr(owner) > minDist * minDist;
    }
}
