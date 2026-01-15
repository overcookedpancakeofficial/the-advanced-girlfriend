package net.jacob375.entities;

import java.util.UUID;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.jacob375.ModPayloads;
import net.jacob375.TheAdvancedGirlfriend;
import net.jacob375.misc.FollowPlayerGoal;
import net.jacob375.sounds.JennySounds;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.SynchedEntityData.Builder;
import net.minecraft.server.level.ServerPlayer;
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
import software.bernie.geckolib.animation.object.LoopType;
import software.bernie.geckolib.constant.dataticket.DataTicket;

public class Jenny extends PathfinderMob implements GeoEntity {
    // Creates variable for later usage
    private final AnimatableInstanceCache cache = new SingletonAnimatableInstanceCache(this);
    private UUID followPlayerUUID = null;
    private static final String controllerName = "controller";
    private SERVICES currentService = SERVICES.IDLE;

    // Creates variables for model changes
    public static final EntityDataAccessor<Integer> MODEL_ID = SynchedEntityData.defineId(Jenny.class,
            EntityDataSerializers.INT);
    public static final DataTicket<Integer> MODEL_TICKET = DataTicket.create(
            TheAdvancedGirlfriend.MOD_ID + ":jenny_model_id",
            Integer.class);

    // SERVICES FOR JENNY
    public static enum SERVICES {
        DRESS,
        UNDRESS,
        BLOWJOB,
        DOGGY,
        PAIZURI,
        FOLLOW,
        STOPFOLLOW,
        IDLE
    }

    // Constructor setting custom name
    public Jenny(EntityType<? extends PathfinderMob> type, Level world) {
        super(type, world);
        this.setCustomName(Component.literal("Jenny"));
        this.setCustomNameVisible(true);
    }

    // REGISTER GOALS
    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new RandomStrollGoal(this, 1.0, 400));
        this.goalSelector.addGoal(1, new LookAtPlayerGoal(this, Player.class, 6.0f));
    }

    // CREATE MOB ATTRIBUTES
    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D);
    }

    // REGISTER ANIMATIONS
    @Override
    public void registerControllers(ControllerRegistrar controllers) {
        controllers.add(new AnimationController<Jenny>(controllerName, 2, event -> {
            if (event.isMoving()) {
                return event.setAndContinue(RawAnimation.begin().thenLoop("animation.jenny.walk"));
            }

            Player nearby = this.level().getNearestPlayer(this, 3.0);
            if (nearby != null) {
                return event.setAndContinue(RawAnimation.begin().thenPlay("animation.jenny.wave"));
            }

            return event.setAndContinue(RawAnimation.begin().thenLoop("animation.jenny.idle"));
        })
                // TRIGGERABLE ANIMATIONS
                .triggerableAnim("animation.jenny.strip", RawAnimation.begin().thenPlay("animation.jenny.strip"))
                .triggerableAnim("animation.jenny.doggy",
                        RawAnimation.begin().then("animation.jenny.payment", LoopType.PLAY_ONCE).then("animation.jenny.doggystart", LoopType.PLAY_ONCE).then("animation.jenny.doggyslow", LoopType.PLAY_ONCE).then("animation.jenny.doggyfast_soft", LoopType.PLAY_ONCE).then("animation.jenny.doggyfast_hard", LoopType.LOOP))

                // KEYFRAMES
                .setSoundKeyframeHandler(event -> {
                    switch (event.keyframeData().getSound()) {
                        // STRIP
                        case "becomeNude" -> transformModel();
                        case "stripMSG1" -> this.level().getNearestPlayer(this, 8.0).playSound(JennySounds.JENNY_GIGGLE0);

                        // PAYMENT
                        case "paymentMSG1" -> this.level().getNearestPlayer(this, 8.0).playSound(JennySounds.JENNY_HUH1);
                        case "paymentMSG3" ->
                            this.level().getNearestPlayer(this, 8.0).playSound(JennySounds.JENNY_GIGGLE0);
                        case "paymentDone" -> getNextAction("paymentDone");
                    }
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

    // FUNCTIONS FOR MODEL CHANGS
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

    private void transformModel() {
        if (getModelId() == 0) {
            setModelId(1);
        } else {
            setModelId(0);
        }
    }

    public boolean isFollowing() {
        return followPlayerUUID != null ? true : false;
    }

    // WHEN INTERACTING WITH THE ENTITY, THIS RUNS
    @Override
    public InteractionResult interactAt(Player player, Vec3 vec3, InteractionHand interactionHand) {
        if (player.level().isClientSide()) {
            return InteractionResult.SUCCESS;
        }

        // NAME TAGS FUNCTIONALITY
        if (player.getItemInHand(interactionHand).is(Items.NAME_TAG)) {
            this.setCustomName(player.getItemInHand(interactionHand).getHoverName());
            this.setCustomNameVisible(true);

            if (!player.isCreative()) {
                player.getItemInHand(interactionHand).shrink(1);
            }
            return InteractionResult.SUCCESS;
        }

        // OPEN ENTITY SCREEN GUI
        ModPayloads.OpenScreenS2CPayload payload = new ModPayloads.OpenScreenS2CPayload(getId());
        ServerPlayNetworking.send((ServerPlayer) player, payload);
        return InteractionResult.CONSUME;
    }

    // FUNCTIONS FOR FOLLOWING PLAYER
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

    // GET NEXT ACTION ANIMATION
    private void getNextAction(String animationKeyframe) {
        if (animationKeyframe.equals("paymentDone")) {
            if (currentService.equals(SERVICES.DOGGY)) {
                
            }
        }
    }

    public void performServices(SERVICES services) {
        // DRESS UNDRESS
        if (services.equals(SERVICES.DRESS) || services.equals(SERVICES.UNDRESS)) {
            triggerAnim(controllerName, "animation.jenny.strip");
        }

        // FOLLOW PLAYER
        if (services.equals(SERVICES.FOLLOW)) {
            Player player = this.level().getNearestPlayer(this, 8.0);
            if (player != null && player.getInventory().countItem(Items.EMERALD) >= 8) {
                if (!player.isCreative()) {
                    for (var i = 0; i < player.getInventory().getContainerSize(); i++) {
                        ItemStack stack = player.getInventory().getItem(i);

                        if (!stack.is(Items.EMERALD))
                            continue;

                        int remove = Math.min(stack.getCount(), 8);
                        stack.shrink(remove);
                        int amount = 8 - remove;

                        if (stack.isEmpty()) {
                            player.getInventory().setItem(i, ItemStack.EMPTY);
                        }

                        if (amount <= 0) {
                            break;
                        }
                    }
                }

                triggerAnim(controllerName, "animation.jenny.payment");

                this.followPlayerUUID = player.getUUID();

                this.goalSelector.getAvailableGoals().removeIf(g -> g.getGoal() instanceof FollowPlayerGoal);

                // Add new follow goal
                this.goalSelector.addGoal(2, new FollowPlayerGoal(this, player.getUUID(), 1.0, 2.0f, 16.0f, 24.0f));

                level().getPlayerByUUID(player.getUUID())
                        .displayClientMessage(
                                Component.literal(this.getCustomName().getString() + " is now following you!"), true);
            }
        }

        // STOP FOLLOW PLAYER
        if (services.equals(SERVICES.STOPFOLLOW)) {
            Player player = this.level().getNearestPlayer(this, 8.0);
            if (followPlayerUUID != null && followPlayerUUID.equals(player.getUUID())) {
                followPlayerUUID = null;
                player.addItem(new ItemStack(Items.EMERALD, 8));

                this.goalSelector.getAvailableGoals().removeIf(g -> g.getGoal() instanceof FollowPlayerGoal);

                level().getPlayerByUUID(player.getUUID()).displayClientMessage(
                        Component.literal(this.getCustomName().getString() + " has stopped following you!"), true);
            }
        }

        if (services.equals(SERVICES.DOGGY)) {
            currentService = SERVICES.DOGGY;
            triggerAnim(controllerName, "animation.jenny.doggy");
        }
    }
}
