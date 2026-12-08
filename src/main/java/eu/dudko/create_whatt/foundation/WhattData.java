package eu.dudko.create_whatt.foundation;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import eu.dudko.create_whatt.CreateWhaTT;
import eu.dudko.create_whatt.config.WhattConfigs;
import eu.dudko.create_whatt.foundation.data.StoredNames;
import eu.dudko.create_whatt.foundation.scheduler.RepeatingTask;
import net.minecraft.util.GsonHelper;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class WhattData {
    public static final String DIRNAME = CreateWhaTT.ID;
    private static final File DIR = new File(DIRNAME);
    private static final File GLOBAL_FILE = new File(DIRNAME, "global.json");
    private static final int VERSION = 1;
    public static final Gson GSON = new Gson().newBuilder().setPrettyPrinting().create();

    public static final StoredNames STORED_NAMES = new StoredNames();
    private static boolean dirty;

    public static void save() {
        CreateWhaTT.LOGGER.debug("Saving stored data...");
        try {
            if (!DIR.isDirectory() && !new File(DIRNAME).mkdir()) {
                return;
            }
            JsonObject json = new JsonObject();
            json.addProperty("version", VERSION);
            json.add("stored_names", STORED_NAMES.save());
            FileWriter writer = new FileWriter(GLOBAL_FILE);
            GSON.toJson(json, writer);
            writer.close();
            dirty = false;
        } catch (Exception e) {
            CreateWhaTT.LOGGER.error("Failed to save data");
        }
    }

    public static void load() {
        if (!GLOBAL_FILE.exists()) return;
        try {
            JsonObject json = GSON.fromJson(new FileReader(GLOBAL_FILE), JsonObject.class);
            if (GsonHelper.isObjectNode(json, "stored_names")) {
                STORED_NAMES.load(json.getAsJsonObject("stored_names"));
            }
        } catch (Exception e) {
            CreateWhaTT.LOGGER.error("Failed to read saved data");
        }
    }

    public static void markDirty() {
        dirty = true;
    }

    public static RepeatingTask createSaveTask() {
        return new RepeatingTask() {
            @Override
            public void run() {
                if (dirty) {
                    save();
                }
            }

            @Override
            public int getInterval() {
                try {
                    return WhattConfigs.client().saveInterval.get() * 20 * 60;
                } catch (Exception e) {
                    return Integer.MAX_VALUE;
                }
            }
        };
    }
}
