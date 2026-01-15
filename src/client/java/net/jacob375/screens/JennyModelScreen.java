package net.jacob375.screens;

import net.jacob375.entities.Jenny;
import net.jacob375.entities.Jenny.SERVICES;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class JennyModelScreen extends Screen {
    private final Jenny jenny;
    private Button changeModel;
    private Button followPlayer;
    private Button doggyStart;

    public JennyModelScreen(Component component, Entity jenny) {
        super(component);
        this.jenny = (Jenny) jenny;
    }

    @Override
    protected void init() {
        // DRESS UNDRESS
        String dressUndressTitle = "Dress";
        if (jenny.getModelId() == 0)
            dressUndressTitle = "Undress";
        changeModel = Button.builder(Component.literal(dressUndressTitle), b -> {
            jenny.performServices(SERVICES.DRESS);
            Minecraft.getInstance().setScreen(null);
        }).bounds(20, 20, 120, 20).build();

        // FOLLOW UNFOLLOW PLAYER
        String followStopFollowTitle = " ×8 Follow Player";
        if (jenny.isFollowing())
            followStopFollowTitle = "Stop Following Player";
        followPlayer = Button.builder(Component.literal(followStopFollowTitle), b -> {
            if (jenny.isFollowing()) {
                jenny.performServices(SERVICES.STOPFOLLOW);
            } else {
                jenny.performServices(SERVICES.FOLLOW);
            }
            Minecraft.getInstance().setScreen(null);
        }).bounds(20, 50, 120, 20).build();
        boolean isFollowActive = true;
        Player player = jenny.level().getNearestPlayer(jenny, 8.0);
        if (player != null && !(player.getInventory().countItem(Items.EMERALD) >= 8) && !jenny.isFollowing()) {
            isFollowActive = false;
        }
        followPlayer.active = isFollowActive;

        // DOGGY START
        doggyStart = Button.builder(Component.literal("×8 Doggy"), b -> {
            jenny.performServices(SERVICES.DOGGY);
            Minecraft.getInstance().setScreen(null);
        }).bounds(20, 80, 120, 20).build();

        // ADD BUTTONS TO SCREEN
        addRenderableWidget(changeModel);
        addRenderableWidget(followPlayer);
        addRenderableWidget(doggyStart);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int i, int j, float f) {
        super.render(guiGraphics, i, j, f);

        if (!jenny.isFollowing()) {
            guiGraphics.renderItem(new ItemStack(Items.EMERALD), followPlayer.getX() + 4,
                    followPlayer.getY() + (followPlayer.getHeight() - 16) / 2);
        }

        guiGraphics.renderItem(new ItemStack(Items.DIAMOND), doggyStart.getX() + 4,
                doggyStart.getY() + (doggyStart.getHeight() - 16) / 2);
    }
}
