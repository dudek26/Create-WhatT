package eu.dudko.create_whatt.config;

import com.mojang.logging.annotations.MethodsReturnNonnullByDefault;
import net.createmod.catnip.config.ConfigBase;
import net.createmod.catnip.config.ui.ConfigAnnotations;

import javax.annotation.ParametersAreNonnullByDefault;

@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault
public class CClient extends ConfigBase {

    public final ConfigGroup client = group(0, "client", Comments.client);

    public final ConfigBool showOfflineOwners = b(true, "showOfflineOwners", Comments.showOfflineOwners);
    public final ConfigBool showOfflineOwnerIcon = b(true, "showOfflineOwnerIcon", Comments.showOfflineOwnerIcon);
    public final ConfigInt offlineOwnerNameColor = i(0xE0A3A3, "offlineOwnerNameColor", Comments.offlineOwnerNameColor);
    public final ConfigInt trainMapTeleportYOffset = i(2, "trainMapTeleportYOffset", Comments.trainMapTeleportYOffset);

    public final ConfigBool showTrainUuid = b(false, "showTrainUuid", Comments.showTrainUuid);

    // data storage
    public final ConfigGroup dataStorage = group(1, "dataStorage", Comments.dataStorage);
    public final ConfigBool storeTrainOwnerNames = b(true, "storeTrainOwnerNames", Comments.storeTrainOwnerNames);
    public final ConfigInt saveInterval = i(5, 1, "saveInterval", Comments.saveInterval);

	// data storage
	public final ConfigGroup flowmeter = group(1, "flowmeter", Comments.flowmeter);

    @Override
    public String getName() {
        return "client";
    }

    private static class Comments {
        static String client = "Client-only settings";
        static String showOfflineOwners = "Show train owners on map even if they're offline.";
        static String showOfflineOwnerIcon = "Show \uEF23 icon next to offline player train owner name, if enabled.";
        static String[] offlineOwnerNameColor = new String[]{
                "The custom text color to use for offline train owner name, if enabled.",
                "[in Hex: #RrGgBb]",
                ConfigAnnotations.IntDisplay.HEX.asComment()
        };
        static String showTrainUuid = "Show train ID on map.";
        static String trainMapTeleportYOffset = "Amount to add to train's Y coordinate when teleporting on map.";
        static String dataStorage = "Configure your local data storage.";
        static String[] storeTrainOwnerNames = new String[]{
                "Stores train owner names in local storage. This option doesn't prevent API requests for offline train owner names, but allows to show the name before it gets fetched.",
                "Run \"/whatt_client clear_stored_names\" to clear the storage."
        };
        static String[] saveInterval = new String[]{"Time between stored data is saved to disk.", "[in minutes]"};

		static String flowmeter = "Configure Flowmeter - train clog alerts.";
    }
}
