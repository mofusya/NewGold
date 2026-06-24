package net.mofusya.new_gold.command;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraft.commands.Commands;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.mofusya.new_gold.C;
import net.mofusya.new_gold.items.ModItems;

@Mod.EventBusSubscriber
public class ModCommands {

    @SubscribeEvent
    public static void register(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("gold")
                .then(Commands.literal("withdraw")
                        .then(Commands.argument(C.COUNT, IntegerArgumentType.integer(0))
                                .executes(arguments -> {
                                    Player player = arguments.getSource().getPlayer();
                                    int count = arguments.getArgument(C.COUNT, Integer.class);
                                    ModCommandHelper.withdraw(player, count, 0);
                                    return 0;
                                })
                                .then(Commands.argument(C.TIER, IntegerArgumentType.integer(0, ModItems.GOLDS.size())).executes(arguments -> {
                                    Player player = arguments.getSource().getPlayer();
                                    int count = arguments.getArgument(C.COUNT, Integer.class);
                                    int tier = arguments.getArgument(C.TIER, Integer.class);
                                    ModCommandHelper.withdraw(player, count, tier);
                                    return 0;
                                }))
                                .then(Commands.literal("x10").executes(arguments -> {
                                    Player player = arguments.getSource().getPlayer();
                                    int count = arguments.getArgument(C.COUNT, Integer.class);
                                    ModCommandHelper.withdraw(player, count, 1);
                                    return 0;
                                }))
                                .then(Commands.literal("x100").executes(arguments -> {
                                    Player player = arguments.getSource().getPlayer();
                                    int count = arguments.getArgument(C.COUNT, Integer.class);
                                    ModCommandHelper.withdraw(player, count, 2);
                                    return 0;
                                }))
                                .then(Commands.literal("x1,000").executes(arguments -> {
                                    Player player = arguments.getSource().getPlayer();
                                    int count = arguments.getArgument(C.COUNT, Integer.class);
                                    ModCommandHelper.withdraw(player, count, 3);
                                    return 0;
                                }))
                                .then(Commands.literal("x10,000").executes(arguments -> {
                                    Player player = arguments.getSource().getPlayer();
                                    int count = arguments.getArgument(C.COUNT, Integer.class);
                                    ModCommandHelper.withdraw(player, count, 4);
                                    return 0;
                                }))
                                .then(Commands.literal("x100,000").executes(arguments -> {
                                    Player player = arguments.getSource().getPlayer();
                                    int count = arguments.getArgument(C.COUNT, Integer.class);
                                    ModCommandHelper.withdraw(player, count, 5);
                                    return 0;
                                }))
                                .then(Commands.literal("x1,000,000").executes(arguments -> {
                                    Player player = arguments.getSource().getPlayer();
                                    int count = arguments.getArgument(C.COUNT, Integer.class);
                                    ModCommandHelper.withdraw(player, count, 6);
                                    return 0;
                                }))
                                .then(Commands.literal("x10,000,000").executes(arguments -> {
                                    Player player = arguments.getSource().getPlayer();
                                    int count = arguments.getArgument(C.COUNT, Integer.class);
                                    ModCommandHelper.withdraw(player, count, 7);
                                    return 0;
                                }))
                                .then(Commands.literal("x100,000,000").executes(arguments -> {
                                    Player player = arguments.getSource().getPlayer();
                                    int count = arguments.getArgument(C.COUNT, Integer.class);
                                    ModCommandHelper.withdraw(player, count, 8);
                                    return 0;
                                }))
                                .then(Commands.literal("x1,000,000,000").executes(arguments -> {
                                    Player player = arguments.getSource().getPlayer();
                                    int count = arguments.getArgument(C.COUNT, Integer.class);
                                    ModCommandHelper.withdraw(player, count, 9);
                                    return 0;
                                }))
                                .then(Commands.literal("x10,000,000,000").executes(arguments -> {
                                    Player player = arguments.getSource().getPlayer();
                                    int count = arguments.getArgument(C.COUNT, Integer.class);
                                    ModCommandHelper.withdraw(player, count, 10);
                                    return 0;
                                }))
                                .then(Commands.literal("x100,000,000,000").executes(arguments -> {
                                    Player player = arguments.getSource().getPlayer();
                                    int count = arguments.getArgument(C.COUNT, Integer.class);
                                    ModCommandHelper.withdraw(player, count, 11);
                                    return 0;
                                }))
                                .then(Commands.literal("x1,000,000,000,000").executes(arguments -> {
                                    Player player = arguments.getSource().getPlayer();
                                    int count = arguments.getArgument(C.COUNT, Integer.class);
                                    ModCommandHelper.withdraw(player, count, 12);
                                    return 0;
                                }))
                                .then(Commands.literal("x10,000,000,000,000").executes(arguments -> {
                                    Player player = arguments.getSource().getPlayer();
                                    int count = arguments.getArgument(C.COUNT, Integer.class);
                                    ModCommandHelper.withdraw(player, count, 13);
                                    return 0;
                                }))
                                .then(Commands.literal("x100,000,000,000,000").executes(arguments -> {
                                    Player player = arguments.getSource().getPlayer();
                                    int count = arguments.getArgument(C.COUNT, Integer.class);
                                    ModCommandHelper.withdraw(player, count, 14);
                                    return 0;
                                }))
                                .then(Commands.literal("x1,000,000,000,000,000").executes(arguments -> {
                                    Player player = arguments.getSource().getPlayer();
                                    int count = arguments.getArgument(C.COUNT, Integer.class);
                                    ModCommandHelper.withdraw(player, count, 15);
                                    return 0;
                                }))
                        )
                )
                .then(Commands.literal("deposit").executes(arguments -> {
                                    Player player = arguments.getSource().getPlayer();
                                    ModCommandHelper.deposit(player);
                                    return 0;
                                })
                                .then(Commands.literal("all").executes(arguments -> {
                                    Player player = arguments.getSource().getPlayer();
                                    ModCommandHelper.depositAll(player);
                                    return 0;
                                }))
                )
        );
    }
}
