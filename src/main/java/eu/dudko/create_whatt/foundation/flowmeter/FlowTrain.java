package eu.dudko.create_whatt.foundation.flowmeter;

import com.simibubi.create.compat.trainmap.TrainMapSync;
import net.minecraft.world.phys.Vec3;

import java.time.Instant;

public class FlowTrain {

    private final TrainMapSync.SignalState signalState;
    private final Instant time;
    private final Vec3 position;
    private boolean notified = false;

    public FlowTrain(TrainMapSync.SignalState signalState, Instant time, Vec3 position) {
        this.signalState = signalState;
        this.time = time;
        this.position = position;
    }

    public boolean isNotified() {
        return notified;
    }

    public void setNotified(boolean notified) {
        this.notified = notified;
    }

    public TrainMapSync.SignalState getSignalState() {
        return signalState;
    }

    public Instant getTime() {
        return time;
    }

    public Vec3 getPosition() {
        return position;
    }
}
