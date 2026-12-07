package eu.dudko.create_whatt;

import com.simibubi.create.content.trains.entity.Train;
import eu.dudko.create_whatt.command.client.ClearStoredNamesCommand;
import eu.dudko.create_whatt.config.WhattConfigs;
import eu.dudko.create_whatt.foundation.WhattData;
import eu.dudko.create_whatt.foundation.scheduler.Scheduler;
import net.minecraft.commands.Commands;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

import java.util.function.Supplier;

@Mod(value = CreateWhaTT.ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = CreateWhaTT.ID)
public class CreateWhaTTClient {

    public static Train HOVERED_TRAIN = null;
    public static Train HOVERED_MENU_TRAIN = null;

    public static Train getHoveredTrain() {
        if (HOVERED_TRAIN != null) {
            return HOVERED_TRAIN;
        }
        return HOVERED_MENU_TRAIN;
    }

    private final ModContainer container;

    public CreateWhaTTClient(ModContainer container, IEventBus eventBus) {
        this.container = container;
        eventBus.addListener(this::onLoadComplete);
        Scheduler.INSTANCE.addTask(CreateWhaTT.id("save_data"), WhattData.createSaveTask());
    }

    private void onLoadComplete(FMLLoadCompleteEvent event) {
        Supplier<IConfigScreenFactory>
                configScreen =
                () -> (mc, previousScreen) -> WhattConfigs.createConfigScreen(previousScreen);
        container.registerExtensionPoint(IConfigScreenFactory.class, configScreen);
    }

    @SubscribeEvent
    public static void onRegisterClientCommands(RegisterClientCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("whatt_client").then(ClearStoredNamesCommand.command()));
    }

    @SubscribeEvent
    public static void onLoggingOut(ClientPlayerNetworkEvent.LoggingOut event) {
        WhattData.save(); // TODO - verify if it works when closing the game
    }


}
