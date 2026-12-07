package eu.dudko.create_whatt.command.client;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import eu.dudko.create_whatt.foundation.WhattData;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public class ClearStoredNamesCommand {

    public static LiteralArgumentBuilder<CommandSourceStack> command() {
        return Commands.literal("clear_stored_names").executes(ctx -> {
            WhattData.STORED_NAMES.clear();
            WhattData.save();
            ctx
                    .getSource()
                    .sendSuccess(() -> Component.translatable("create_whatt.commands.clear_stored_names.success"),
                            true);
            return Command.SINGLE_SUCCESS;
        });
    }

}
