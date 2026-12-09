package eu.dudko.create_whatt.foundation.flowmeter;

import com.simibubi.create.compat.trainmap.TrainMapSync;
import com.simibubi.create.compat.trainmap.TrainMapSyncClient;
import net.minecraft.world.phys.Vec3;

import java.time.Instant;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

public class Flowmeter {

	private static Map<UUID, TrainMapSync.TrainMapSyncEntry> trainData = Map.of();
    private static final Map<UUID, FlowTrain> trackedTrains = new ConcurrentHashMap<>();
    private static boolean updating;

    public static void update() {
        if (isUpdating()) return;
        Map<UUID, TrainMapSync.TrainMapSyncEntry> trains = new HashMap<>(trainData);
        Instant now = Instant.now();
        setUpdating(true);

        CompletableFuture.runAsync(() -> {
            try {
                Map<UUID, FlowTrain> entries = new ConcurrentHashMap<>();
                List<UUID> toRemove = new ArrayList<>();

                for (Map.Entry<UUID, TrainMapSync.TrainMapSyncEntry> entry : trains.entrySet()) {
                    UUID uuid = entry.getKey();
                    TrainMapSync.TrainMapSyncEntry train = entry.getValue();
                    TrainMapSync.SignalState signal = train.signalState;
                    if (signal == TrainMapSync.SignalState.NOT_WAITING) {
                        toRemove.add(uuid);
                        continue;
                    }
                    Vec3 pos = train.getPosition(0, true, 0);
                    entries.put(uuid, new FlowTrain(signal, now, pos));
                }

                for (UUID uuid : toRemove) {
                    trackedTrains.remove(uuid);
                }

                for (Map.Entry<UUID, TrainMapSync.TrainMapSyncEntry> tracked : Map.copyOf(trains).entrySet()) {
                    UUID uuid = tracked.getKey();
                    if (!entries.containsKey(uuid)) {
                        trackedTrains.remove(uuid);
                    }
                }

                for (Map.Entry<UUID, FlowTrain> entry : entries.entrySet()) {
                    UUID uuid = entry.getKey();
                    FlowTrain train = entry.getValue();
                    FlowTrain tracked = trackedTrains.get(uuid);
                    if (tracked == null || train.getSignalState() != tracked.getSignalState() || train.getPosition() != tracked.getPosition()) {
                        trackedTrains.put(uuid, train);
                    }
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            setUpdating(false);
            sendNotifications();
        });
    }

    private static void sendNotifications() {

    }

    public static void setUpdating(boolean updating) {
        Flowmeter.updating = updating;
    }

    public static boolean isUpdating() {
        return updating;
    }
}
