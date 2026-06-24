package net.mofusya.new_gold.items;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.mofusya.new_gold.C;

public class ModTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, C.MOD_ID);

    public static final RegistryObject<CreativeModeTab> MAIN = TABS.register("main", () ->
            CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.GOLDS.get(0).get()))
                    .title(Component.translatable("tab." + C.MOD_ID + ".main"))
                    .displayItems((parameters, output) -> {
                        output.acceptAll(ModItems.ITEMS.getMainItems().stream().map(RegistryObject::get).map(ItemStack::new).toList());
                    })
                    .build());
}
