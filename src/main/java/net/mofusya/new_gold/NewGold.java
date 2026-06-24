package net.mofusya.new_gold;

import com.mojang.logging.LogUtils;
import net.minecraft.world.item.Item;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.RegistryObject;
import net.mofusya.new_gold.command.ModCommandHelper;
import net.mofusya.new_gold.items.ModItems;
import net.mofusya.new_gold.items.ModTabs;
import net.mofusya.new_gold.network.ModPackets;
import org.slf4j.Logger;

@Mod(NewGold.MOD_ID)
public class NewGold {
    public static final String MOD_ID = "new_gold";
    private static final Logger LOGGER = LogUtils.getLogger();

    public NewGold() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModItems.ITEMS.register(modEventBus);
        ModTabs.TABS.register(modEventBus);
        ModPackets.PACKETS.register();

        MinecraftForge.EVENT_BUS.register(this);
    }

    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientSetup {

        @SubscribeEvent
        public static void registerItemColors(RegisterColorHandlersEvent.Item event) {
            for (int i = 0; i < ModItems.GOLDS.size(); i++) {
                RegistryObject<Item> gold = ModItems.GOLDS.get(i);

                int finalI = i;
                event.register((itemStack, tintIndex) -> {
                    if (tintIndex == 0) {
                        return 0xFFFFFF - 0x101010 * finalI;
                    }
                    return 0xFFFFFF;
                }, gold.get());
            }
        }
    }
}
