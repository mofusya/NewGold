package net.mofusya.new_gold.items;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;
import net.mofusya.new_gold.C;
import net.mofusya.new_gold.items.item.GoldItem;
import net.mofusya.ornatelib.registries.OrnateItemDeferredRegister;

import java.util.ArrayList;
import java.util.stream.IntStream;

public class ModItems {
    public static final OrnateItemDeferredRegister ITEMS = OrnateItemDeferredRegister.create(C.MOD_ID);

    public static final ArrayList<RegistryObject<Item>> GOLDS = new ArrayList<>();

    static {
        createGolds(16);
    }

    public static void createGolds(int count) {
        for (int i = 0; i < count; i++) {
            float multiplier = 1;
            for (int j = 0; j < i; j++) {
                multiplier *= 10;
            }
            float finalMultiplier = multiplier;
            GOLDS.add(ITEMS.register("gold_tier" + i, build -> new GoldItem(build, finalMultiplier)));
        }
    }
}
