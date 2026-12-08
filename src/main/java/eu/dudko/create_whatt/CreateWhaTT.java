package eu.dudko.create_whatt;

import com.mojang.logging.LogUtils;
import eu.dudko.create_whatt.config.WhattConfigs;
import eu.dudko.create_whatt.foundation.WhattData;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(CreateWhaTT.ID)
public class CreateWhaTT {
    public static final String ID = "create_whatt";
    public static final String NAME = "Create: WhaTT";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CreateWhaTT(IEventBus eventBus, ModContainer container) {
        WhattConfigs.register(container);
        WhattData.load();
    }

    public static ResourceLocation id(String key) {
        return ResourceLocation.fromNamespaceAndPath(ID, key);
    }

}
