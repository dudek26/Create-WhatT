package eu.dudko.create_whatt.foundation;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import eu.dudko.create_whatt.CreateWhaTT;
import eu.dudko.create_whatt.foundation.data.StoredNames;
import net.minecraft.util.GsonHelper;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class WhattData {
    public static final File FILE = new File("create_whatt.json");
    public static final Gson GSON = new Gson().newBuilder().setPrettyPrinting().create();

    public static final StoredNames STORED_NAMES = new StoredNames();

    public static void save() {
        try {
            JsonObject json = new JsonObject();
            json.add("stored_names", STORED_NAMES.save());
            FileWriter writer = new FileWriter(FILE);
            GSON.toJson(json, writer);
            writer.close();
        } catch (Exception e) {
            CreateWhaTT.LOGGER.error("Failed to save data");
        }
    }

    public static void load() {
        if (!FILE.exists()) return;
        try {
            JsonObject json = GSON.fromJson(new FileReader(FILE), JsonObject.class);
            if (GsonHelper.isObjectNode(json, "stored_names")) {
                STORED_NAMES.load(json.getAsJsonObject("stored_names"));
            }
        } catch (Exception e) {
            CreateWhaTT.LOGGER.error("Failed to read saved data");
        }
    }
}
