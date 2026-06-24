package net.mofusya.new_gold.network.packet;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.GsonHelper;
import net.minecraftforge.network.NetworkEvent;
import net.mofusya.new_gold.C;
import net.mofusya.new_gold.savedata.syned.CurrencySyncedData;
import net.mofusya.new_gold.network.ModPackets;
import net.mofusya.new_gold.savedata.CurrencySavedData;
import net.mofusya.ornatelib.lang.SeptiLong;
import net.mofusya.ornatelib.registries.network.packet.ClientPacket;
import net.mofusya.ornatelib.registries.network.packet.ServerPacket;
import net.mofusya.ornatelib.util.ArrayMap;

import java.util.UUID;
import java.util.function.Supplier;

public class CurrencySyncPacket extends ClientPacket {

    private ArrayMap<UUID, SeptiLong> playerGolds = new ArrayMap<>();

    public CurrencySyncPacket(String id) {
        super(id);
    }

    @Override
    public <T extends ClientPacket> void encode(T packet, FriendlyByteBuf buffer) {
        super.encode(packet, buffer);

        JsonArray valuesArray = new JsonArray();
        this.playerGolds.forEach((uuid, amount) -> {
            JsonObject playerGoldObject = new JsonObject();
            playerGoldObject.addProperty(C.UUID, uuid.toString());

            JsonArray amountArray = new JsonArray();
            for (long layer : amount.getLayer()) {
                amountArray.add(layer);
            }
            playerGoldObject.add(C.AMOUNT, amountArray);

            valuesArray.add(playerGoldObject);
        });

        buffer.writeUtf(valuesArray.toString());
    }

    @Override
    public <T extends ClientPacket> T decode(FriendlyByteBuf buffer) {
        CurrencySyncPacket toReturn = super.decode(buffer);

        JsonArray valuesArray = JsonParser.parseString(buffer.readUtf()).getAsJsonArray();

        valuesArray.asList().stream().map(JsonElement::getAsJsonObject).forEach(playerGoldObject -> {
            JsonArray amountArray = GsonHelper.getAsJsonArray(playerGoldObject, C.AMOUNT);
            long[] amountLayers = new long[SeptiLong.LAYER_SIZE];
            for (int i = 0; i < amountArray.asList().size(); i++) {
                amountLayers[i] = amountArray.get(i).getAsLong();
            }

            toReturn.playerGolds.put(
                    UUID.fromString(GsonHelper.getAsString(playerGoldObject, C.UUID)),
                    SeptiLong.createFromList(amountLayers)
            );
        });

        return (T) toReturn;
    }

    @Override
    public <T extends ClientPacket> void handle(T packet, Supplier<NetworkEvent.Context> contextSupplier) {
        this.playerGolds = ((CurrencySyncPacket) packet).playerGolds;
        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() -> {
            CurrencySyncedData.set(((CurrencySyncPacket) packet).playerGolds);
        });
        context.setPacketHandled(true);
    }

    @Override
    protected ClientPacket newSelf() {
        return new CurrencySyncPacket(this.id);
    }

    @Override
    public void send2Player(ServerPlayer player) {
        this.playerGolds.putAll(CurrencySavedData.get((ServerLevel) player.level()).getPlayerGolds());
        super.send2Player(player);
    }

    @Override
    protected void run() {
    }

    public static class Request extends ServerPacket {

        private UUID playerUid;

        public Request(String id) {
            super(id);
        }

        @Override
        public <T extends ServerPacket> void encode(T packet, FriendlyByteBuf buffer) {
            super.encode(packet, buffer);

            buffer.writeUUID(((Request) packet).playerUid);
        }

        @Override
        public <T extends ServerPacket> T decode(FriendlyByteBuf buffer) {
            Request toReturn = super.decode(buffer);

            toReturn.playerUid = buffer.readUUID();

            return (T) toReturn;
        }

        @Override
        public <T extends ServerPacket> void handle(T packet, Supplier<NetworkEvent.Context> contextSupplier) {
            this.playerUid = ((Request) packet).playerUid;
            super.handle(packet, contextSupplier);
        }

        @Override
        protected ServerPacket newSelf() {
            return new Request(this.id);
        }

        @Override
        protected void run(ServerPlayer serverPlayer, int i) {
            ModPackets.CURRENCY_SYNC.send2Player(serverPlayer);
        }
    }
}
