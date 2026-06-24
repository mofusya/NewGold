package net.mofusya.new_gold.clientevent;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.mofusya.new_gold.savedata.syned.CurrencySyncedData;
import net.mofusya.ornatelib.lang.SeptiLong;
import net.mofusya.ornatelib.util.SeptiLongHelper;

@Mod.EventBusSubscriber
public class OverlayEvent {

    @SubscribeEvent
    public static void addOverlay(RenderGuiOverlayEvent event) {
        GuiGraphics guiGraphics = event.getGuiGraphics();
        Minecraft minecraft = Minecraft.getInstance();
        Player player = minecraft.player;
        if (player == null) return;
        Level level = player.level();
        if (!level.isClientSide) return;

        var currencyData = CurrencySyncedData.get();
        SeptiLong amount = currencyData.get(player.getUUID());
        String displayAmount = amount == null ? "0" : amount.toString();

        guiGraphics.pose().pushPose();
        float scale = 1.2f;
        guiGraphics.pose().scale(scale, scale, scale);
        guiGraphics.drawString(minecraft.font, Component.literal("Gold: " + displayAmount), 15, 15, 0xFFFFFF);
        guiGraphics.pose().popPose();
    }
}
