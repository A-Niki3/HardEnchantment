package org.niki.hardenchantment.Command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import org.niki.hardenchantment.Config;

public class ConfigChangeCommand {
    @SubscribeEvent
    public void onRegisterCommands(RegisterCommandsEvent event){
        event.getDispatcher().register(
                Commands.literal("hardenchantment")
                        .then(Commands.literal("config")
                                .requires(source -> source.hasPermission(2))
                                .then(Commands.literal("enabled")
                                        .then(Commands.argument("enable", BoolArgumentType.bool())
                                                .executes(ctx -> {
                                                    boolean enable = BoolArgumentType.getBool(ctx, "enable");

                                                    Config.ENABLED.set(enable);
                                                    Config.SPEC.save();

                                                    ctx.getSource().sendSuccess(
                                                            () -> Component.literal("enabled: " + enable),
                                                            false
                                                    );

                                                    return Command.SINGLE_SUCCESS;
                                                })
                                        )
                                )
                                .then(Commands.literal("xpCorrect")
                                        .then(Commands.argument("xpCorrect", IntegerArgumentType.integer(0, 100))
                                                .executes(ctx -> {
                                                    int xpCorrect = IntegerArgumentType.getInteger(ctx, "xpCorrect");

                                                    Config.XP_CORRECTION.set(xpCorrect);
                                                    Config.SPEC.save();

                                                    ctx.getSource().sendSuccess(
                                                            () -> Component.literal("xpCorrection: " + xpCorrect),
                                                            false
                                                    );

                                                    return Command.SINGLE_SUCCESS;
                                                })
                                        )
                                )
                        )
        );
    }
}
