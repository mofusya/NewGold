package net.mofusya.new_gold.savedata;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.level.saveddata.SavedData;
import net.mofusya.new_gold.C;
import net.mofusya.new_gold.network.ModPackets;
import net.mofusya.ornatelib.lang.SeptiLong;
import net.mofusya.ornatelib.util.ArrayMap;

import java.util.Arrays;
import java.util.UUID;

public class CurrencySavedData extends SavedData {
    private static final String SAVED_LOC = C.MOD_ID + ":currency_amounts";
    private final ArrayMap<UUID, SeptiLong> playerGolds = new ArrayMap<>();

    public static CurrencySavedData get(ServerLevel server) {
        return server.getDataStorage().computeIfAbsent(
                CurrencySavedData::load,
                CurrencySavedData::new,
                SAVED_LOC
        );
    }

    public static CurrencySavedData load(CompoundTag tag) {
        CurrencySavedData data = new CurrencySavedData();
        JsonArray valuesArray = JsonParser.parseString(tag.getString(SAVED_LOC)).getAsJsonArray();

        valuesArray.asList().stream().map(JsonElement::getAsJsonObject).forEach(playerGoldObject -> {

            JsonArray amountArray = GsonHelper.getAsJsonArray(playerGoldObject, C.AMOUNT);
            long[] amountLayers = new long[SeptiLong.LAYER_SIZE];
            for (int i = 0; i < amountArray.asList().size(); i++) {
                amountLayers[i] = amountArray.get(i).getAsLong();
            }

            data.playerGolds.put(
                    UUID.fromString(GsonHelper.getAsString(playerGoldObject, C.UUID)),
                    SeptiLong.createFromList(amountLayers)
            );
        });

        return data;
    }

    @Override
    public CompoundTag save(CompoundTag tag) {
        JsonArray valuesArray = new JsonArray();
        this.playerGolds.forEach((uuid, amount) -> {
            JsonObject playerGoldObject = new JsonObject();
            playerGoldObject.addProperty(C.UUID, uuid.toString());

            JsonArray amountArray = new JsonArray();
            Arrays.stream(amount.getLayer()).forEach(amountArray::add);
            playerGoldObject.add(C.AMOUNT, amountArray);

            valuesArray.add(playerGoldObject);
        });

        tag.putString(SAVED_LOC, valuesArray.toString());
        return tag;
    }

    public ArrayMap<UUID, SeptiLong> getPlayerGolds() {
        return this.playerGolds;
    }

    public static void sync(ServerPlayer serverPlayer) {
        ModPackets.CURRENCY_SYNC.send2Player(serverPlayer);
    }
}
