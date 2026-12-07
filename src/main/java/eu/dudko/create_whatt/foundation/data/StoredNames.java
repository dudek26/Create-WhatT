package eu.dudko.create_whatt.foundation.data;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import eu.dudko.create_whatt.CreateWhaTT;
import eu.dudko.create_whatt.config.WhattConfigs;
import eu.dudko.create_whatt.foundation.WhattData;

import javax.annotation.Nullable;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

public class StoredNames {

    private final Map<UUID, Entry> entries = new HashMap<>();

    public JsonObject save() {
        JsonObject obj = new JsonObject();
        for (Map.Entry<UUID, Entry> entry : entries.entrySet()) {
            String uuid = entry.getKey().toString();
            Entry data = entry.getValue();
            obj.add(uuid, data.toJson());
        }
        return obj;
    }

    public void load(JsonObject obj) {
        entries.clear();
        for (Map.Entry<String, JsonElement> entry : obj.asMap().entrySet()) {
            UUID uuid = UUID.fromString(entry.getKey());
            try {
                JsonElement data = entry.getValue().getAsJsonObject();
                Entry parsedData = Entry.fromJson(Objects.requireNonNull(data).getAsJsonObject());
                entries.put(uuid, parsedData);
            } catch (Exception e) {
                CreateWhaTT.LOGGER.error("Failed to load username for UUID {}", uuid);
            }
        }
    }

    public void saveName(UUID uuid, String name) {
        if (!WhattConfigs.client().storeTrainOwnerNames.get()) return;
        Entry old = entries.put(uuid, new Entry(name, Instant.now().plusSeconds(60 * 60 * 24 * 7)));
        if (old == null || !Objects.equals(old.name, name)) {
            WhattData.markDirty();
        }
    }

    @Nullable
    public Entry getEntry(UUID uuid) {
        return entries.get(uuid);
    }

    public void clear() {
        entries.clear();
        WhattData.markDirty();
    }

    public record Entry(String name, Instant expires) {

        public JsonObject toJson() {
            JsonObject obj = new JsonObject();
            obj.addProperty("name", name);
            obj.addProperty("expires", expires.toString());
            return obj;
        }

        public static Entry fromJson(JsonObject json) {
            return new Entry(json.get("name").getAsString(), Instant.parse(json.get("expires").getAsString()));
        }

    }
}
