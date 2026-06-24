package net.mofusya.new_gold.savedata.syned;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.mofusya.new_gold.network.ModPackets;
import net.mofusya.ornatelib.lang.SeptiLong;
import net.mofusya.ornatelib.util.ArrayMap;

import java.util.UUID;

@OnlyIn(Dist.CLIENT)
public class CurrencySyncedData {
    private static final ArrayMap<UUID, SeptiLong> playerGolds = new ArrayMap<>();

    public static void set(ArrayMap<UUID, SeptiLong> pPlayerGolds){
        playerGolds.putAll(pPlayerGolds);
    }

    public static ArrayMap<UUID, SeptiLong> get(){
        return playerGolds;
    }

    public static void sync(){
        ModPackets.CURRENCY_SYNC_REQUEST.send2Server(0);
    }
}
