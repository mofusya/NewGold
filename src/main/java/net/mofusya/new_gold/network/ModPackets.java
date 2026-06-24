package net.mofusya.new_gold.network;

import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Player;
import net.mofusya.new_gold.C;
import net.mofusya.new_gold.network.packet.CurrencySyncPacket;
import net.mofusya.ornatelib.registries.network.PacketRegister;
import net.mofusya.ornatelib.registries.network.packet.SimpleClientPacket;

public class ModPackets {

    public static final PacketRegister PACKETS = new PacketRegister(C.MOD_ID);

    public static final CurrencySyncPacket.Request CURRENCY_SYNC_REQUEST = PACKETS.register(new CurrencySyncPacket.Request("currency_sync_request"));
    public static final CurrencySyncPacket CURRENCY_SYNC = PACKETS.register(new CurrencySyncPacket("currency_sync"));
    public static final SimpleClientPacket PLAY_LEVEL_SOUND = PACKETS.register(new SimpleClientPacket("play_level_sound", () -> {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;
        player.playSound(SoundEvents.PLAYER_LEVELUP);
    }));
}
