package eu.dudko.create_whatt.foundation.data;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import eu.dudko.create_whatt.CreateWhaTT;
import eu.dudko.create_whatt.foundation.WhattData;

import javax.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

public class StoredNames {

    private final Map<UUID, String> names = new HashMap<>();

    public JsonObject save() {
        JsonObject obj = new JsonObject();
        for (Map.Entry<UUID, String> entry : names.entrySet()) {
            String uuid = entry.getKey().toString();
            String username = entry.getValue();
            obj.addProperty(uuid, username);
        }
        return obj;
    }

    public void load(JsonObject obj) {
        names.clear();
        for (Map.Entry<String, JsonElement> entry : obj.asMap().entrySet()) {
            UUID uuid = UUID.fromString(entry.getKey());
            try {
                String username = entry.getValue().getAsString();
                names.put(uuid, username);
            } catch (UnsupportedOperationException e) {
                CreateWhaTT.LOGGER.error("Failed to load username for UUID {}", uuid);
            }
        }
    }

    public void saveName(UUID uuid, String name) {
        String old = names.put(uuid, name);
        if (!Objects.equals(old, name)) {
            WhattData.save();
        }
    }

    @Nullable
    public String getName(UUID uuid) {
        return names.get(uuid);
    }
    
}
