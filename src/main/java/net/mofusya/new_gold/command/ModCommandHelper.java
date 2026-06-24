package net.mofusya.new_gold.command;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.mofusya.new_gold.C;
import net.mofusya.new_gold.items.ModItems;
import net.mofusya.new_gold.items.item.IGoldItem;
import net.mofusya.new_gold.network.ModPackets;
import net.mofusya.new_gold.savedata.CurrencySavedData;
import net.mofusya.ornatelib.lang.SeptiLong;
import net.mofusya.ornatelib.util.SeptiLongHelper;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;

public class ModCommandHelper {
    protected static void withdraw(@Nullable Player player, int count, int itemIndex) {
        if (player == null) return;
        if (!(player.level() instanceof ServerLevel server)) return;

        Item item =  ModItems.GOLDS.get(itemIndex).get();
        if (count > getSpaceInInventory(player, item)){
            player.displayClientMessage(Component.translatable("cmd." + C.MOD_ID + ".err.inventory").withStyle(ChatFormatting.RED), false);
            return;
        }
        IGoldItem goldItem = (IGoldItem) item;

        var currencyData = CurrencySavedData.get(server).getPlayerGolds();
        SeptiLong pAmount = currencyData.get(player.getUUID());
        if (pAmount == null) {
            currencyData.put(player.getUUID(), new SeptiLong());
            player.displayClientMessage(Component.translatable("cmd." + C.MOD_ID + ".err.currency").withStyle(ChatFormatting.RED), false);
            return;
        }

        SeptiLong amount = new SeptiLong(count).multiply(goldItem.getMultiplier());
        if (pAmount.isGreaterOrSameThan(amount)) {
            player.addItem(new ItemStack(item, count));
            pAmount.remove(amount);
            CurrencySavedData.sync((ServerPlayer) player);

            player.displayClientMessage(Component.translatable("cmd." + C.MOD_ID + ".success.withdraw", SeptiLongHelper.convertToStringAndAddSuffix(amount)), false);
        } else {
            player.displayClientMessage(Component.translatable("cmd." + C.MOD_ID + ".err.currency").withStyle(ChatFormatting.RED), false);
        }
    }

    protected static void deposit(@Nullable Player player) {
        if (player == null) return;
        if (!(player.level() instanceof ServerLevel server)) return;

        ItemStack itemStack = player.getMainHandItem();
        if (!(itemStack.getItem() instanceof IGoldItem)) {
            player.displayClientMessage(Component.translatable("cmd." + C.MOD_ID + ".err.item").withStyle(ChatFormatting.RED), false);
            return;
        }

        var currencyData = CurrencySavedData.get(server).getPlayerGolds();
        SeptiLong amount = new SeptiLong(itemStack.getCount()).multiply(((IGoldItem) itemStack.getItem()).getMultiplier());
        SeptiLong pAmount = currencyData.get(player.getUUID());
        if (pAmount == null) {
            currencyData.put(player.getUUID(), new SeptiLong());
            pAmount = currencyData.get(player.getUUID());
        }

        pAmount.add(amount);
        CurrencySavedData.sync((ServerPlayer) player);
        itemStack.setCount(0);

        player.displayClientMessage(Component.translatable("cmd." + C.MOD_ID + ".success.deposit", SeptiLongHelper.convertToStringAndAddSuffix(amount)), false);
        ModPackets.PLAY_LEVEL_SOUND.send2Player((ServerPlayer) player);
    }

    protected static void depositAll(@Nullable Player player) {
        if (player == null) return;
        if (!(player.level() instanceof ServerLevel server)) return;

        ArrayList<ItemStack> inventory = new ArrayList<>(player.getInventory().items);
        inventory.add(player.getOffhandItem());

        SeptiLong amount = new SeptiLong();
        for (ItemStack itemStack : inventory) {
            if (!(itemStack.getItem() instanceof IGoldItem)) continue;

            amount.add(new SeptiLong(itemStack.getCount()).multiply(((IGoldItem) itemStack.getItem()).getMultiplier()));
            itemStack.setCount(0);
        }

        var currencyData = CurrencySavedData.get(server).getPlayerGolds();

        SeptiLong pAmount = currencyData.get(player.getUUID());
        if (pAmount == null) {
            currencyData.put(player.getUUID(), new SeptiLong());
            pAmount = currencyData.get(player.getUUID());
        }

        pAmount.add(amount);
        CurrencySavedData.sync((ServerPlayer) player);

        player.displayClientMessage(Component.translatable("cmd." + C.MOD_ID + ".success.deposit", SeptiLongHelper.convertToStringAndAddSuffix(amount)), false);
        ModPackets.PLAY_LEVEL_SOUND.send2Player((ServerPlayer) player);
    }

    private static int getSpaceInInventory(Player player, Item item) {
        int capacity = 0;
        for (ItemStack itemStack : player.getInventory().items) {
            if (itemStack.isEmpty()) capacity += 64;
            if (itemStack.is(item)) capacity += (64 - itemStack.getCount());
        }
        return capacity;
    }
}
