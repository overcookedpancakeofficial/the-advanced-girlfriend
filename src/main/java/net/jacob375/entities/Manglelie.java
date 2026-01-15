package net.jacob375.entities;

import java.util.UUID;

import net.jacob375.TheAdvancedGirlfriend;
import net.jacob375.misc.FollowPlayerGoal;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.SynchedEntityData.Builder;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;

import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animatable.instance.SingletonAnimatableInstanceCache;
import software.bernie.geckolib.animatable.manager.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.constant.dataticket.DataTicket;

public class Manglelie extends PathfinderMob implements GeoEntity {
    private final AnimatableInstanceCache cache = new SingletonAnimatableInstanceCache(this);
    private UUID followPlayerUUID = null;

    public static final EntityDataAccessor<Integer> MODEL_ID = SynchedEntityData.defineId(Manglelie.class,
            EntityDataSerializers.INT);
    public static final DataTicket<Integer> MODEL_TICKET = DataTicket.create(
            TheAdvancedGirlfriend.MOD_ID + ":manglelie_model_id",
            Integer.class);

    public Manglelie(EntityType<? extends PathfinderMob> type, Level world) {
        super(type, world);
        this.setCustomName(Component.literal("Manglelie"));
        this.setCustomNameVisible(true);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new RandomStrollGoal(this, 1.0, 400));
        this.goalSelector.addGoal(1, new LookAtPlayerGoal(this, Player.class, 6.0f));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D);
    }

    @Override
    public void registerControllers(ControllerRegistrar controllers) {
        controllers.add(new AnimationController<Manglelie>("controller", 2, event -> {
            if (event.isMoving()) {
                return event.setAndContinue(RawAnimation.begin().thenLoop("animation.manglelie.walk"));
            }

            Player nearby = this.level().getNearestPlayer(this, 3.0);
            if (nearby != null) {
                return event.setAndContinue(RawAnimation.begin().thenPlay("animation.manglelie.sit_on_galath"));
            }

            return event.setAndContinue(RawAnimation.begin().thenLoop("animation.manglelie.idle"));
        }));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    @Override
    public boolean isPersistenceRequired() {
        return true;
    }

    @Override
    public void tick() {
        super.tick();
        this.setPersistenceRequired();
    }

    @Override
    protected void defineSynchedData(Builder builder) {
        super.defineSynchedData(builder);
        builder.define(MODEL_ID, 0);
    }

    public int getModelId() {
        return this.entityData.get(MODEL_ID);
    }

    public void setModelId(int id) {
        this.entityData.set(MODEL_ID, id);
    }

    @Override
    public InteractionResult interactAt(Player player, Vec3 vec3, InteractionHand interactionHand) {
        if (player.level().isClientSide()) {
            return InteractionResult.SUCCESS;
        }

        // NAME TAGS
        if (player.getItemInHand(interactionHand).is(Items.NAME_TAG)) {
            this.setCustomName(player.getItemInHand(interactionHand).getHoverName());
            this.setCustomNameVisible(true);

            // Optional: consume the name tag item if you want
            if (!player.isCreative()) {
                player.getItemInHand(interactionHand).shrink(1);
            }
            return InteractionResult.SUCCESS;
        }

        if (followPlayerUUID != null && followPlayerUUID.equals(player.getUUID())) {
            followPlayerUUID = null;

            player.addItem(new ItemStack(Items.EMERALD, 8));

            // Remove the FollowPlayerGoal for this UUID
            this.goalSelector.getAvailableGoals().removeIf(g -> g.getGoal() instanceof FollowPlayerGoal);

            level().getPlayerByUUID(player.getUUID())
                    .displayClientMessage(
                            Component.literal(this.getCustomName().getString() + " has stopped following you!"), true);
            return InteractionResult.SUCCESS;
        }

        if (player.getItemInHand(interactionHand).is(Items.EMERALD)
                && player.getItemInHand(interactionHand).getCount() >= 8) {

            if (!player.isCreative())
                player.getItemInHand(interactionHand).shrink(8);

            this.followPlayerUUID = player.getUUID();

            // Remove old follow goal if exists
            this.goalSelector.getAvailableGoals().removeIf(g -> g.getGoal() instanceof FollowPlayerGoal);

            // Add new follow goal
            this.goalSelector.addGoal(2, new FollowPlayerGoal(this, player.getUUID(), 1.0, 2.0f, 16.0f, 24.0f));

            level().getPlayerByUUID(player.getUUID())
                    .displayClientMessage(
                            Component.literal(this.getCustomName().getString() + " is now following you!"), true);

            return InteractionResult.SUCCESS;
        }

        if (getModelId() == 0) {
            setModelId(1);
        } else {
            setModelId(0);
        }
        return InteractionResult.CONSUME;
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput valueOutput) {
        super.addAdditionalSaveData(valueOutput);
        if (followPlayerUUID != null) {
            valueOutput.putString("FollowPlayerUUID", followPlayerUUID.toString());
        }
    }

    @Override
    protected void readAdditionalSaveData(ValueInput valueInput) {
        super.readAdditionalSaveData(valueInput);
        if (valueInput.contains("FollowPlayerUUID")) {
            followPlayerUUID = UUID.fromString(valueInput.getString("FollowPlayerUUID").get());
            // Re-add follow goal if necessary
            this.goalSelector.getAvailableGoals().removeIf(g -> g.getGoal() instanceof FollowPlayerGoal);
            this.goalSelector.addGoal(2, new FollowPlayerGoal(this, followPlayerUUID, 1.0, 2.0f, 16.0f, 24.0f));
        }
    }
}
