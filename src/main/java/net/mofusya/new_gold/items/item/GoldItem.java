package net.mofusya.new_gold.items.item;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.mofusya.new_gold.network.ModPackets;
import net.mofusya.new_gold.savedata.CurrencySavedData;
import net.mofusya.ornatelib.item.FoilItem;
import net.mofusya.ornatelib.lang.SeptiLong;

public class GoldItem extends FoilItem implements IGoldItem {

    private final float multiplier;

    public GoldItem(Properties build, float multiplier) {
        super(build.fireResistant());
        this.multiplier = multiplier;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (!player.level().isClientSide) {
            ItemStack itemStack = player.getItemInHand(hand);

            var currencyData = CurrencySavedData.get((ServerLevel) level).getPlayerGolds();
            SeptiLong amount = new SeptiLong(itemStack.getCount()).multiply(((IGoldItem) itemStack.getItem()).getMultiplier());
            SeptiLong pAmount = currencyData.get(player.getUUID());
            if (pAmount == null) {
                currencyData.put(player.getUUID(), new SeptiLong());
                pAmount = currencyData.get(player.getUUID());
            }

            pAmount.add(amount);
            CurrencySavedData.sync((ServerPlayer) player);
            itemStack.setCount(0);

            ModPackets.PLAY_LEVEL_SOUND.send2Player((ServerPlayer) player);
        }

        return super.use(level, player, hand);
    }

    @Override
    public float getMultiplier() {
        return this.multiplier;
    }
}
